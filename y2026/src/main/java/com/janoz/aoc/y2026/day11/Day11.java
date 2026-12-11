package com.janoz.aoc.y2026.day11;

import com.janoz.aoc.input.AocInput;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import static java.math.BigInteger.ONE;

public class Day11 {
    public static void main(String[] args) {
        solve(AocInput.of(2026,11));
    }

    static void solve(AocInput<String> input) {
        input.stream().map(Day11::parseLine).forEach(program::add);
        System.out.println("Part 1 : " + solve1(BigInteger.valueOf(2026)));
        System.out.println("Part 2 : " + solve2(BigInteger.valueOf(2026)));
    }

    static BigInteger solve1(BigInteger acc) {
        for (Instruction op : program) {
            acc = op.apply(acc);
        }
        return acc;
    }

//    static long solve2(BigInteger acc) {
//        Set<Range> ranges = new HashSet<>();
//        ranges.add(Range.ALL);
//        for (Instruction op : program) {
//            Set<Range> next = new HashSet<>();
//            for (Range range : ranges) {
//                next.addAll(op.apply(range));
//            }
//            ranges = next;
//        }
//        return ranges.stream().filter(s -> s.contains(acc)).count();
//    }

    static BigInteger solve2(BigInteger acc) {
        RangeSet ranges =  new RangeSet();
        ranges.add(new Range(acc,acc.add(BigInteger.ONE)));
        int i=0;
        for (Instruction op : program.reversed()) {
            System.out.println(i++ +" \t" + op.name);
            RangeSet next = new RangeSet();
            ranges.stream().map(op::applyBackward).forEach(next::addAll);
            ranges = next;
        }
        return ranges.count();
    }


    static List<Instruction> program = new ArrayList<>();

    static Instruction parseLine(String line) {
        String[] parts = line.split(" ");
        Range apply;
        Range ignore;
        if (parts.length == 9) {
            BigInteger conditionalValue = new BigInteger(parts[8]);
            if (parts[7].equals("<")) {
                apply = new Range(null, conditionalValue);
                ignore = new Range(conditionalValue, null);
            } else {
                apply = new Range(conditionalValue.add(ONE), null);
                ignore = new Range(null, conditionalValue.add(ONE));
            }
        } else {
            apply = Range.ALL;
            ignore = Range.NOTHING;
        }

        if (parts[3].equals("-")) {
            return new Instruction(line, apply, ignore,true, new BigInteger(parts[2]));
        } else {
            return new Instruction(line, apply, ignore,false, new BigInteger(parts[4]));
        }
    }

    static class Instruction {
        String name;
        Range applyRange;
        Range ignoreRange;
        boolean negate;
        BigInteger delta;

        Instruction(String name, Range applyRange, Range ignoreRange, boolean negate, BigInteger delta) {
            this.name = name;
            this.applyRange = applyRange;
            this.ignoreRange = ignoreRange;
            this.negate = negate;
            this.delta = delta;
        }

        public BigInteger apply(BigInteger acc) {
            if (!applyRange.contains(acc)) return acc;
            if (negate) return acc.negate().add(delta);
            return acc.add(delta);
        }

        public Set<Range> apply(Range range) {
            Set<Range> result = new HashSet<>();
            Range ignoredRange = range.intersect(ignoreRange);
            Range operatedRange = range.intersect(applyRange);
            if (negate) {
                operatedRange = operatedRange.negate();
            }
            operatedRange = operatedRange.move(delta);
            if (operatedRange.canMerge(ignoredRange)) {
                addOfNotEmpty(result, operatedRange.merge(ignoredRange));
            } else {
                addOfNotEmpty(result, operatedRange);
                addOfNotEmpty(result, ignoredRange);
            }
            return result;
        }

        private static void addOfNotEmpty(Set<Range> target, Range src) {
            if (!src.isEmpty()) target.add(src);
        }

        public RangeSet applyBackward(RangeSet accSet) {
            RangeSet result = new RangeSet();
            accSet.stream().map(this::applyBackward).forEach(result::addAll);
            return result;
        }

        public RangeSet applyBackward(Range acc) {
            RangeSet result = new RangeSet();
            result.add(acc.intersect(ignoreRange));
            acc = acc.move(delta.negate());
            if (negate) acc = acc.negate();
            result.add(acc.intersect(applyRange));
            return result;
        }
    }
}
