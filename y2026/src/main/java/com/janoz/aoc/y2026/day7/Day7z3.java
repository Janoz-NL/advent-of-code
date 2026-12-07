package com.janoz.aoc.y2026.day7;

import com.janoz.aoc.collections.AlwaysHashMap;
import com.janoz.aoc.geo.Direction;
import com.janoz.aoc.geo.Point;
import com.janoz.aoc.input.AocInput;

import com.microsoft.z3.Context;
import com.microsoft.z3.Model;
import com.microsoft.z3.RealExpr;
import com.microsoft.z3.Solver;


import java.util.List;
import java.util.Map;

public class Day7z3 {

    static Context xContext = new Context();
    static Solver xSolver = xContext.mkSolver();
    static Context yContext = new Context();
    static Solver ySolver = yContext.mkSolver();
    static Map<String, RealExpr> xLocations = new AlwaysHashMap<>(k -> xContext.mkRealConst(k));
    static Map<String, RealExpr> yLocations = new AlwaysHashMap<>(k -> yContext.mkRealConst(k));

    public static void main(String[] args) {
        solve(AocInput.of(2026, 7));
    }

    static void solve(AocInput<String> input) {
        List<String> instructions= input.stream().toList();
        instructions.forEach(Day7z3::parse);

        xSolver.check();
        ySolver.check();
        Model xModel = xSolver.getModel();
        Model yModel = ySolver.getModel();
        System.out.println("Part 1 : " +
                xModel.eval(xLocations.get("SHOVEL"), false) + "," +
                yModel.eval(yLocations.get("SHOVEL"), false)
        );

        System.out.println("Part 2 : " +
                xModel.eval(xLocations.get("X"), false) + "," +
                yModel.eval(yLocations.get("X"), false)
        );
    }



    static void parse (String instruction){
        String[] parts = instruction.split(" is ");
        String location = parts[0];
        if (parts[1].startsWith("at ")) {
            //exact
            Point p = Point.parse(parts[1].split(" ")[1]);
            xSolver.add(xContext.mkEq(xContext.mkReal(p.x), xLocations.get(location)));
            ySolver.add(yContext.mkEq(yContext.mkReal(p.y), yLocations.get(location)));
        } else if (parts[1].startsWith("between ")) {
            //delta
            String[] parts2 = parts[1].split(" ");
            String left = parts2[1];
            String right = parts2[3];
            //location = left + (right - left) / 2 -> 2 Location = left + right
            xSolver.add(xContext.mkEq(
                xContext.mkAdd(xLocations.get(left), xLocations.get(right)),
                xContext.mkMul(xLocations.get(location), xContext.mkInt(2))));
            ySolver.add(yContext.mkEq(
                    yContext.mkAdd(yLocations.get(left), yLocations.get(right)),
                    yContext.mkMul(yLocations.get(location), yContext.mkInt(2))));
        } else {
            //translation
            String[] parts2 = parts[1].split(" ");
            String target = parts2[2];
            Point translation = Direction.parse(parts2[0]);
            //location = target + translation
            xSolver.add(xContext.mkEq(
                    xLocations.get(location),
                    xContext.mkAdd(xLocations.get(target), xContext.mkInt(translation.x))));
            ySolver.add(yContext.mkEq(
                    yLocations.get(location),
                    yContext.mkAdd(yLocations.get(target), yContext.mkInt(translation.y))));
        }
    }
}
