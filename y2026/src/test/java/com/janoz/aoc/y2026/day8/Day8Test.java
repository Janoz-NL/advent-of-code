package com.janoz.aoc.y2026.day8;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day8Test {

    static String INPUT = """
            Seed: abcde
            Password start: 60
            Password length: 8
            """;


    @Test
    void test() {
        Day8.seed = "abcde";
        assertThat(Day8.getPassword(60 - 1,8)).isEqualTo("dceacbed");
        assertThat(Day8.getPassword(Day8.offset + 60 -1,8)).isEqualTo("edebcaac");
    }

    @Test
    void testMapping() {
        Day8.seed = "0123456789"; //5
        assertThat(Day8.mapToSeed(10)).isEqualTo(0);
        assertThat(Day8.mapToSeed(11)).isEqualTo(2);
        assertThat(Day8.mapToSeed(12)).isEqualTo(1);
        assertThat(Day8.mapToSeed(13)).isEqualTo(4);
        assertThat(Day8.mapToSeed(14)).isEqualTo(3);
        assertThat(Day8.mapToSeed(15)).isEqualTo(2);
        assertThat(Day8.mapToSeed(16)).isEqualTo(6);
        assertThat(Day8.mapToSeed(17)).isEqualTo(5);
        assertThat(Day8.mapToSeed(18)).isEqualTo(4);
        assertThat(Day8.mapToSeed(19)).isEqualTo(3);
    }

    @Test
    void testGenerationExample() {
        Day8.seed = "abcde";
        String expected = "abcdeacbedccaedebcaecdebcaaccdebcdeaccdebbedeaccde";
        for (int i=0;i<20;i++) {
            assertThat(Day8.seed.charAt((int)Day8.mapToSeed(i))).isEqualTo(expected.charAt(i));
        }
    }

    @Test
    void testMapToSeed() {
        Day8.seed = "abcd"; // l = 4
        Day8.mapToSeed(5); // n=1
        Day8.mapToSeed(6); // n=2
    }

    @Test
    void testSizeAssumption() {
        long total = 0;
        for (long n=1; n<12; n++) {
            total += n;
            assertThat(Day8.totalAddedInStep(n)).isEqualTo(total);
        }
    }
}


