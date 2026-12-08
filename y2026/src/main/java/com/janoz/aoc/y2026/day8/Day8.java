package com.janoz.aoc.y2026.day8;

import com.janoz.aoc.input.AocInput;

import java.util.Iterator;

public class Day8 {

    static String seed;

    public static void main(String[] args) {
        solve(AocInput.of(2026,8));
    }

    static long offset = 100_000_000_000_000L;

    static void solve(AocInput<String> input) {
        Iterator<String> iterator = input.iterator();
        seed = iterator.next().split(":")[1].trim();
        int start = Integer.parseInt(iterator.next().split(":")[1].trim()) - 1;
        int length = Integer.parseInt(iterator.next().split(":")[1].trim());

        System.out.println("Part 1 : " + getPassword(start, length));
        System.out.println("Part 2 : " + getPassword(start + offset, length));
    }

    static String getPassword(long start, int length) {
        StringBuilder sb = new StringBuilder();
        for (int i=0; i<length; i++) {
            sb.append(seed.charAt((int)mapToSeed(start + i)));
        }
        return sb.toString();
    }

    /**
     * sum(1..n) = n(n+1)/2
     * @return Total added chars after step n
     */
    static long totalAddedInStep(long n) {
        return (n * (n + 1))/2;
    }

    /**
     * pos = n(n+1)/2
     * 2pos = n^2 + n
     * 0 = n^2 + n - 2pos
     * abc-formule
     * n = (-1 +- sqrt(1^2 - 4 x 1 x -2pos )) / 2
     * n = (-1 + sqrt(1 + 8pos)) / 2
     *
     *
     * @param pos position in password _after_ seed
     * @return the amount of additions n so l(n-1) <= pos < l(n)
     */
    static long wasAdddedInStep(long pos) {
        pos++; // dunno, needed it based on the test...
        return (long)Math.ceil(  0.5 * (-1 + Math.sqrt(1 + (8 * pos))) );
    }

    /**
     *
     * @param pos position of the requested character
     * @return position of the src character in the seed
     */
    // 01234567890          pos=10 n=1 total=11 res=0 endOffset=1 addedLength=1
    // 012345678902         pos=11 n=2 total=13 res=2 endOffset=3 addedLength=2
    // 0123456789021        pos=12 n=2 total=13 res=1 endOffset=3 addedLength=2
    // 01234567890214       pos=13 n=3 total=16 res=4 endOffset=5 addedLength=3
    // 012345678902143      pos=14 n=3 total=16 res=3 endOffset=5 addedLength=3
    // 0123456789021432     pos=15 n=3 total=16 res=2 endOffset=5 addedLength=3
    // 01234567890214327    pos=16 n=4 total=20 res=7 endOffset=7 addedLength=4
    // 012345678902143276   pos=17 n=4 total=20 res=6 endOffset=7 addedLength=4
    // 0123456789021432765  pos=18 n=4 total=20 res=5 endOffset=7 addedLength=4
    // 01234567890214327654 pos=19 n=4 total=20 res=4 endOffset=7 addedLength=4
    static long mapToSeed(long pos) {
        //Determine if we are in the seed
        if (pos < seed.length()) return pos;
        //Determine steps needed to get to this position
        long n = wasAdddedInStep(pos - seed.length());
        //Total length of password when everything is added in step n
        long total = seed.length() + totalAddedInStep(n);
        //End of the last added reversed list
        long endOffset = 2 * (n -1);
        //Position in added list
        long offset = pos - (total-n);
        //Recursive to lesser step
        return mapToSeed(endOffset - offset);
    }
}
