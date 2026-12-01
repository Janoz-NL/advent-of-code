package com.janoz.aoc.y2026.day1;

import com.janoz.aoc.collections.Histogram;
import com.janoz.aoc.input.AocInput;

import java.util.List;

public class Day1 {

    public static void main(String[] args) {
        solve(AocInput.of(2026,1));
    }

    static void solve(AocInput<String> input) {
        Histogram<Long, Long> histogram = Histogram.longHistogram();
        input.stream().map(Long::parseLong).forEach(histogram::inc);
        List<Long> frequencies = histogram.sorted(Long::compareTo);

        long part1 = frequencies.stream().mapToLong(Long::longValue).limit(3).reduce(1L, (a, b)->a*b);

        long part2 = frequencies.reversed().stream().mapToLong(Long::longValue).limit(3).reduce(1L, (a, b)->a*b);

        System.out.println("Part 1: " + part1);
        System.out.println("Part 2: " + part2);


    }
}
