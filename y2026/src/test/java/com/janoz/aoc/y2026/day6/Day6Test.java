package com.janoz.aoc.y2026.day6;

import com.janoz.aoc.input.AocInput;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.FileNotFoundException;

import static org.assertj.core.api.Assertions.assertThat;

class Day6Test {

    static final String INPUT= """
            7-8
            6-9,8
            1-4,6
            5-7,6,2
            9-2,4
            3-1
            8-3
            """;

    @Test
    void solveExample() {
        Day6.solve(AocInput.ofString(INPUT));
    }

    @Disabled
    @Test
    void solveClannenge1() throws FileNotFoundException {
        AocInput<String> input = AocInput.ofFile(new File("../challenges/aoc-2026-day-06-challenge-3.txt"));
        Day6.solve(input);
    }



}

