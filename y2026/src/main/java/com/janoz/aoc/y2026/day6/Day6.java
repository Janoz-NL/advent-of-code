package com.janoz.aoc.y2026.day6;

import com.janoz.aoc.collections.AlwaysHashMap;
import com.janoz.aoc.geo.Point;
import com.janoz.aoc.input.AocInput;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Day6 {

    public static void main(String[] args) {
        solve(AocInput.of(2026, 6));
    }

    static void solve(AocInput<String> input) {
        Map<Integer,Set<Integer>> map = fullyConnect(parse(input));
        Integer corner = map.entrySet().parallelStream()
                .filter(e -> e.getValue().size() == 2)
                .findAny()
                .map(Map.Entry::getKey)
                .orElseThrow(() -> new RuntimeException("No corner found"));

        int size = (int)Math.sqrt(map.size()); // It's a square
        if (size * size != map.size()) {
            throw new RuntimeException("Grid not square (" + (size*size) + " != " + map.size() + ")");
        }
        UniqueGrid grid = new UniqueGrid();

        grid.put(new Point(0,0),corner);
        //top row
        for (int x=1; x<size;x++) {
            grid.put(new Point(x,0), getNextBorderNeigbour(map, grid.get(new Point(x-1,0)), grid.get(new Point(x-2, 0))));
        }

        //left row
        grid.put(new Point(0,1), getNextBorderNeigbour(map, grid.get(new Point(0,0)), grid.get(new Point(1,0))));
        for (int y=2; y<size;y++) {
            grid.put(new Point(0,y), getNextBorderNeigbour(map, grid.get(new Point(0,y-1)), grid.get(new Point(0, y-2))));
        }

        //rest
        for (int x=1;x<size;x++) {
            for (int y=1;y<size;y++) {
                Set<Integer> leftNeighbours = map.get(grid.get(new Point(x-1, y)));
                Set<Integer> topNeighbours = map.get(grid.get(new Point(x, y-1)));
                try {
                    grid.put(new Point(x, y), leftNeighbours.stream()
                            .filter(topNeighbours::contains) //find point top and left neighbour has
                            .filter(v -> !grid.containsValue(v)) // that isn't the topleft point
                            .findAny()
                            .orElseThrow(() -> new RuntimeException("No neighbour found")));
                } catch (RuntimeException e) {
                    System.out.println(x +" ," + y);

                    System.out.println("left : " + leftNeighbours.stream().map(i -> ""+i).collect(Collectors.joining(",")));
                    System.out.println("top  : " + leftNeighbours.stream().map(i -> ""+i).collect(Collectors.joining(",")));
                    throw e;
                }
            }
        }

        System.out.println("Part 1: " + grid.get(new Point(size/2,size/2)));


        System.out.println("Part 1: " + findTransformations(grid.get(1), new Point(47,30))
                .filter(t -> t.apply(grid.get(2)).equals(new Point(29,59)))
                .filter(t -> t.apply(grid.get(3)).equals(new Point(56,35)))
                        .findAny()
                        .map(t -> t.apply(grid.get(2026)))
                        .orElseThrow(() -> new RuntimeException("No transformation found")));
    }

    /**
     *
     * @param map using this map
     * @param cur find the neighbour if this point that is also on the border
     * @param prev but it is not this point
     * @return the neighbour
     */
    private static Integer getNextBorderNeigbour(Map<Integer, Set<Integer>> map, Integer cur, Integer prev) {
        return map.get(cur).stream()
                .filter(x -> !x.equals(prev))
                .filter(i -> map.get(i).size() <= 3)
                .findAny()
                .orElseThrow(() -> new RuntimeException("No neighbour found"));
    }

    /**
     * Add all backward connections
     * @param map map with forward connections
     */
    static Map<Integer,Set<Integer>> fullyConnect(Map<Integer, Set<Integer>> map) {
        Map<Integer,Set<Integer>> fullMap = new AlwaysHashMap<>(() -> new HashSet<>());
        map.forEach((k,v)->fullMap.get(k).addAll(v));

        map.forEach((k, vs) -> vs.forEach(v -> fullMap.get(v).add(k)));
        return fullMap;
    }

    static Map<Integer,Set<Integer>> parse(AocInput<String> input){
        return input.stream().map(s -> s.split("-")).collect(Collectors.toMap(
                s -> {
                    long candidate = Long.parseLong(s[0]);
                    if (candidate > Integer.MAX_VALUE) System.out.println("candidate is greater than Integer.MAX_VALUE");
                    return (int)candidate;
                },
                s -> {
                    Set<Integer> result = new HashSet<>();
                    Arrays.stream(s[1].split(",")).map(Integer::parseInt).forEach(result::add);
                    return result;
                    }
        ));
    }

    private static class UniqueGrid {
        Map<Point, Integer> grid = new HashMap<>();
        Map<Integer, Point> reverseGrid = new HashMap<>();

        void put(Point p, Integer v) {
            grid.put(p,v);
            reverseGrid.put(v,p);
        }

        Integer get(Point p) {
            return grid.get(p);
        }

        Point get(Integer v) {
            return reverseGrid.get(v);
        }

        boolean containsValue(Integer v) {
            return reverseGrid.containsKey(v);
        }
    }

    interface Transformation extends Function<Point, Point> {}

    static Stream<Transformation> findTransformations(Point src, Point dest) {
        return Arrays.stream(new Transformation[] {
                p -> new Point(p.x   +(dest.x-src.x)  ,p.y  +(dest.y-src.y)),
                p -> new Point(-p.x  +(dest.x+src.x)  ,p.y  +(dest.y-src.y)),
                p -> new Point(-p.x  +(dest.x+src.x)  ,-p.y +(dest.x+src.x)),
                p -> new Point(p.x   +(dest.x-src.x)  ,-p.y +(dest.x+src.x)),
                p -> new Point(p.y   +(dest.x-src.y)  ,p.x  +(dest.y-src.x)),
                p -> new Point(-p.y  +(dest.x+src.y)  ,p.x  +(dest.y-src.x)),
                p -> new Point(-p.y  +(dest.x+src.y)  ,p.x  +(dest.y+src.x)),
                p -> new Point(p.y   +(dest.x-src.y)  ,-p.x +(dest.y+src.x)),
                }
        );
    }
}
