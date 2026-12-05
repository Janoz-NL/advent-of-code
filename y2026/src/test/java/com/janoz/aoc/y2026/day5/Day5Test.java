package com.janoz.aoc.y2026.day5;

import com.janoz.aoc.input.AocInput;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day5Test {

    @Test
    void solve() {
        Day5.solve(AocInput.ofString("[9] [*9] [/2] [1->9] [oct] [bksp]"));
    }

    @Test
    void press() {
        assertThat(Day5.press(0,3)).isEqualTo(3);
        assertThat(Day5.press(3,3)).isEqualTo(33);
    }

    @Test
    void mul() {
        assertThat(Day5.mul(0,11)).isEqualTo(0);
        assertThat(Day5.mul(123,11)).isEqualTo(1353);
    }

    @Test
    void div() {
        assertThat(Day5.div(118,7)).isEqualTo(16);
        assertThat(Day5.div(16,7)).isEqualTo(2);
    }

    @Test
    void replace() {
        assertThat(Day5.replace(101,1,8)).isEqualTo(808);
        assertThat(Day5.replace(0,0,8)).isEqualTo(8);
    }

    @Test
    void oct() {
        assertThat(Day5.oct(1)).isEqualTo(1);
        assertThat(Day5.oct(123)).isEqualTo(173);
        assertThat(Day5.oct(173)).isEqualTo(255);
    }

    @Test
    void bksp() {
        assertThat(Day5.bksp(26)).isEqualTo(2);
        assertThat(Day5.bksp(2)).isEqualTo(0);
        assertThat(Day5.bksp(0)).isEqualTo(0);
    }
}
