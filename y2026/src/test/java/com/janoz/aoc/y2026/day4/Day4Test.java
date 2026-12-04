package com.janoz.aoc.y2026.day4;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day4Test {

    @Test
    void testMinInstructions() {
        assertThat(Day4.minInstructions("rgbrgbrgbr")).isEqualTo(3);
        assertThat(Day4.minInstructions("?rv")).isEqualTo(2);
        assertThat(Day4.minInstructions("o??v???y")).isEqualTo(5);
        assertThat(Day4.minInstructions("??bg?v??")).isEqualTo(4);
        assertThat(Day4.minInstructions("??b?????")).isEqualTo(1);
        assertThat(Day4.minInstructions("???")).isEqualTo(1);
    }
}
