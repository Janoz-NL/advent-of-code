package com.janoz.aoc.y2026.day5;

import com.janoz.aoc.input.AocInput;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Day5 {

    public static void main(String[] args) {
        solve(AocInput.of(2026, 5));
    }

    static void solve(AocInput<String> input) {
        Set<Function<Integer,Integer>> buttons = parseButtons(input.iterator().next());
        Set<Integer> states = new HashSet<>();
        states.add(0);
        int amount;
        int step = 0;
        do {
            step++;
            amount = states.size();
            states.addAll(states.stream()
                    .flatMap(m->getNext(m, buttons).stream().filter(n -> n < 10000))
                    .collect(Collectors.toSet())
            );
            if (step == 3) {
                System.out.println("Part 1: " + states.stream().mapToInt(Integer::intValue).sum());
            }
        } while (states.size() > amount);
        System.out.println("Part 2: " +states.stream().mapToInt(Integer::intValue).sum());
    }

    static Set<Function<Integer, Integer>> parseButtons(String input) {
        String[] opStrs =  input.split(" ");
        Set<Function<Integer, Integer>> buttons = new HashSet<>();
        Arrays.stream(opStrs).forEach(op -> {
            if ("[bksp]".equals(op)) {
                buttons.add(Day5::bksp);
            } else if ("[oct]".equals(op)) {
                buttons.add(Day5::oct);
            } else if (op.length() == 3) {
                int num =op.charAt(1) - '0';
                buttons.add(m -> press(m,num));
            } else if (op.startsWith("[*")) {
                int num =op.charAt(2) - '0';
                buttons.add(m -> mul(m,num));
            } else if (op.startsWith("[/")) {
                int num =op.charAt(2) - '0';
                buttons.add(m -> div(m,num));
            } else if (op.length() == 6) {
                int num1 =op.charAt(1) - '0';
                int num2 =op.charAt(4) - '0';
                buttons.add(m -> replace(m,num1,num2));
            }
        });
        return buttons;
    }

    static Set<Integer> getNext(int m, Set<Function<Integer, Integer>> buttons) {
        return buttons.stream().map(button -> button.apply(m)).collect(Collectors.toSet());
    }

    static int press(int microwave, int nr) {
        return (microwave * 10) + nr;
    }

    static int mul(int microwave, int nr) {
        return microwave * nr;
    }

    static int div(int microwave, int nr) {
        return microwave / nr;
    }

    static int replace(int microwave, int src, int dest) {
        String microwaveStr = Integer.toString(microwave);
        return Integer.parseInt(microwaveStr.replace((char)('0'+src), (char)('0'+dest)));
    }

    static int oct(int microwave) {
        String microwaveStr = Integer.toString(microwave,8);
        return Integer.parseInt(microwaveStr);
    }

    static int bksp(int microwave) {
        return microwave / 10;
    }
}
