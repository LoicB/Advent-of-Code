package aoc.loicb.y2026;

import aoc.loicb.Day;
import aoc.loicb.DayExecutor;
import aoc.loicb.InputToObjectList;

import java.util.List;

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
        System.out.println(input.stream().filter(s -> s.indexOf('?') == -1).toList());
        return 0;
    }

    int countInstructionsPerBarcode(String barcode) {
        int tortoise = 0;
        int hare = 0;
        boolean hasCycle = true;
        while (hare < barcode.length() && tortoise + 1 < barcode.length()) {
            tortoise++;
            hare += 2;
            if (compareHareAndTortoise(barcode, hare, tortoise)) {
                for (int i = 0; i < barcode.length() - hare && hasCycle; i++) {
                    hasCycle = barcode.charAt(tortoise + i) == barcode.charAt(hare + i);
                }
                if (hasCycle) {
                    int entry = 0;
                    while (barcode.charAt(entry) != barcode.charAt(tortoise)) {
                        entry++;
                        tortoise++;
                    }
                    System.out.println(entry + " " + tortoise);
                    return tortoise - entry;
                }
            }
        }
        return barcode.replaceAll("\\?", "").length();
    }

    boolean compareHareAndTortoise(String barcode, int tortoise, int hare) {
        if (barcode.charAt(tortoise) == '?' || barcode.charAt(hare) == '?') return true;
        return barcode.charAt(tortoise) == barcode.charAt(hare);
    }

    @Override
    public Integer partTwo(List<String> input) {
        return 0;
    }
}
