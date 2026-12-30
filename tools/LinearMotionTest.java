import com.yori3o.everfall.core.api.FrameInput;
import com.yori3o.everfall.core.config.ModConfig;
import com.yori3o.everfall.core.engine.BasicParticleEngine;
import com.yori3o.everfall.core.profile.ParticleProfile;
import java.util.List;

/** Run with java -cp <release.jar> tools/LinearMotionTest.java on JDK 25. */
public class LinearMotionTest {
    public static void main(String[] args) {
        var engine = new BasicParticleEngine();
        engine.reset(1234);
        var input = new FrameInput();
        input.screenWidth = 1280;
        input.screenHeight = 720;
        input.config = new ModConfig();
        input.config.backgroundParticles = true;
        input.config.wind = 0;
        input.config.gravity = -35;
        input.deltaSeconds = .05f;
        input.profile = new ParticleProfile("cold_motes",
                List.of(new ParticleProfile.Texture("test:mote", 5, 1, 1)),
                List.of(), List.of(), new ParticleProfile.Defaults(145, 0, -35, true, false, true),
                false, List.of(), false, true);
        var sprites = engine.step(input).sprites;
        if (sprites.count == 0) throw new AssertionError("Missing initial particles");
        float x = sprites.x[0], y = sprites.y[0];
        input.mouseDown = true;
        input.cursorOnScreen = true;
        input.cursorX = x;
        input.cursorY = y;
        for (int i = 1; i <= 8; i++) {
            sprites = engine.step(input).sprites;
            if (sprites.x[0] != x || Math.abs(sprites.y[0] - (y - i * 1.75f)) > .001f)
                throw new AssertionError("Unexpected drift or acceleration");
        }
        input.config.enabled = false;
        if (engine.step(input).sprites.count != 0) throw new AssertionError("Disabled particles rendered");
    }
}
