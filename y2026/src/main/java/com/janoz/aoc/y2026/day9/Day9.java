package com.janoz.aoc.y2026.day9;

import com.janoz.aoc.geo.Grid;
import com.janoz.aoc.geo.GrowingGrid;
import com.janoz.aoc.geo.Point;
import com.janoz.aoc.input.AocInput;

import java.util.Deque;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Optional;
import java.util.Set;
import java.util.function.Consumer;

public class Day9 {

    static Grid<Character> board;

    public static void main(String[] args) {
        solve(AocInput.of(2026,9));
    }

    static void solve(AocInput<String> input) {
        read(input);
        System.out.println("Part 1 : " + solve1());
        System.out.println("Part 2 : " + solve2());
        System.out.print(boardStack.size());
    }

    static long solve1() {
        deduceBoard();
        return calculatePrintTime();
    }

    static long solve2() {
        //assumed fully deduced board
        long expectedLength = ((long) board.getWidth() * (long) board.getHeight()) - board.streamValues().filter(c1 -> c1 == '#').count();
        Point p = nextUnknown().orElseThrow();
        Set<Character> candidates = deduceCandidates(p);
        if (candidates.isEmpty()) {
            throw new IllegalStateException("No candidates found");
        }
        for (Character c : candidates) {
            push();
            board.put(p, c);
            try {
                deduceBoard();
                long length = hasCycles();
                if (length == expectedLength) {
                    return calculatePrintTime();
                } else if (length == -1) {
                    return solve2();
                }
                //There is a cycle, but it's not long enough. Try something else.
            } catch (IllegalStateException ise) {
                //didn't work
            }
            pop();
        }
        throw new IllegalStateException("Candidates didn't fit");
    }

    /**
     * @return returns the length of a(n undefined) cycle, or -1 when there are no cycles
     */
    static long hasCycles() {
        Set<Point> allPoints = new HashSet<>(board.streamPoints().filter(p -> board.get(p) != '#').toList());
        while (!allPoints.isEmpty()) {
            Point p = allPoints.iterator().next();
            long l = length(p, allPoints::remove);
            if (l > 0) return l;
        }
        return -1;
    }

    static long length(Point p) {
        return length(p, hp -> {});
    }

    static long length(Point p, Consumer<Point> consumer) {
        Point prev = null;
        Point start = p;
        long length = 0;
        do {
            consumer.accept(p);
            Point[] next = targets(p);
            if (next == null) return -1;
            if (next[0].equals(prev)) {
                prev = p;
                p =  next[1];
            } else {
                prev = p;
                p = next[0];
            }
            length++;
        } while (!start.equals(p));
        return length;
    }


    static boolean deduced = false;
    static void deduceBoard() {
        do {
            deduced = false;
            deduceBoardSingleStep();
        } while (deduced);
    }

    static void deduceBoardSingleStep() {
        board.streamAllPoints().forEach(point -> {
            char c = deduce(point);
            if (c != '.') {
                board.put(point,c);
            }
        });
    }

    static char deduce(Point p) {
        if (board.get(p) != '.') return board.get(p);
        Set<Character> candidates = deduceCandidates(p);
        if (candidates.size() > 1) {
            return '.';
        }
        deduced = true;
        if (candidates.size() == 1) return candidates.iterator().next();
        throw new IllegalStateException("Point cannot be filled");
    }

    static Set<Character> deduceCandidates(Point p) {
        Set<Character> candidates = new HashSet<>(Set.of('-', '|', 'J', '7', 'F', 'L'));
        char top = get(p.north());
        if ("-JL#".indexOf(top) >= 0 ) {
            candidates.remove('|');
            candidates.remove('L');
            candidates.remove('J');
        } else if ("F7|".indexOf(top) >= 0) {
            candidates.remove('-');
            candidates.remove('7');
            candidates.remove('F');
        }
        char right = get(p.east());
        if ("|FL#".indexOf(right) >= 0) {
            candidates.remove('-');
            candidates.remove('L');
            candidates.remove('F');
        } else if ("-J7".indexOf(right) >= 0) {
            candidates.remove('|');
            candidates.remove('7');
            candidates.remove('J');
        }
        char bottom = get(p.south());
        if ("-F7#".indexOf(bottom) >= 0) {
            candidates.remove('|');
            candidates.remove('F');
            candidates.remove('7');
        } else if ("|JL".indexOf(bottom) >= 0) {
            candidates.remove('-');
            candidates.remove('J');
            candidates.remove('L');
        }
        char left = get(p.west());
        if ("|7J#".indexOf(left) >= 0) {
            candidates.remove('-');
            candidates.remove('7');
            candidates.remove('J');
        } else if ("-FL".indexOf(left) >= 0) {
            candidates.remove('|');
            candidates.remove('L');
            candidates.remove('F');
        }
        return candidates;
    }

    static long calculatePrintTime() {
        return board.streamPoints().mapToLong(p -> compCost(board.get(p)) * (1 + p.y + 1000L*p.x )).sum();
    }

    static Optional<Point> nextUnknown() {
        return board.streamAllPoints().filter(p ->board.get(p) == '.').findAny();
    }

    static Point[] targets(Point p) {
        return switch (board.get(p)) {
            case '|' -> new Point[]{p.north(), p.south()};
            case '-' -> new Point[]{p.east(), p.west()};
            case 'F' -> new Point[]{p.south(), p.east()};
            case '7' -> new Point[]{p.west(), p.south()};
            case 'L' -> new Point[]{p.north(), p.east()};
            case 'J' -> new Point[]{p.north(), p.west()};
            default -> null;
        };
    }

    static int compCost(Character c ) {
        return switch (c) {
            case '|' -> 2;
            case '-' -> 3;
            case 'F' -> 5;
            case '7' -> 7;
            case 'L' -> 11;
            case 'J' -> 13;
            default -> 0;
        };
    }

    static void read(AocInput<String> input) {
        board = GrowingGrid.readGrid(input.iterator());
    }

    static char get(Point p) {
        if (board.inGrid(p)) {
            return board.get(p);
        } else return '#';
    }

    static Deque<Grid<Character>> boardStack = new LinkedList<>();

    static void push() {
        boardStack.push(board);
        board = board.copy();
    }

    static void pop() {
        board = boardStack.pop();
    }
}
