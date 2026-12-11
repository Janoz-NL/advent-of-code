package com.janoz.aoc.y2026.day11;

import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.assertj.core.api.Assertions.assertThat;

class RangeSetTest {

    @Test
    void testAdd() {
        RangeSet rangeSet = new RangeSet();
        rangeSet.add(range(2,4));
        assertThat(rangeSet.stream()).containsExactly(
                range(2,4));
        rangeSet.add(range(5,7));
        assertThat(rangeSet.stream()).containsExactlyInAnyOrder(
                range(2,4),
                range(5,7));

        rangeSet.add(range(7,8));
        assertThat(rangeSet.stream()).containsExactlyInAnyOrder(
                range(2,4),
                range(5,8));

        rangeSet.add(range(1,2));
        assertThat(rangeSet.stream()).containsExactlyInAnyOrder(
                range(1,4),
                range(5,8));

        rangeSet.add(range(4,5));
        assertThat(rangeSet.stream()).containsExactlyInAnyOrder(
                range(1,8));
    }

    @Test
    void testCount() {
        RangeSet rangeSet = new RangeSet();
        rangeSet.add(range(2,4)); //2
        rangeSet.add(range(5,7)); //2
        assertThat(rangeSet.count()).isEqualTo(BigInteger.valueOf(4));
    }


    Range range(int min, int max) {
        return new Range(BigInteger.valueOf(min), BigInteger.valueOf(max));
    }
}
