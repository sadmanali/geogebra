package com.shatteredpixel.shatteredpixeldungeon.ui;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.Test;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;

public class DebugOverlayTest {

    private DebugOverlay debugOverlay;

    @Before
    public void setUp() {
        debugOverlay = new DebugOverlay();
    }

    @Test
    public void testFPSCalculationUpdates() throws InterruptedException {
        debugOverlay.update();
        Thread.sleep(1000);
        debugOverlay.update();

        String text = debugOverlay.getOverlayText();
        assertNotNull("Overlay text should not be null after update", text);
        assertTrue("Overlay should contain FPS info", text.contains("FPS"));
    }

    @Test
    public void testOverlayMemoryTextFormat() throws InterruptedException {
        debugOverlay.update();
        Thread.sleep(1000);
        debugOverlay.update();

        String text = debugOverlay.getOverlayText();
        assertNotNull("Overlay text should not be null", text);
        assertTrue("Overlay should contain Memory info", text.contains("Memory"));
    }

    @Test
    public void testOverlayMobCountNoLevel() throws InterruptedException {
        Dungeon.level = null;

        debugOverlay.update();
        Thread.sleep(1000);
        debugOverlay.update();

        String text = debugOverlay.getOverlayText();
        assertNotNull("Overlay text should not be null", text);
        assertTrue("Overlay should handle null Dungeon.level", text.contains("Mobs"));
    }

    @Test
    public void testOverlayLevelLoadDurationPresent() throws InterruptedException {
        debugOverlay.update();
        Thread.sleep(1000);
        debugOverlay.update();

        String text = debugOverlay.getOverlayText();
        assertNotNull("Overlay text should not be null", text);
        assertTrue("Overlay should contain Level Load info", text.contains("Level Load"));
    }
}
