package com.janoz.aoc.y2026.day7;

import com.janoz.aoc.collections.AlwaysHashMap;
import com.janoz.aoc.geo.Direction;
import com.janoz.aoc.geo.Point;
import com.janoz.aoc.input.AocInput;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;

public class Day7 {



    public static void main(String[] args) {
        solve(AocInput.of(2026,7));
    }

    static void solve(AocInput<String> input) {
        input.stream().forEach(Day7::parse);

        while (true) {
            int size = solved.size();
            instructionMap.forEach((location,instructions) -> instructions.forEach(instruction -> {
                if (instruction.solvable()) {
                    solved.put(location,instruction.get());
                }
            }));
            if (solved.size() == size) break;
        }
        solved.keySet().forEach(instructionMap::remove);


        System.out.println("Part 1 : " + solved.get("SHOVEL"));

        System.out.println("Part 2 : " + solved.get("X"));
    }

    static Map<String, List<Instruction>> instructionMap = new AlwaysHashMap<>(() -> new ArrayList<>());
    static Map<String, Point> solved = new HashMap<>();

    static void parse(String instruction) {
        String[] parts = instruction.split(" is ");
        String location = parts[0];
        if (parts[1].startsWith("at ")) {
            //exact
            Point p = Point.parse(parts[1].split(" ")[1]);
            solved.put(location, p);
        } else if (parts[1].startsWith("between ")) {
            //delta
            String[] parts2 = parts[1].split(" ");
            String left =  parts2[1];
            String right = parts2[3];
            instructionMap.get(location).add(new InBetweenInstruction(left, right));
            instructionMap.get(right).add(new ExtendInstruction(left, location));
            instructionMap.get(left).add(new ExtendInstruction(right, location));
        } else {
            //translation
            String[] parts2 = parts[1].split(" ");
            String target = parts2[2];
            Point translation = Direction.parse(parts2[0]);
            instructionMap.get(location).add(new TranslationInstruction(target, translation));
            instructionMap.get(target).add(new TranslationInstruction(location, new Point(-translation.x, -translation.y)));
        }
    }


    static class ExtendInstruction implements Instruction {
        String location1, location2;

        ExtendInstruction(String location1, String location2) {
            this.location1 = location1;
            this.location2 = location2;
        }

        @Override
        public Point get() {
            Point p1 = solved.get(location1);
            Point p2 = solved.get(location2);
            return new Point(
                    extend(p1.x, p2.x),
                    extend(p1.y, p2.y));
        }

        private int extend(int a, int b) {
            return a + (b-a) * 2;
        }

        @Override
        public boolean solvable() {
            return solved.containsKey(location1) &&
                    solved.containsKey(location2);
        }
    }

    static class InBetweenInstruction implements Instruction {
        String location1, location2;

        InBetweenInstruction(String location1, String location2) {
            this.location1 = location1;
            this.location2 = location2;
        }


        @Override
        public Point get() {
            Point p1 = solved.get(location1);
            Point p2 = solved.get(location2);
            return new Point(
                    middle(p1.x, p2.x),
                    middle(p1.y, p2.y));
        }

        private int middle(int a, int b) {
            return a + (b - a) / 2;
        }

        @Override
        public boolean solvable() {
            return solved.containsKey(location1) &&
                    solved.containsKey(location2);
        }
    }

    static class TranslationInstruction implements Instruction {
        String location;
        Point translation;

        TranslationInstruction(String location, Point translation) {
            this.location = location;
            this.translation = translation;
        }

        @Override
        public Point get() {
            return solved.get(location).translate(translation);
        }

        @Override
        public boolean solvable() {
            return solved.containsKey(location);
        }
    }
    interface Instruction extends Supplier<Point> {
        boolean solvable();
    }
}
