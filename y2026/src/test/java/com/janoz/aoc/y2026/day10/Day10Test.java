package com.janoz.aoc.y2026.day10;

import com.janoz.aoc.input.AocInput;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day10Test {

    static String INPUT = """
            ###################
            #@#...#@....#@....#
            #.#.#.#.###.#.#####
            #...#.#.#.#.#.#...#
            #.#####.#.#.#.#.#.#
            #....S#...#S#...#S#
            ###################
            
            #########################
            #@..#.#@....#@..#.#@....#
            #.###.#.#####.#.#.#####.#
            #.....#.#...#.#.#.#.#...#
            #####.#.#.###.###.#.#.###
            #....S#....S#....S#....S#
            #########################
            
            #########################
            #@..#...#@....#.#@......#
            #.#.#.#.#.#####.#.#.#####
            #.#...#.#.#.....#.#.....#
            #.#######.#.###.#.#####.#
            #...#...#.#...#.#.#...#.#
            #.#.#.###.###.#.#.###.#.#
            #.#....S#.....#S#...#..S#
            #########################
            """;

    @Test
    void solve() {
        Day10.solve(AocInput.ofString(INPUT));
        System.out.println(21 * 34 * 16);
    }

    @Test
    void testCrystalMap() {
        CrystalMap map = new CrystalMap(AocInput.ofString(INPUT).iterator());
        System.out.println(map.map.toString(c->c+""));
        System.out.println(map.getInstructions());
        System.out.println(map.getBroadcastInstructions());
    }
}
