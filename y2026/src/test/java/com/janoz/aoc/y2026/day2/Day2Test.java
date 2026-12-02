package com.janoz.aoc.y2026.day2;

import com.janoz.aoc.input.AocInput;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day2Test {


    @Test
    void test1() {
        assertThat(Day2.solve1(Day2.parseInput(AocInput.ofString("obbvb")))).isEqualTo(16);
        assertThat(Day2.solve1(Day2.parseInput(AocInput.ofString("roygbv")))).isEqualTo(11);
        assertThat(Day2.solve1(Day2.parseInput(AocInput.ofString("vbgyor")))).isEqualTo(30);
        assertThat(Day2.solve1(Day2.parseInput(AocInput.ofString("vvvvvv")))).isEqualTo(35);
    }

    @Test
    void test2() {
        assertThat(Day2.solve2(Day2.parseInput(AocInput.ofString("rybryb")))).isEqualTo(32);
        assertThat(Day2.solve2(Day2.parseInput(AocInput.ofString("vrvbvg")))).isEqualTo(33);
        assertThat(Day2.solve2(Day2.parseInput(AocInput.ofString("groovyyoyo")))).isEqualTo(55);
        assertThat(Day2.solve2(Day2.parseInput(AocInput.ofString("roygbvroygbvroygbv")))).isEqualTo(103);
    }
}

