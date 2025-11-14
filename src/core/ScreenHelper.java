package core;

import org.sikuli.script.*;

public class ScreenHelper {
    public static void typeRightOf(Screen s, Pattern label, String text, int xOffset) throws FindFailed {
        s.wait(label, 20);
        s.click(new Pattern(label).targetOffset(xOffset, 0));
        s.type(text);
    }

    public static void waitVanishIfPresent(Screen s, Pattern p, int timeout) {
        try {
            if (s.exists(p, 2) != null) s.waitVanish(p, timeout);
        } catch (Exception ignored) {}
    }
}
