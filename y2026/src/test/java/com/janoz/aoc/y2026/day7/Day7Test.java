package com.janoz.aoc.y2026.day7;

import com.janoz.aoc.geo.Point;
import com.janoz.aoc.input.AocInput;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day7Test {

    static String INPUT = """
            A is at 10606,13707
            B is +17,-161 from A
            C is -91,+60 from D
            E is at 10379,13888
            G is +0,-0 from H
            SHOVEL is between F and C
            F is at 9960,13817
            D is between E and B
            """;

    @Test
    void solve() {
        Day7z3.solve(AocInput.ofString(INPUT));
    }

    @Test
    void testBetween() {
        Point a = new Point(1,2);
        Point m = new Point(3,8);
        Point b = new Point(5,14);

        Day7.instructionMap.clear();
        Day7.solved.put("A",a);
        Day7.solved.put("B",b);
        assertThat(new Day7.InBetweenInstruction("A", "B").get()).isEqualTo(m);
    }

    @Test
    void testExtend() {
        Point a = new Point(1,2);
        Point m = new Point(3,8);
        Point b = new Point(5,14);

        Day7.solved.clear();
        Day7.solved.put("A",a);
        Day7.solved.put("M",m);
        assertThat(new Day7.ExtendInstruction("A", "M").get()).isEqualTo(b);
    }
}
