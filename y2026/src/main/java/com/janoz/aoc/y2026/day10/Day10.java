package com.janoz.aoc.y2026.day10;

import com.janoz.aoc.input.AocInput;

import java.util.ArrayList;
import java.util.List;

public class Day10 {
    public static void main(String[] args) {
        solve(AocInput.of(2026,10));
    }

    static void solve(AocInput<String> input) {
        List<CrystalMap> maps = readMaps(input);
        System.out.println("Part 1 : " + maps.stream().mapToLong(CrystalMap::getInstructions).reduce(1, (a,b)->a*b));
        System.out.println("Part 2 : " + maps.stream().mapToLong(CrystalMap::getBroadcastInstructions).reduce(1, (a,b)->a*b));
    }

    static List<CrystalMap> readMaps(AocInput<String> input) {
        List<CrystalMap> maps = new ArrayList<>();
        while (input.hasNextPart()) {
            maps.add(new CrystalMap(input.iterator()));
        }
        return maps;
    }
}
