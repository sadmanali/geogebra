# Debug Overlay Feature – Quality Improvement Documentation

## Overview

This feature introduces a `DebugOverlay` class into the **Shattered Pixel Dungeon** project to provide runtime performance feedback such as:

- Frames Per Second (FPS)
- Memory Usage
- Number of Mobs on the current level
- Level Load Duration (in milliseconds)
- Garbage Collection (GC) Activity

It enhances the **Reliability**, **Maintainability** and **Performance Efficiency** aspects of the project which aligns with ISO/IEC 25010 quality attributes.

---

## Purpose

The main goal is to support developers with **real-time diagnostics**, which helps:
- Identify performance bottlenecks during development
- Test rendering speed and mob behavior
- Monitor memory usage visually
- Measure level loading time for optimization
- Detect frequent GC events that may signal memory inefficiencies

This change directly contributes to:
- **Reliability → Maturity**
- **Maintainability → Testability**
- **Performance Efficiency → Time Behavior**

---

## Implementation Details

- **Class Added:** `DebugOverlay.java` under `ui` package
- **GameScene.java:** Modified to include `add(new DebugOverlay());` for always-on display
- **Overlay Content:** Updates every second with:
    - FPS
    - Memory in MB
    - Mob count
    - Level load time
    - (Optional) GC count

- **Dungeon.java Modifications:**
    - Added `levelLoadStartTime` and `levelLoadDuration`
    - Timed within `newLevel()` method for accurate load tracking

- **Performance Monitoring Uses:**
    - Detects if FPS drops occur
    - Confirms if GC spikes coincide with gameplay lags
    - Reveals if level generation becomes progressively slower

---

## Testing

Bottom-up unit tests were implemented for each metric:

- Verified FPS updates correctly when zooming in/out
- Memory usage via Java `Runtime` methods
- Mob count with mocked `Dungeon.level.mobs`
- Level load duration using timed simulation
- Garbage Collection activity using `GarbageCollectorMXBean`

Test file: `DebugOverlayTest.java`

Tests were executed using JUnit 4 under the `desktop/src/test/java` directory. Assertions were made based on live overlay text returned via a `getOverlayText()` method added to `DebugOverlay`.

---

## Git Commit Strategy

Commits were made in small, meaningful chunks, such as:
1. Class creation with constructor
2. Update method implementation
3. Integration into GameScene
4. Level load and GC tracking logic in `Dungeon`
5. Unit test creation and validation

---

