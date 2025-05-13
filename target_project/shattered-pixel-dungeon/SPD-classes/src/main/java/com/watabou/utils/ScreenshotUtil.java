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

    private static final String SCREENSHOT_DIR = "screenshots/";
    public static boolean isInGame = false;

    @SuppressWarnings("deprecation")
    public static void captureScreenshot() {
        try {
            // Capture current framebuffer
            Pixmap original = ScreenUtils.getFrameBufferPixmap(
                    0,
                    0,
                    Gdx.graphics.getBackBufferWidth(),
                    Gdx.graphics.getBackBufferHeight()
            );

            // Create vertically flipped copy
            Pixmap flipped = new Pixmap(original.getWidth(), original.getHeight(), original.getFormat());
            for (int y = 0; y < original.getHeight(); y++) {
                for (int x = 0; x < original.getWidth(); x++) {
                    flipped.drawPixel(x, original.getHeight() - y - 1, original.getPixel(x, y));
                }}

            // Ensure screenshot directory exists
            File dir = new File(SCREENSHOT_DIR);
            if (!dir.exists()) {
                if (!dir.mkdirs()) {
                    System.err.println("❌ Failed to create screenshot directory.");
                }
            }
            // Build filename
            SimpleDateFormat formatter = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.US);
            formatter.setTimeZone(TimeZone.getTimeZone("Australia/Sydney"));
            String timestamp = formatter.format(new Date());
            File file = new File(SCREENSHOT_DIR + "screenshot_" + timestamp + ".png");

            // Save flipped image
            PixmapIO.writePNG(Gdx.files.local(file.getPath()), flipped);
            // Log result
            System.out.println("✅ Screenshot saved to " + file.getAbsolutePath());
            Gdx.app.log("Screenshot", "📸 Screenshot saved!");
            // Clean up
            original.dispose();
            flipped.dispose();

        } catch (Exception e) {
            System.err.println("❌ Failed to capture screenshot: " + e.getMessage());
        }}}
