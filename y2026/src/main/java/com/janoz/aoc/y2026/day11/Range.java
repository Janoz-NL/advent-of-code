package com.janoz.aoc.y2026.day11;

import java.math.BigInteger;
import java.util.Objects;
import java.util.function.BiFunction;
import java.util.function.UnaryOperator;

public class Range {

    private final BigInteger min;
    private final BigInteger max;

    static final Range NOTHING = new Range(BigInteger.ZERO, BigInteger.ZERO);
    static final Range ALL = new Range(null,null);

    public Range(BigInteger min, BigInteger max) {
        if (min != null && max != null && min.compareTo(max) >= 0) {
            //empty
            this.min = BigInteger.ZERO;
            this.max = BigInteger.ZERO;
        } else {
            this.min = min;
            this.max = max;
        }
    }

    boolean contains(BigInteger val) {
        return (min == null || val.compareTo(min) >= 0) &&
                (max == null || val.compareTo(max) < 0);
    }

    boolean isAfter(BigInteger val) {
        return !isEmpty() && min != null && val.compareTo(min) < 0;
    }

    boolean isBefore(BigInteger val) {
        return !isEmpty() && max != null && val.compareTo(max) >= 0;
    }

    boolean overlaps(Range other) {
        return
                !isEmpty() &&
                !other.isEmpty() &&
                (max==null || other.min==null || max.compareTo(other.min) > 0) &&
                (min == null || other.max==null || min.compareTo(other.max) < 0);
    }

    boolean isEmpty() {
        return min != null && min.equals(max);
    }

    boolean isAll() {
        return min == null && max == null;
    }

    Range merge(Range other) {
        if (canMerge(other)) {
            return new Range(
                    nullSafeOppToNull(min, other.min, BigInteger::min),
                    nullSafeOppToNull(max, other.max, BigInteger::max));
        } else {
            throw new IllegalStateException();
        }
    }

    Range intersect(Range other) {
        return new Range(
                nullSafeOppToOther(min,other.min, BigInteger::max),
                nullSafeOppToOther(max,other.max, BigInteger::min));
    }

    BigInteger size() {
        return max.subtract(min);
    }

    Range negate() {
        if (isEmpty()) return ALL;
        if (isAll()) return NOTHING;
        return new Range(
                nullSafeOppToNull(max, bi -> bi.subtract(BigInteger.ONE).negate()),
                nullSafeOppToNull(min, bi -> bi.subtract(BigInteger.ONE).negate()));
    }

    Range move(BigInteger delta) {
        return new Range(
                nullSafeOppToNull(min, bi -> bi.add(delta)),
                nullSafeOppToNull(max, bi -> bi.add(delta)));

    }

    /**
     * @param b1 input
     * @param b2 input
     * @param opp operation
     * @return null if any is null, otherwise return b1.opp(b2)
     */
    private BigInteger nullSafeOppToNull(BigInteger b1, BigInteger b2, BiFunction<BigInteger, BigInteger, BigInteger> opp) {
        if (b1 == null || b2 == null) return null;
        return opp. apply(b1,b2);
    }

    /**
     * @param b1 input
     * @param b2 input
     * @param opp operation
     * @return other if any is null, otherwise return b1.opp(b2)
     */
    private BigInteger nullSafeOppToOther(BigInteger b1, BigInteger b2, BiFunction<BigInteger, BigInteger, BigInteger> opp) {
        if (b1 == null) return b2;
        if (b2 == null) return b1;
        return opp. apply(b1,b2);
    }

    private BigInteger nullSafeOppToNull(BigInteger b, UnaryOperator<BigInteger> opp) {
        if (b == null) return null;
        return opp.apply(b);
    }

    public boolean touches(Range other) {
        return (min != null && min.equals(other.max)) ||
                (max != null && max.equals(other.min));
    }

    public boolean canMerge(Range other) {
        return touches(other) || overlaps(other);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        if (min == null) {
            sb.append("-INF");
        } else {
            sb.append(min);
        }
        sb.append(", ");
        if (max == null) {
            sb.append("INF");
        } else  {
            sb.append(max);
        }
        sb.append(">");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return Objects.equals(min, ((Range) o).min) && Objects.equals(max, ((Range) o).max);
    }
}
