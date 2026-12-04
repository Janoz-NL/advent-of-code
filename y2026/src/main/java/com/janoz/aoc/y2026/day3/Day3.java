package com.janoz.aoc.y2026.day3;

import com.janoz.aoc.geo.Grid;
import com.janoz.aoc.geo.GrowingGrid;
import com.janoz.aoc.geo.Point;
import com.janoz.aoc.input.AocInput;

public class Day3 {
    public static void main(String[] args) {
        solve(AocInput.of(2026,3));
    }

    static void solve(AocInput<String> input) {
        Grid<Boolean> field = parseInput(input);
        System.out.println("Part 1 : " + solve1(field));
        System.out.println("Part 2 : " + solve2(field));
    }

    static long solve1(Grid<Boolean> field) {
        return field.streamPoints().mapToInt(point -> findSquares(field, point)).sum();
    }

    static long solve2(Grid<Boolean> field) {
        return field.streamPoints().mapToInt(point -> findRotatedSquares(field, point)).sum();
    }

    private static int findSquares(Grid<Boolean> field, Point point) {
        int total = 0;
        int maxSize = Math.min(point.x, point.y);
        for (int squareSize = 1; squareSize <= maxSize; squareSize++) {
            if (hasTrees(field, point, squareSize, 0)) {
                total++;
            }
        }
        return total;
    }

    private static int findRotatedSquares(Grid<Boolean> field, Point point) {
        int total = 0;
        int maxX = Math.min(point.x, point.y);
        for (int sx = 0; sx <= maxX; sx++) {
            int maxY = Math.min(point.y-sx + 1, field.getWidth() - point.x);
            for (int sy = 1; sy < maxY; sy++) {
                if (hasTrees(field, point, sx,sy)) {
                    total++;
                }
            }
        }
        return total;
    }

    /**
     * Assuming P has a tree. Check if 3 other corners also have a tree.
     *
     *<pre>
     * .  .  .  .  .  .  .
     * .  .  .  .  .  .  .
     * .  .  .  X  .  .  .
     * .  .  .  .  .  .  . v^ dy
     * .  .  .  .  .  .  X
     * .  X  .  .  .  .  .  ^
     * .  .  .  .  .  .  .  dx
     * .  .  .  .  P  .  .  v
     *     <--dx--> <-dy>
     *     <-dy> <--dx-->
     * </pre>
     */
    private static boolean hasTrees(Grid<Boolean> field,  Point point, int dx, int dy) {
        return
                field.get(point.translate(-dx,-dy)) &&
                field.get(point.translate(-dx+dy,-dx-dy)) &&
                field.get(point.translate(+dy,-dx));
    }

    static Grid<Boolean> parseInput(AocInput<String> input) {
        return GrowingGrid.readGrid(input.iterator(), c -> c == '#', false);
    }
}
