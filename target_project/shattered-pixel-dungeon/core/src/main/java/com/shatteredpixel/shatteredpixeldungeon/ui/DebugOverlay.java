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
        overlayText.text("FPS: 0"); // Set initial value// Small font
        overlayText.text("DEBUG ACTIVE");
        overlayText.hardlight(1f, 0f, 0f); // White text
        overlayText.scale.set(2f);
        overlayText.x = 30;
        overlayText.y = 30;
        add(overlayText);
    }


}
