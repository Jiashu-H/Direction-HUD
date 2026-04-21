# Code-Drawn Direction HUD Implementation Plan

> **For agentic workers:** REQUIRED SUB-SKILL: Use superpowers:subagent-driven-development (recommended) or superpowers:executing-plans to implement this plan task-by-task. Steps use checkbox (`- [ ]`) syntax for tracking.

**Goal:** Replace the texture-backed compass strip with a code-drawn HUD that keeps eight-direction labels while adding configurable line length, line thickness, and translucent bar height.

**Architecture:** Keep `CompassLayout` responsible for compass marker placement, extend it to scale with configurable HUD length, and add a small pure-Java chrome layout helper for bar and triangle geometry. `DirectionHudOverlay` will render the chrome with `GuiGraphicsExtractor.fill(...)` and then draw the existing direction labels and coordinates on top.

**Tech Stack:** NeoForge 26.1.2, Java 25, `GuiGraphicsExtractor`, JUnit 5

---

### Task 1: Add Failing Layout Tests

**Files:**
- Modify: `D:\mc\moddev\directionhud-neo-26.1.2\src\test\java\com\hjsmc\directionhud\hud\CompassLayoutTest.java`
- Create: `D:\mc\moddev\directionhud-neo-26.1.2\src\test\java\com\hjsmc\directionhud\hud\CompassChromeLayoutTest.java`

- [ ] **Step 1: Write the failing scaling test for configurable line length**

```java
@Test
void markersScaleWithConfiguredLineLength() {
    Map<String, Integer> xOffsets = CompassLayout.markersForRotation(100, false, true, 212)
            .stream()
            .collect(java.util.stream.Collectors.toMap(CompassLayout.Marker::text, CompassLayout.Marker::xOffset));

    assertEquals(-100, xOffsets.get("W"));
    assertEquals(0, xOffsets.get("N"));
    assertEquals(100, xOffsets.get("E"));
}
```

- [ ] **Step 2: Write the failing chrome geometry test**

```java
@Test
void chromeUsesConfiguredDimensions() {
    CompassChromeLayout.Chrome chrome = CompassChromeLayout.chrome(100, 10, 120, 7, 2);

    assertEquals(new CompassChromeLayout.Rect(40, 10, 120, 2), chrome.topLine());
    assertEquals(new CompassChromeLayout.Rect(40, 12, 120, 7), chrome.background());
    assertEquals(new CompassChromeLayout.Rect(40, 19, 120, 2), chrome.bottomLine());
}
```

- [ ] **Step 3: Run the focused tests to verify they fail**

Run: `./gradlew test --tests com.hjsmc.directionhud.hud.CompassLayoutTest --tests com.hjsmc.directionhud.hud.CompassChromeLayoutTest`
Expected: FAIL because the new overload/helper do not exist yet.

### Task 2: Implement Configurable Geometry

**Files:**
- Create: `D:\mc\moddev\directionhud-neo-26.1.2\src\main\java\com\hjsmc\directionhud\hud\CompassChromeLayout.java`
- Modify: `D:\mc\moddev\directionhud-neo-26.1.2\src\main\java\com\hjsmc\directionhud\hud\CompassLayout.java`

- [ ] **Step 1: Add the pure chrome geometry helper**

```java
public final class CompassChromeLayout {
    public static Chrome chrome(int centerX, int topY, int lineLength, int barHeight, int lineThickness) { ... }
    public static TriangleRows triangle(int centerX, int topY) { ... }

    public record Chrome(Rect topLine, Rect background, Rect bottomLine) {}
    public record TriangleRows(Rect tip, Rect middle, Rect base) {}
    public record Rect(int x, int y, int width, int height) {}
}
```

- [ ] **Step 2: Add the new `markersForRotation(..., lineLength)` overload with scaling**

```java
public static List<Marker> markersForRotation(int rotation, boolean inverted, boolean colorNorth, int lineLength) {
    float scale = Math.max(8, lineLength - 12) / 100.0f;
    ...
}
```

- [ ] **Step 3: Keep the existing overload delegating to the default width**

```java
public static List<Marker> markersForRotation(int rotation, boolean inverted, boolean colorNorth) {
    return markersForRotation(rotation, inverted, colorNorth, 112);
}
```

- [ ] **Step 4: Run the focused tests to verify they pass**

Run: `./gradlew test --tests com.hjsmc.directionhud.hud.CompassLayoutTest --tests com.hjsmc.directionhud.hud.CompassChromeLayoutTest`
Expected: PASS

### Task 3: Replace Texture Rendering With Code Drawing

**Files:**
- Modify: `D:\mc\moddev\directionhud-neo-26.1.2\src\main\java\com\hjsmc\directionhud\Config.java`
- Modify: `D:\mc\moddev\directionhud-neo-26.1.2\src\main\java\com\hjsmc\directionhud\hud\DirectionHudOverlay.java`
- Modify: `D:\mc\moddev\directionhud-neo-26.1.2\src\main\resources\assets\directionhud\lang\en_us.json`
- Modify: `D:\mc\moddev\directionhud-neo-26.1.2\src\main\resources\assets\directionhud\lang\zh_cn.json`

- [ ] **Step 1: Add `barHeight`, `lineThickness`, and `lineLength` config entries**

```java
BAR_HEIGHT = BUILDER.translation("directionhud.configuration.hud.barHeight")
        .defineInRange("barHeight", 7, 1, 100);
LINE_THICKNESS = BUILDER.translation("directionhud.configuration.hud.lineThickness")
        .defineInRange("lineThickness", 1, 1, 20);
LINE_LENGTH = BUILDER.translation("directionhud.configuration.hud.lineLength")
        .defineInRange("lineLength", 112, 32, 1000);
```

- [ ] **Step 2: Replace the texture blit with `fill(...)`-based drawing**

```java
CompassChromeLayout.Chrome chrome = CompassChromeLayout.chrome(centerX, posY, lineLength, barHeight, lineThickness);
fill(guiGraphics, chrome.background(), 0x66000000);
fill(guiGraphics, chrome.topLine(), 0xFFFFFFFF);
fill(guiGraphics, chrome.bottomLine(), 0xFFFFFFFF);
```

- [ ] **Step 3: Draw the small white triangles for each visible marker**

```java
CompassChromeLayout.TriangleRows triangle = CompassChromeLayout.triangle(centerX + marker.xOffset(), chrome.background().y());
fill(guiGraphics, triangle.tip(), 0xFFFFFFFF);
fill(guiGraphics, triangle.middle(), 0xFFFFFFFF);
fill(guiGraphics, triangle.base(), 0xFFFFFFFF);
```

- [ ] **Step 4: Keep text and coordinates aligned to the new chrome**

```java
int textBaseY = chrome.background().y() + Math.max(0, (barHeight - minecraft.font.lineHeight) / 2);
int coordsY = chrome.bottomLine().y() + chrome.bottomLine().height() + 2;
```

- [ ] **Step 5: Add matching English and Chinese config translations**

```json
"directionhud.configuration.hud.barHeight": "Bar Height"
"directionhud.configuration.hud.lineThickness": "Line Thickness"
"directionhud.configuration.hud.lineLength": "Line Length"
```

- [ ] **Step 6: Run the full verification build**

Run: `./gradlew build`
Expected: PASS
