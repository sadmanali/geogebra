package com.shatteredpixel.shatteredpixeldungeon.ui;

import com.shatteredpixel.shatteredpixeldungeon.scenes.PixelScene;
import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Mob;

import com.shatteredpixel.shatteredpixeldungeon.Dungeon;
import com.watabou.noosa.BitmapText;
import com.watabou.noosa.Group;


public class DebugOverlay extends Group {
    private BitmapText overlayText;
    private long lastUpdate = System.currentTimeMillis();
    private int frames = 0;
    private float fps = 0;
    public DebugOverlay() {
        overlayText = new BitmapText(PixelScene.pixelFont);
        overlayText.text("FPS: 0");
        overlayText.text("DEBUG ACTIVE");
        overlayText.hardlight(1f, 1f, 1f);
        overlayText.scale.set(2f);
        overlayText.x = 5;
        overlayText.y = 5;
        overlayText.camera = PixelScene.uiCamera;
        add(overlayText);
    }
    @Override
    public void update() {
        super.update();
        frames++;
        long now = System.currentTimeMillis();
        if (now - lastUpdate >= 1000) {
            fps = frames;
            frames = 0;
            lastUpdate = now;
            long totalMem = Runtime.getRuntime().totalMemory();
            long freeMem = Runtime.getRuntime().freeMemory();
            long usedMemMB = (totalMem - freeMem) / (1024 * 1024);
            int mobCount = Dungeon.level != null ? Dungeon.level.mobs.size() : 0;
            overlayText.text(String.format("FPS: %.0f\n" +
                    "Memory: %dMB\n" +
                    "Mobs: %d\n" +
                    "Level Load: %dms", fps, usedMemMB, mobCount, Dungeon.levelLoadDuration));
            //overlayText.text(String.format("FPS: %.0f\nMemory: %dMB\nMobs: %d", fps, usedMemMB, mobCount));
        }
    }

    public String getOverlayText() {
        return overlayText.text();
    }

}
