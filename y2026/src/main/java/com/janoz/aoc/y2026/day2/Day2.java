package com.janoz.aoc.y2026.day2;

import com.janoz.aoc.input.AocInput;

public class Day2 {

    public static void main(String[] args) {
        solve(AocInput.of(2026,2));
    }

    static void solve(AocInput<String> input) {
        int[] waypoints = parseInput(input);
        System.out.println("Part 1 : " + solve1(waypoints));
        System.out.println("Part 2 : " + solve2(waypoints));
    }

    static long solve1(int[] waypoints) {
        int curpos = 0;
        for (int waypoint : waypoints) {
            int curWaypoint = curpos % 6;
            if (curWaypoint >= waypoint) {
                curpos = curpos + 6 ;
            }
            curpos = curpos + (waypoint - curWaypoint);
        }
        return curpos;
    }

    static long solve2(int[] waypoints) {
        long[] waypointMap = new long[6];
        for (int i :  waypoints) {
            waypointMap[i]++;
        }
        long curpos = 0;
        while (!mapIsEmpty(waypointMap)) {
            int curWaypoint = (int)(curpos % 6);
            curpos = curpos + (6 * waypointMap[curWaypoint]);
            waypointMap[curWaypoint] = 0;
            for (int i = 5; i > 0; i--) {
                int candidate = (curWaypoint + i) % 6;
                if (waypointMap[candidate] > 0) {
                    curpos = curpos + i;
                    waypointMap[candidate]--;
                    break;
                }
            }
        }
        return curpos;
    }

    static boolean mapIsEmpty(long[] map) {
        for (long l : map) {
            if (l > 0) return false;
        }
        return true;
    }

    static int[] parseInput(AocInput<String> input) {
        String waypointStr = input.asList().getFirst();
        int[] waypoints = new int[waypointStr.length()];
        for (int i = 0; i < waypoints.length; i++) {
            waypoints[i] = map(waypointStr.charAt(i));
        }
        return waypoints;
    }

    private static int map(char c) {
        return switch (c) {
            case 'r' -> 0;
            case 'o' -> 1;
            case 'y' -> 2;
            case 'g' -> 3;
            case 'b' -> 4;
            case 'v' -> 5;
            default -> throw new IllegalArgumentException();
        };
    }
}
