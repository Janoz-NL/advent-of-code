package com.janoz.aoc.y2026.day11;

import com.janoz.aoc.input.AocInput;
import org.junit.jupiter.api.Test;

import java.math.BigInteger;
import java.util.function.LongUnaryOperator;

import static org.assertj.core.api.Assertions.assertThat;

class Day11Test {

    static String INPUT = """
            acc = acc + 48 if acc < 460
            acc = 1538 - acc
            acc = 2109 - acc if acc > 1055
            acc = acc + 513
            acc = acc + -8 if acc > 1554
            acc = 3937 - acc
            acc = 4773 - acc if acc > 2385
            acc = acc + 1 if acc > 2380
            acc = 4765 - acc if acc < 2382
            acc = acc + -1 if acc < 2384
            acc = 4769 - acc if acc < 2385
            acc = acc + -359
            """;

    @Test
    void solve() {
        Day11.solve(AocInput.ofString(INPUT));
    }


    @Test
    void testOperation() {
        Day11.program.clear();
        Day11.parseLine("acc = acc + 45");
        assertThat(Day11.solve1(of(10))).isEqualTo(of(55));

        Day11.program.clear();
        Day11.parseLine("acc = acc + 45 if acc < 40");
        assertThat(Day11.solve1(of(10))).isEqualTo(of(55));
        assertThat(Day11.solve1(of(39))).isEqualTo(of(84));
        assertThat(Day11.solve1(of(40))).isEqualTo(of(40));
        assertThat(Day11.solve1(of(41))).isEqualTo(of(41));

        Day11.program.clear();
        Day11.parseLine("acc = 45 - acc");
        assertThat(Day11.solve1(of(10))).isEqualTo(of(35));

        Day11.program.clear();
        Day11.parseLine("acc = 45 - acc if acc < 15");
        assertThat(Day11.solve1(of(14))).isEqualTo(of(31));
        assertThat(Day11.solve1(of(15))).isEqualTo(of(15));
        assertThat(Day11.solve1(of(16))).isEqualTo(of(16));

        Day11.program.clear();
    }


    @Test
    void testApplyBackward() {
        Day11.Instruction instruction;
        instruction = Day11.parseLine("acc = acc + 45");
        RangeSet result = instruction.applyBackward(new Range(of(10),of(11)));

        Day11.program.clear();
        Day11.parseLine("acc = acc + 45 if acc < 40");
        assertThat(Day11.solve1(of(10))).isEqualTo(of(55));
        assertThat(Day11.solve1(of(39))).isEqualTo(of(84));
        assertThat(Day11.solve1(of(40))).isEqualTo(of(40));
        assertThat(Day11.solve1(of(41))).isEqualTo(of(41));

        Day11.program.clear();
        Day11.parseLine("acc = 45 - acc");
        assertThat(Day11.solve1(of(10))).isEqualTo(of(35));

        Day11.program.clear();
        Day11.parseLine("acc = 45 - acc if acc < 15");
        assertThat(Day11.solve1(of(14))).isEqualTo(of(31));
        assertThat(Day11.solve1(of(15))).isEqualTo(of(15));
        assertThat(Day11.solve1(of(16))).isEqualTo(of(16));

        Day11.program.clear();
    }

    static LongUnaryOperator wrap(Day11.Instruction op) {
        return l -> op.apply(BigInteger.valueOf(l)).longValue();
    }

    static BigInteger of(long l) {
        return BigInteger.valueOf(l);
    }
}
