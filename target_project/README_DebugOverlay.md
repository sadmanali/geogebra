# Debug Overlay Feature – Quality Improvement Documentation

## Overview

This feature introduces a `DebugOverlay` class into the **Shattered Pixel Dungeon** project to provide runtime performance feedback such as:

- Frames Per Second (FPS)
- Memory Usage
- Number of Mobs on the current level

It enhances the **Reliability** and **Maintainability** aspects of the project, aligning with ISO/IEC 25010 quality attributes.

---

## Purpose

The main goal is to support developers with **real-time diagnostics**, which helps:
- Identify performance bottlenecks during development
- Test rendering speed and mob behavior
- Monitor memory usage visually

This change directly contributes to:
- **Reliability → Maturity**
- **Maintainability → Testability**

---

## Implementation Details

- **Class Added:** `DebugOverlay.java` under `ui` package
- **GameScene.java:** Modified to include `add(new DebugOverlay());` for always-on display
- **SPDSettings.java:** Introduced `DEBUG_MODE` flag (initially considered for conditional rendering)
- **Overlay Content:** Updates every second with live FPS, memory in MB, and mob count

---


---

## Git Commit Strategy

Commits were made in small, meaningful chunks, such as:
1. Class creation with constructor
2. Update method implementation
3. Integration into GameScene
4. Conditional toggle with SPDSettings (optional)

---

## Testing

Tested by running the game on desktop mode:
- Verified FPS updates correctly when zooming in/out
- Verified memory usage changes with game events
- Mobs counted correctly as new floors were loaded
