package com.janoz.aoc.y2026.day12;

import com.janoz.aoc.geo.Grid;
import com.janoz.aoc.geo.GrowingGrid;
import com.janoz.aoc.graphs.Edge;
import com.janoz.aoc.graphs.Node;
import com.janoz.aoc.input.AocInput;

import java.util.HashMap;
import java.util.Map;

public class Day12 {
    public static void main(String[] args) {
        System.out.println("Part 1 : " + solve(AocInput.of(2026,12)));
    }

    static int width;
    static int height;

    static Long solve(AocInput<String> input) {
        readInput(input);
        Grid<Character> aGrid = recursiveMaps.values().iterator().next();
        width = aGrid.getWidth();
        height = aGrid.getHeight();


        for (int i = 0; i < 9; i++) {
            Map<Character, MundaneBlock> next = new HashMap<>();
            recursiveMaps.keySet().forEach(c -> next.put(c, recurse(c)));
            mundaneMaps = next;
        }
        return mundaneMaps.get('T').lr -1;
    }

    static MundaneBlock recurse(char c) {
        Node<Void> top;
        Node<Void> bottom;
        Node<Void> left = new Node<>();
        Node<Void> right = new Node<>();

        Node<Void>[] previousRow = new Node[width];
        for (int i=0; i<width; i++) {
            previousRow[i] = new Node<>();
        }
        top = previousRow[width/2];

        for (int y=0; y<height; y++) {
            Node<Void> node = new Node<>();
            if (y==height/2) {
                left = node;
            }
            Node<Void>[] nextRow = new Node[width];
            Node<Void> next = null;
            for (int x=0; x<width; x++) {
                next = new Node<>();
                nextRow[x] = new Node<>();
                MundaneBlock m = mundaneMaps.get(recursiveMaps.get(c).get(x,y));
                makeEdge(node,previousRow[x],m.lt);
                makeEdge(node,next,m.lr);
                makeEdge(node,nextRow[x],m.lb);
                makeEdge(previousRow[x],next,m.tr);
                makeEdge(previousRow[x],nextRow[x],m.tb);
                makeEdge(next,nextRow[x],m.rb);
                node = next;
            }
            if (y==height/2) {
                right = next;
            }
            previousRow = nextRow;
        }
        bottom = previousRow[width/2];

        return new MundaneBlock(left,top,right,bottom);
    }

    private static void makeEdge(Node<Void> n1, Node<Void> n2, Long length) {
        if (length != null) {
            new Edge<>(n1,n2,length);
            new Edge<>(n2,n1,length);
        }
    }

    static Map<Character, MundaneBlock> mundaneMaps = new HashMap<>();
    static Map<Character, Grid<Character>> recursiveMaps = new HashMap<>();

    static void readInput(AocInput<String> input) {
        while (input.hasNextPart()) {
            char room = input.iterator().next().charAt(6);
            recursiveMaps.put(room, GrowingGrid.readGrid(input.iterator()));
            mundaneMaps.put(room, new MundaneBlock(GrowingGrid.readGrid(input.iterator(), c -> c == '#', false)));
            //already stripped the empty lines because AocInput can't handle it..
        }
    }




}
