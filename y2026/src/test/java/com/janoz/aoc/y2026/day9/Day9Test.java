package com.janoz.aoc.y2026.day9;

import com.janoz.aoc.geo.Point;
import com.janoz.aoc.input.AocInput;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class Day9Test {

    static String INPUT = """
            ...#..
            ......
            F...F.
            L..7..
            ......
            ...#..
            """;

    static String INPUT_EXPECTED = """
            F-7#F7
            L7|FJ|
            FJLJFJ
            L7F7L7
            FJ|L7|
            L-J#LJ
            """;

    static String INPUT2 = """
            ..........
            .|.F..|...
            ..|....-..
            ...L.F-..J
            L...#...-.
            .....-...|
            ..7#L..|..
            |.........
            ..||..-.-.
            ..........
            """;

    static String INPUT2_EXPECTED = """
            F7F-7F7F-7
            |||FJ||L7|
            ||||FJL-J|
            |LJLJF---J
            L--7#L---7
            F--JF-7F7|
            |F7#L7||||
            |||F7|LJLJ
            |||||L---7
            LJLJL----J
            """;

    static String INPUT_SCORE1 = """
            F-7
            |#|
            L-J
            """;

    static String INPUT_SCORE2 = """
            F7F-.....7
            |||F..|L..
            ..||FJL-..
            ...LJF-..J
            L..7#L..-7
            F..JF-.F7|
            |F7#L..|||
            |||F...JLJ
            ||||..---7
            LJLJL----J
            """;

    @Test
    void solve1() {
        Day9.read(AocInput.ofString(INPUT));
        assertThat(Day9.solve1()).isEqualTo(290521L);
        Day9.read(AocInput.ofString(INPUT2));
        assertThat(Day9.solve1()).isEqualTo(1853455L);
    }

    @Test
    void solve2() {
        Day9.read(AocInput.ofString(INPUT));
        Day9.deduceBoard();
        long cost = Day9.solve2();
        assertThat(Day9.board.toString((c -> ""+c))).isEqualTo(INPUT_EXPECTED);
        assertThat(cost).isEqualTo(662985L);

        Day9.read(AocInput.ofString(INPUT2));
        Day9.deduceBoard();
        cost = Day9.solve2();
        assertThat(Day9.board.toString((c -> ""+c))).isEqualTo(INPUT2_EXPECTED);
        assertThat(cost).isEqualTo(2663193L);

    }

    @Test
    void testLength() {
        Day9.read(AocInput.ofString(INPUT_SCORE1));
        assertThat(Day9.length(new Point(0,0))).isEqualTo(8L);
    }

    @Test
    void testScore() {
        Day9.read(AocInput.ofString(INPUT_SCORE1));
        assertThat(Day9.calculatePrintTime()).isEqualTo(50104L);
        Day9.read(AocInput.ofString(INPUT_SCORE2));
        assertThat(Day9.calculatePrintTime()).isEqualTo(1853455L);
    }
}
