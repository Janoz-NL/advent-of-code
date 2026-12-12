package com.janoz.aoc.y2026.day12;

import com.janoz.aoc.algorithms.PFABuilder;
import com.janoz.aoc.algorithms.PathFindingAlgorithm;
import com.janoz.aoc.geo.Grid;
import com.janoz.aoc.geo.Point;
import com.janoz.aoc.graphs.Node;

class MundaneBlock {

    Long lt, lr, lb, tr, tb, rb;

    MundaneBlock(Node<Void> left, Node<Void> top, Node<Void> right, Node<Void> bottom) {
        PathFindingAlgorithm<Node<Void>> pfa = PFABuilder.forNodes(Void.class).asDijkstra();
        initialize(pfa, left, top, right, bottom);
    }

    private <T> void initialize(PathFindingAlgorithm<T> pfa, T left, T top, T right, T bottom) {
        pfa.calculate(left);
        lt = (pfa.getDistance(top));
        lr = (pfa.getDistance(right));
        lb = (pfa.getDistance(bottom));

        pfa.reset();
        pfa.calculate(top);
        tr = (pfa.getDistance(right));
        tb = (pfa.getDistance(bottom));

        pfa.reset();
        pfa.calculate(right);
        rb = (pfa.getDistance(bottom));

    }


    MundaneBlock(Grid<Boolean> block) {
        PathFindingAlgorithm<Point> pfa = PFABuilder.forPoints(block.getWidth(), block.getHeight())
                .addValidToPredicate(block::isEmpty)
                .asDijkstra();
        Point l = new Point(0, block.getHeight() / 2);
        Point t = new Point(block.getWidth() / 2, 0);
        Point r = new Point(block.getWidth() - 1, block.getHeight() / 2);
        Point b = new Point(block.getWidth() / 2, block.getHeight() - 1);

        initialize(pfa, l, t, r, b);
        //gridbased need an extra step tp leave the grid
        lt = nullSaveInc(lt);
        lr = nullSaveInc(lr);
        lb = nullSaveInc(lb);
        tr = nullSaveInc(tr);
        tb = nullSaveInc(tb);
        rb = nullSaveInc(rb);
    }

    private Long nullSaveInc(Long l) {
        if (l == null) return l;
        return l + 1 ;
    }
}
