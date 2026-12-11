package com.janoz.aoc.y2026.day11;

import org.junit.jupiter.api.Test;

import java.math.BigInteger;

import static org.assertj.core.api.Assertions.assertThat;

class RangeTest {

    @Test
    void testConstructor() {
        Range r;
        r = new Range(BigInteger.ZERO, BigInteger.ONE);
        assertThat(r.size()).isEqualTo(BigInteger.ONE);
        assertThat(r.isEmpty()).isEqualTo(false);
        r = new Range(BigInteger.ZERO, BigInteger.ZERO);
        assertThat(r.size()).isEqualTo(BigInteger.ZERO);
        assertThat(r.isEmpty()).isEqualTo(true);
        r = new Range(BigInteger.ONE, BigInteger.ONE);
        assertThat(r.size()).isEqualTo(BigInteger.ZERO);
        assertThat(r.isEmpty()).isEqualTo(true);
        r = new Range(BigInteger.ONE, BigInteger.ZERO);
        assertThat(r.size()).isEqualTo(BigInteger.ZERO);
        assertThat(r.isEmpty()).isEqualTo(true);
    }

    @Test
    void testRangeContains() {
        Range r;
        r = new Range(of(1),of(3));
        assertThat(r.contains(of(0))).isFalse();
        assertThat(r.contains(of(1))).isTrue();
        assertThat(r.contains(of(2))).isTrue();
        assertThat(r.contains(of(3))).isFalse();
        assertThat(r.contains(of(4))).isFalse();
        r = new Range(null,of(3));
        assertThat(r.contains(of(2))).isTrue();
        assertThat(r.contains(of(3))).isFalse();
        assertThat(r.contains(of(4))).isFalse();
        r = new Range(of(3),null);
        assertThat(r.contains(of(2))).isFalse();
        assertThat(r.contains(of(3))).isTrue();
        assertThat(r.contains(of(4))).isTrue();
    }

    @Test
    void testRangeOverlap() {
        Range r;
        r = new Range(of(3),of(6));
        assertThat(r.overlaps(new Range(of(0),of(2)))).isFalse();
        assertThat(r.overlaps(new Range(of(0),of(3)))).isFalse();
        assertThat(r.overlaps(new Range(of(0),of(4)))).isTrue();
        assertThat(r.overlaps(new Range(of(3),of(5)))).isTrue();
        assertThat(r.overlaps(new Range(of(4),of(5)))).isTrue();
        assertThat(r.overlaps(new Range(of(4),of(6)))).isTrue();
        assertThat(r.overlaps(new Range(of(4),of(7)))).isTrue();
        assertThat(r.overlaps(new Range(of(6),of(7)))).isFalse();
        assertThat(r.overlaps(new Range(of(7),of(9)))).isFalse();

        Range r2;
        r2 = new Range(null, of(2));
        assertThat(r2.overlaps(r)).isFalse();
        assertThat(r.overlaps(r2)).isFalse();
        r2 = new Range(null, of(3));
        assertThat(r2.overlaps(r)).isFalse();
        assertThat(r.overlaps(r2)).isFalse();
        r2 = new Range(null, of(4));
        assertThat(r2.overlaps(r)).isTrue();
        assertThat(r.overlaps(r2)).isTrue();

        r2 = new Range(null, null);
        assertThat(r2.overlaps(r)).isTrue();
        assertThat(r.overlaps(r2)).isTrue();

        r2 = new Range(of(5), null);
        assertThat(r2.overlaps(r)).isTrue();
        assertThat(r.overlaps(r2)).isTrue();
        r2 = new Range(of(6), null);
        assertThat(r2.overlaps(r)).isFalse();
        assertThat(r.overlaps(r2)).isFalse();
        r2 = new Range(of(7), null);
        assertThat(r2.overlaps(r)).isFalse();
        assertThat(r.overlaps(r2)).isFalse();
    }

    @Test
    void testRangeTouches() {
        Range r;
        r = new Range(of(3),of(6));
        assertThat(r.touches(new Range(of(0),of(2)))).isFalse();
        assertThat(r.touches(new Range(of(0),of(3)))).isTrue();
        assertThat(r.touches(new Range(of(0),of(4)))).isFalse();
        assertThat(r.touches(new Range(of(0),of(8)))).isFalse();
        assertThat(r.touches(new Range(of(5),of(8)))).isFalse();
        assertThat(r.touches(new Range(of(6),of(8)))).isTrue();
        assertThat(r.touches(new Range(of(7),of(8)))).isFalse();

        Range r2;
        r2 = new Range(null, of(2));
        assertThat(r2.touches(r)).isFalse();
        assertThat(r.touches(r2)).isFalse();
        r2 = new Range(null, of(3));
        assertThat(r2.touches(r)).isTrue();
        assertThat(r.touches(r2)).isTrue();

        r2 = new Range(of(6), null);
        assertThat(r2.touches(r)).isTrue();
        assertThat(r.touches(r2)).isTrue();
        r2 = new Range(of(7), null);
        assertThat(r2.touches(r)).isFalse();
        assertThat(r.touches(r2)).isFalse();
    }

    @Test
    void testBefore() {
        Range r = new Range(of(3), of(6));
        assertThat(r.isBefore(of(7))).isTrue();
        assertThat(r.isBefore(of(6))).isTrue();
        assertThat(r.isBefore(of(5))).isFalse();
        assertThat(r.isBefore(of(3))).isFalse();
        assertThat(r.isBefore(of(2))).isFalse();
        r = new Range(null, of(6));
        assertThat(r.isBefore(of(5))).isFalse();
        assertThat(r.isBefore(of(6))).isTrue();
        assertThat(r.isBefore(of(7))).isTrue();
        r = new Range(null, null);
        assertThat(r.isBefore(of (5))).isFalse();
        r = new Range(of(3), null);
        assertThat(r.isBefore(of(2))).isFalse();
        assertThat(r.isBefore(of(3))).isFalse();
        assertThat(r.isBefore(of(4))).isFalse();

    }

    @Test
    void testAfter() {
        Range r = new Range(of(3), of(6));
        assertThat(r.isAfter(of(7))).isFalse();
        assertThat(r.isAfter(of(6))).isFalse();
        assertThat(r.isAfter(of(5))).isFalse();
        assertThat(r.isAfter(of(3))).isFalse();
        assertThat(r.isAfter(of(2))).isTrue();
        r = new Range(null, of(6));
        assertThat(r.isAfter(of (5))).isFalse();
        assertThat(r.isAfter(of (6))).isFalse();
        assertThat(r.isAfter(of (7))).isFalse();
        r = new Range(null, null);
        assertThat(r.isAfter(of (6))).isFalse();
        r = new Range(of(3), null);
        assertThat(r.isAfter(of (2))).isTrue();
        assertThat(r.isAfter(of (3))).isFalse();
        assertThat(r.isAfter(of (4))).isFalse();

    }


    static BigInteger of(long l) {
        return BigInteger.valueOf(l);
    }

    @Test
    void testMerge()  {
        assertMerge(new Range(of(1), of(2)), new Range(of(2), of(4)),  new Range(of(1), of(4)));
        assertMerge(new Range(of(1), of(3)), new Range(of(2), of(4)),  new Range(of(1), of(4)));
        assertMerge(new Range(null, of(3)), new Range(of(2), of(4)),  new Range(null, of(4)));
        assertMerge(new Range(of(1), of(2)), new Range(of(2), null),  new Range(of(1), null));
        assertMerge(new Range(of(1), null), new Range(null, of(4)),  new Range(null,null));
    }

    private void assertMerge(Range r1, Range r2, Range expected) {
        assertThat(r1.merge(r2)).isEqualTo(expected);
        assertThat(r2.merge(r1)).isEqualTo(expected);
    }

    @Test
    void testEquals() {
        assertThat(new  Range(of(1), of(1))).isEqualTo(new Range(of(2), of(2)));
    }

    @Test
    void testNegate() {
        Range r;
        r = new Range(of(1), of(2));
        assertThat(r.negate()).isEqualTo(new  Range(of(-1), of(0)));
        r = new Range(null, of(2));
        assertThat(r.negate()).isEqualTo(new  Range(of(-1), null));
        r = new Range(null, null);
        assertThat(r.negate()).isEqualTo(new  Range(null, null));
        r = new Range(of(2), null);
        assertThat(r.negate()).isEqualTo(new  Range(null, of(-1)));
    }

    @Test
    void testMove() {
        Range r;
        r = new Range(of(1), of(2));
        assertThat(r.move(BigInteger.ONE)).isEqualTo(new  Range(of(2), of(3)));
        r = new Range(null, of(2));
        assertThat(r.move(BigInteger.ONE)).isEqualTo(new  Range(null, of(3)));
        r = new Range(null, null);
        assertThat(r.move(BigInteger.ONE)).isEqualTo(new  Range(null, null));
        r = new Range(of(2), null);
        assertThat(r.move(BigInteger.ONE)).isEqualTo(new  Range(of(3), null));
    }


}
