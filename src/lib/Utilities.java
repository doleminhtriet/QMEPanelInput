package lib;

import org.sikuli.script.Screen;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class Utilities {

    // SINGLETON SCREEN — reuse, don't recreate
    private static final Screen SCREEN = new Screen(0);
    private static final DateTimeFormatter TS = 
        DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    // Prevent instantiation
    private Utilities() {}

    /**
     * Save screenshot with timestamp
     * Usage: Utilities.saveScreenshot("step2_loaded");
     */
    public static void saveScreenshot(String prefix) {
        String filename = prefix + "_" + LocalDateTime.now().format(TS) + ".png";
        try {
            SCREEN.capture().save("logs", filename);
            System.out.println("Screenshot saved: logs/" + filename);
        } catch (Exception e) {
            System.out.println("Failed to save screenshot: " + e.getMessage());
        }
    }
}