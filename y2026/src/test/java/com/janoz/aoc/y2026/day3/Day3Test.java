package com.janoz.aoc.y2026.day3;

import com.janoz.aoc.input.AocInput;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day3Test {

    static final String INPUT_1 = """
            #...#
            .....
            .....
            .....
            #...#
            """;
    static final String INPUT_2 = """
            #####
            #####
            #####
            #####
            #####
            """;
    static final String INPUT_3 = """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
            """;
    static final String INPUT_4 = """
            #..#..#
            .......
            .......
            #..#..#
            .......
            .......
            #..#..#
            """;
    static final String INPUT_5 = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
            """;
    @Test
    void testSolve1() {
        assertThat(Day3.solve1(Day3.parseInput(AocInput.ofString(INPUT_2)))).isEqualTo(30L);
    }

    @Test
    void testSolve2() {
        assertThat(Day3.solve2(Day3.parseInput(AocInput.ofString(INPUT_3)))).isEqualTo(1L);
        assertThat(Day3.solve2(Day3.parseInput(AocInput.ofString(INPUT_4)))).isEqualTo(6L);
        assertThat(Day3.solve2(Day3.parseInput(AocInput.ofString(INPUT_5)))).isEqualTo(5L);
    }

    @Disabled
    @Test
    void generateGif() {
        Day3.generateGif(AocInput.of(2026,3));
    }
}
