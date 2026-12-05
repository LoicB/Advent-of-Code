package aoc.loicb.y2026;

import aoc.loicb.Day;
import aoc.loicb.DayExecutor;
import aoc.loicb.InputToObjectList;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Day4 implements Day<List<String>, Integer> {
    public static void main(String[] args) {
        DayExecutor<List<String>> de = new DayExecutor<>(new InputToObjectList<>() {
            @Override
            public String transformObject(String string) {
                return string;
            }
        });
        de.execute(new Day4());
    }

    @Override
    public Integer partOne(List<String> input) {
        return input.stream().mapToInt(this::countInstructionsPerBarcode).sum();
    }

    int countInstructionsPerBarcode(String barcode) {
        for (int period = 1; period < barcode.length(); period++) {
            if (hasCycleOfPeriod(barcode, period)) return period;
        }
        return barcode.length();
    }

    private boolean hasCycleOfPeriod(String barcode, int period) {
        for (int i = 0; i < period; i++) {
            Set<Character> colours = new HashSet<>();
            for (int j = i; j < barcode.length(); j += period) {
                if (barcode.charAt(j) != '?') colours.add(barcode.charAt(j));
            }
            if (colours.size() > 1) return false;
        }
        return true;
    }

    @Override
    public Integer partTwo(List<String> input) {
        var barcode = String.join("", input);
        return countInstructionsPerBarcode(barcode);
    }
}
