package com.janoz.aoc.y2026.day10;

import com.janoz.aoc.algorithms.PFABuilder;
import com.janoz.aoc.algorithms.PathFindingAlgorithm;
import com.janoz.aoc.geo.GrowingGrid;
import com.janoz.aoc.geo.Point;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class CrystalMap {
    GrowingGrid<Character> map;
    Set<Point> shelters = new HashSet<>();
    RobotPositions robotPositions;
    PathFindingAlgorithm<Point> dijkstra;

    CrystalMap(Iterator<String> input) {
        Set<Point> robots = new HashSet<>();
        map = GrowingGrid.readGrid(input, (p, c) -> {
            if (c == '@') {
                robots.add(p);
            } else if (c == 'S') {
                shelters.add(p);
            }
        });
        robots.forEach(p -> map.put(p, '.'));
        shelters.forEach(p -> map.put(p, '.'));
        robotPositions = new RobotPositions(robots);
        dijkstra = PFABuilder.forPoints()
                .addValidToPredicate(p -> map.isEmpty(p))
                .asDijkstra();
        dijkstra.calculate(shelters);
    }

    long getInstructions() {
        return robotPositions.stream().mapToLong(dijkstra::getDistance).sum();
    }

    long getBroadcastInstructions() {
        PathFindingAlgorithm<RobotPositions> pfa = PFABuilder
                .forType(RobotPositions.class)
                .withNeighbourProducer(RobotPositions::getNeighbours)
                .withDistanceCalculator((f,t) -> 1L)
                .withTargetPredicate(rp -> rp.robots.equals(shelters))
                .asAStar(RobotPositions::getHeuristic);
        return pfa.calculate(robotPositions);
    }

    class RobotPositions {
        final private Set<Point> robots;
        private long heuristic =  -1;

        RobotPositions(Set<Point> robots ) {
            this.robots = robots;
        }

        long getHeuristic() {
            if (heuristic == -1) {
                heuristic = robots.stream()
                        .mapToLong(p -> dijkstra.getDistance(p)).max()
                        .orElseThrow();
            }
            return heuristic;
        }

        Set<RobotPositions> getNeighbours() {
            HashSet<RobotPositions> neighbours = new HashSet<>();
            neighbours.add(new RobotPositions(stream().map(p -> map.isEmpty(p.north())?p.north():p).collect(Collectors.toSet())));
            neighbours.add(new RobotPositions(stream().map(p -> map.isEmpty(p.east())?p.east():p).collect(Collectors.toSet())));
            neighbours.add(new RobotPositions(stream().map(p -> map.isEmpty(p.south())?p.south():p).collect(Collectors.toSet())));
            neighbours.add(new RobotPositions(stream().map(p -> map.isEmpty(p.west())?p.west():p).collect(Collectors.toSet())));
            return neighbours;
        }

        public Stream<Point> stream() {
            return robots.stream();
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            RobotPositions that = (RobotPositions) o;
            return Objects.equals(robots, that.robots);
        }

        @Override
        public int hashCode() {
            return Objects.hashCode(robots);
        }
    }
}
