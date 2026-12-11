package com.janoz.aoc.y2026.day11;

import java.math.BigInteger;
import java.util.Collection;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Stream;

class RangeSet {
    final private Set<Range> ranges = new HashSet<>();

    void add(Range range) {
        if (range.isEmpty()) return; //empty range
        Optional<Range> collision = ranges.stream().filter(r -> r.canMerge(range)).findAny();
        if (collision.isPresent()) {
            ranges.remove(collision.get());
            add(collision.get().merge(range));
        } else {
            ranges.add(range);
        }
    }

    void addAll(Collection<Range> ranges) {
        ranges.forEach(this::add);
    }

    void addAll(RangeSet other) {
        other.stream().forEach(this::add);
    }

    Stream<Range> stream() {
        return ranges.stream();
    }

    public BigInteger count() {
        return stream().map(Range::size).reduce(BigInteger.ZERO, BigInteger::add);
    }
}
