package com.janoz.aoc.y2026.day3;

import com.janoz.aoc.collections.Container;
import com.janoz.aoc.geo.Grid;
import com.janoz.aoc.geo.GrowingGrid;
import com.janoz.aoc.geo.Point;
import com.janoz.aoc.geo.ReadOnlyGrid;
import com.janoz.aoc.graphics.Graphics;
import com.janoz.aoc.input.AocInput;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Stream;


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
        if     (field.get(point.translate(-dx, -dy)) &&
                field.get(point.translate(-dx + dy, -dx - dy)) &&
                field.get(point.translate(+dy, -dx)) ) {
            squareConsumer.accept(point, point.translate(-dx, -dy), point.translate(-dx + dy, -dx - dy), point.translate(+dy, -dx));
            return true;
        }
        return false;
    }

    static Grid<Boolean> parseInput(AocInput<String> input) {
        return GrowingGrid.readGrid(input.iterator(), c -> c == '#', false);
    }

    interface SquareConsumer {
        void accept(Point p1, Point p2, Point p3, Point p4);
    }

    static SquareConsumer squareConsumer = (a,b,c,d) -> {};

    static final int BLOCK_SIZE = 5;
    static final int BORDER_SIZE = 1;

    static void generateGif(AocInput<String> input) {
        Grid<Boolean> field = parseInput(input);

        final Container<List<Point>> squareContainer = new Container<>();
        squareContainer.put(Collections.emptyList());
        final Color tree = new Color(0,128,0);
        final Color activeTree = new Color(0,255,0);
        final Color ground = new Color(137,81,41);
        List<BufferedImage> images = new ArrayList<>();
        images.add(Graphics.gridImage(field.getWidth(), field.getHeight(), BLOCK_SIZE, BORDER_SIZE, Color.BLACK, ground));
        images.add(Graphics.toBigImage(field,b -> b?tree:ground, BLOCK_SIZE, BORDER_SIZE, BufferedImage.TYPE_INT_ARGB));

        squareConsumer = (p1,p2,p3,p4) -> {
            List<Point> newPoints = List.of(p1,p2,p3,p4);
            List<Point> oldPoints = squareContainer.get();
            squareContainer.put(newPoints);
            Set<Point> allPoints = new HashSet<>();
            allPoints.addAll(oldPoints);
            allPoints.addAll(newPoints);
            ReadOnlyGrid<Color> grid = new ReadOnlyGrid<>() {
                public Color get(Point p) {
                    return newPoints.contains(p)?activeTree:tree;
                }

                @Override
                public int getWidth() {
                    return field.getWidth();
                }

                @Override
                public int getHeight() {
                    return field.getHeight();
                }

                @Override
                public Stream<Point> streamPoints() {
                    return allPoints.stream();
                }
            };
            BufferedImage image = Graphics.toBigImage(grid, c -> c, BLOCK_SIZE, BORDER_SIZE, BufferedImage.TYPE_INT_ARGB);
            images.add(image);

            Graphics2D g2d = (Graphics2D) image.getGraphics();
            g2d.setColor(Color.GRAY);
            if (!oldPoints.isEmpty()) for (int i=0; i<4; i++) {
                g2d.drawLine(
                        toBigImage(oldPoints.get(i).x),
                        toBigImage(oldPoints.get(i).y),
                        toBigImage(oldPoints.get((i+1) % 4).x),
                        toBigImage(oldPoints.get((i+1) % 4).y)
                );
            }
            g2d.setColor(Color.RED);
            for (int i=0; i<4; i++) {
                g2d.drawLine(
                        toBigImage(newPoints.get(i).x),
                        toBigImage(newPoints.get(i).y),
                        toBigImage(newPoints.get((i+1) % 4).x),
                        toBigImage(newPoints.get((i+1) % 4).y)
                );
            }
        };
        field.streamAllPoints().filter(field::get).forEach(point -> findRotatedSquares(field, point));
        Graphics.writeAniGif(images,"day3_2.gif");
    }

    private static int toBigImage(int i) {
        return ((BLOCK_SIZE + BORDER_SIZE - 1) / 2) + i * (BLOCK_SIZE + BORDER_SIZE);
    }
}
