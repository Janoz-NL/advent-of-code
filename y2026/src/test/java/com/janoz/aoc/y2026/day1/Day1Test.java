package com.janoz.aoc.y2026.day1;

import com.janoz.aoc.input.AocInput;
import org.junit.jupiter.api.Test;

class Day1Test {

    static final String TEST_INPUT = """
            57
            57
            55
            57
            76
            78
            57
            45
            43
            78
            43
            76
            43
            78
            57
            45
            57
            76
            43
            43
            76
            """;

    @Test
    void test() {
        Day1.solve(AocInput.ofString(TEST_INPUT));
    }
}
