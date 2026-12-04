package com.janoz.aoc.y2026.day4;

import com.janoz.aoc.input.AocInput;

import java.util.List;

public class Day4 {
    public static void main(String[] args) {
        solve(AocInput.of(2026,4));
    }

    static void solve(AocInput<String> input) {
        List<String> barcodes = input.asList();
        System.out.println("Part 1 : " + barcodes.stream().mapToInt(Day4::minInstructions).sum());
        String bigBarCode = String.join("", barcodes);
        System.out.println("Part 2 : " + minInstructions(bigBarCode));
    }

    static int minInstructions(String barcode) {
        for (int i=1; i<barcode.length(); i++) {
            if (canWithInstructions(barcode, i)) return i;
        }
        return barcode.length();
    }

    static boolean canWithInstructions(String barcode, int instructions) {
        char[] candidate = barcode.substring(0, instructions).toCharArray();
        int pos = instructions;
        while (true) {
            for (int i=0; i<candidate.length; i++) {
                if (pos+i >= barcode.length()) return true;
                char barcodeChar = barcode.charAt(pos+i);
                if (candidate[i] == '?') candidate[i] = barcodeChar;
                else if (barcodeChar != '?' && (candidate[i] != barcodeChar)) return false;
            }
            pos+=instructions;
        }
    }
}
