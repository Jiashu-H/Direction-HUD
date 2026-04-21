package com.hjsmc.directionhud.hud;

public final class CompassChromeLayout {
    private CompassChromeLayout() {
    }

    public static Chrome chrome(int centerX, int topY, int lineLength, int barHeight, int lineThickness) {
        int left = centerX - (lineLength / 2);
        Rect topLine = new Rect(left, topY, lineLength, lineThickness);
        HorizontalOutline topOutline = horizontalOutline(left, topY - 1, lineLength, lineThickness);
        Rect background = new Rect(left, topY + lineThickness, lineLength, barHeight);
        Rect bottomLine = new Rect(left, background.y() + background.height(), lineLength, lineThickness);
        HorizontalOutline bottomOutline = horizontalOutline(left, bottomLine.y() - 1, lineLength, lineThickness);
        return new Chrome(topOutline, topLine, background, bottomLine, bottomOutline);
    }

    public static PointerPair pointerPair(int centerX, int backgroundY, int barHeight) {
        OutlinedTriangle top = new OutlinedTriangle(
                new TriangleRows(
                        new Rect(centerX - 2, backgroundY, 5, 1),
                        new Rect(centerX - 1, backgroundY + 1, 3, 1),
                        new Rect(centerX, backgroundY + 2, 1, 1)),
                new TriangleRows(
                        new Rect(centerX - 1, backgroundY, 3, 1),
                        new Rect(centerX, backgroundY + 1, 1, 1),
                        Rect.EMPTY));
        int bottomY = backgroundY + barHeight - 3;
        OutlinedTriangle bottom = new OutlinedTriangle(
                new TriangleRows(
                        new Rect(centerX, bottomY, 1, 1),
                        new Rect(centerX - 1, bottomY + 1, 3, 1),
                        new Rect(centerX - 2, bottomY + 2, 5, 1)),
                new TriangleRows(
                        Rect.EMPTY,
                        new Rect(centerX, bottomY + 1, 1, 1),
                        new Rect(centerX - 1, bottomY + 2, 3, 1)));
        return new PointerPair(top, bottom);
    }

    public static int textY(int backgroundY, int barHeight, int fontLineHeight) {
        return backgroundY + Math.floorDiv(barHeight - fontLineHeight, 2) + 1;
    }

    private static HorizontalOutline horizontalOutline(int x, int y, int width, int lineThickness) {
        return new HorizontalOutline(
                new Rect(x, y, width, 1),
                new Rect(x, y + lineThickness + 1, width, 1));
    }

    public record Chrome(HorizontalOutline topOutline, Rect topLine, Rect background, Rect bottomLine, HorizontalOutline bottomOutline) {
    }

    public record HorizontalOutline(Rect top, Rect bottom) {
    }

    public record PointerPair(OutlinedTriangle top, OutlinedTriangle bottom) {
    }

    public record OutlinedTriangle(TriangleRows outline, TriangleRows fill) {
    }

    public record TriangleRows(Rect topRow, Rect middleRow, Rect bottomRow) {
    }

    public record Rect(int x, int y, int width, int height) {
        public static final Rect EMPTY = new Rect(0, 0, 0, 0);
    }
}
