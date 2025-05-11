/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2024 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.desktop;

import com.badlogic.gdx.Files;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3FileHandle;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Preferences;
import com.badlogic.gdx.utils.SharedLibraryLoader;
import com.shatteredpixel.shatteredpixeldungeon.SPDSettings;
import com.shatteredpixel.shatteredpixeldungeon.ShatteredPixelDungeon;
import com.shatteredpixel.shatteredpixeldungeon.services.news.News;
import com.shatteredpixel.shatteredpixeldungeon.services.news.NewsImpl;
import com.shatteredpixel.shatteredpixeldungeon.services.updates.UpdateImpl;
import com.shatteredpixel.shatteredpixeldungeon.services.updates.Updates;
import com.watabou.noosa.Game;
import com.watabou.utils.FileUtils;
import com.watabou.utils.Point;

import org.lwjgl.util.tinyfd.TinyFileDialogs;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Locale;

public class DesktopLauncher {

	public static void main (String[] args) {

		// 🛡️ Fallback setup before any other logic
		Game.version = DesktopLauncher.class.getPackage().getSpecificationVersion();
		if (Game.version == null) {
			Game.version = System.getProperty("Specification-Version");
		}
		if (Game.version == null) {
			Game.version = "0.9.0-INDEV"; // Safe fallback version
		}

		try {
			String versionStr = DesktopLauncher.class.getPackage().getImplementationVersion();
			if (versionStr == null) {
				versionStr = System.getProperty("Implementation-Version");
			}
			if (versionStr == null) {
				versionStr = "300";  // Safe default version code
			}
			Game.versionCode = Integer.parseInt(versionStr);
		} catch (NumberFormatException e) {
			Game.versionCode = 300;
		}

		if (!DesktopLaunchValidator.verifyValidJVMState(args)){
			return;
		}

		// Special handling for FreeBSD
		if (System.getProperty("os.name").contains("FreeBSD")) {
			SharedLibraryLoader.isLinux = true;
			SharedLibraryLoader.isIos = false;
			SharedLibraryLoader.is64Bit = System.getProperty("os.arch").contains("64") || System.getProperty("os.arch").startsWith("armv8");
		}

		final String title;
		if (DesktopLauncher.class.getPackage().getSpecificationTitle() == null){
			title = System.getProperty("Specification-Title", "Shattered Pixel Dungeon");
		} else {
			title = DesktopLauncher.class.getPackage().getSpecificationTitle();
		}

		Thread.setDefaultUncaughtExceptionHandler((thread, throwable) -> {
			Game.reportException(throwable);
			StringWriter sw = new StringWriter();
			throwable.printStackTrace(new PrintWriter(sw));
			String exceptionMsg = sw.toString()
					.replaceAll("\\(.*:([0-9]*)\\)", "($1)")
					.replace("com.shatteredpixel.shatteredpixeldungeon.", "")
					.replace("com.watabou.", "")
					.replace("com.badlogic.gdx.", "")
					.replace("\t", "  ")
					.replace('\'', '’')
					.replace('"', '”');

			if (exceptionMsg.length() > 1000) {
				exceptionMsg = exceptionMsg.substring(0, 1000) + "...";
			}

			String message = (exceptionMsg.contains("Couldn’t create window"))
					? title + " was not able to initialize its graphics display..."
					: title + " has run into an unrecoverable error.";

			TinyFileDialogs.tinyfd_messageBox(title + " Has Crashed!", message + "\n\n" +
					"version: " + Game.version + "\n\n" + exceptionMsg, "ok", "error", false);

			System.exit(1);
		});

		if (UpdateImpl.supportsUpdates()) {
			Updates.service = UpdateImpl.getUpdateService();
		}
		if (NewsImpl.supportsNews()) {
			News.service = NewsImpl.getNewsService();
		}

		Lwjgl3ApplicationConfiguration config = new Lwjgl3ApplicationConfiguration();
		config.setTitle(title);

		// 📦 Safe fallback for vendor
		String vendor = DesktopLauncher.class.getPackage().getImplementationTitle();
		if (vendor == null) {
			vendor = System.getProperty("Implementation-Title", "shattered.pixel");
		}
		if (!vendor.contains(".")) {
			vendor = "shattered.pixel";
		}
		vendor = vendor.split("\\.")[1];

		// 🗃️ OS-specific save/config paths
		String basePath = "";
		Files.FileType baseFileType = null;
		if (SharedLibraryLoader.isWindows) {
			basePath = System.getProperty("os.name").equals("Windows XP") ?
					"Application Data/." + vendor + "/" + title + "/" :
					"AppData/Roaming/." + vendor + "/" + title + "/";
			baseFileType = Files.FileType.External;
		} else if (SharedLibraryLoader.isMac) {
			basePath = "Library/Application Support/" + title + "/";
			baseFileType = Files.FileType.External;
		} else if (SharedLibraryLoader.isLinux) {
			String xdgHome = System.getenv("XDG_DATA_HOME");
			if (xdgHome == null) xdgHome = System.getProperty("user.home") + "/.local/share";
			basePath = xdgHome + "/." + vendor + "/" + title.toLowerCase(Locale.ROOT).replace(" ", "-") + "/";
			baseFileType = Files.FileType.Absolute;
		}

		config.setPreferencesConfig(basePath, baseFileType);
		SPDSettings.set(new Lwjgl3Preferences(new Lwjgl3FileHandle(basePath + SPDSettings.DEFAULT_PREFS_FILE, baseFileType)));
		FileUtils.setDefaultFileProperties(baseFileType, basePath);

		config.setWindowSizeLimits(720, 400, -1, -1);
		Point p = SPDSettings.windowResolution();
		config.setWindowedMode(p.x, p.y);
		config.setMaximized(SPDSettings.windowMaximized());
		config.setWindowListener(new DesktopWindowListener());
		config.setWindowIcon("icons/icon_16.png", "icons/icon_32.png", "icons/icon_48.png",
				"icons/icon_64.png", "icons/icon_128.png", "icons/icon_256.png");

		new Lwjgl3Application(new ShatteredPixelDungeon(new DesktopPlatformSupport()), config);
	}
}
