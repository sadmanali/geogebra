// Utility class to capture and save screenshots in a libGDX application
package com.watabou.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.PixmapIO;
import com.badlogic.gdx.utils.ScreenUtils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

public class ScreenshotUtil {

    // Directory where screenshots will be saved
    private static final String SCREENSHOT_DIR = "screenshots/";

    // Optional flag to indicate whether the screenshot was taken in-game
    public static boolean isInGame = false;

    @SuppressWarnings("deprecation")  // Suppress deprecation warnings (e.g., for Date usage)
    public static void captureScreenshot() {
        try {
            // Capture the current screen (framebuffer) into a Pixmap object
            Pixmap original = ScreenUtils.getFrameBufferPixmap(
                    0,                                           // x position
                    0,                                           // y position
                    Gdx.graphics.getBackBufferWidth(),          // screen width
                    Gdx.graphics.getBackBufferHeight()          // screen height
            );

            // Flip the image vertically (since framebuffer is upside-down by default)
            Pixmap flipped = new Pixmap(original.getWidth(), original.getHeight(), original.getFormat());
            for (int y = 0; y < original.getHeight(); y++) {
                for (int x = 0; x < original.getWidth(); x++) {
                    // Copy pixels from original to flipped with vertical inversion
                    flipped.drawPixel(x, original.getHeight() - y - 1, original.getPixel(x, y));
                }
            }

            // Create the screenshots directory if it doesn't exist
            File dir = new File(SCREENSHOT_DIR);
            if (!dir.exists()) {
                if (!dir.mkdirs()) {
                    // Log an error if the directory cannot be created
                    System.err.println("❌ Failed to create screenshot directory.");
                }
            }

            // Generate a timestamped filename (e.g., screenshot_20250523_200045.png)
            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US);
            formatter.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));  // Set timezone
            String timestamp = formatter.format(new Date());
            File file = new File(SCREENSHOT_DIR + "screenshot_" + timestamp + ".png");

            // Save the flipped Pixmap as a PNG file
            PixmapIO.writePNG(Gdx.files.local(file.getPath()), flipped);

            // Print the screenshot path to the console
            System.out.println("✅ Screenshot saved to " + file.getAbsolutePath());

            // Log the result using libGDX's logger
            Gdx.app.log("Screenshot", "📸 Screenshot saved!");

            // Free memory by disposing of both Pixmaps
            original.dispose();
            flipped.dispose();

        } catch (Exception e) {
            // Catch and log any errors that occur during screenshot capture
            System.err.println("❌ Failed to capture screenshot: " + e.getMessage());
        }
    }
}
