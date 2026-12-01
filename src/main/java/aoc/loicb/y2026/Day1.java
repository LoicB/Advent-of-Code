package aoc.loicb.y2026;

import aoc.loicb.Day;
import aoc.loicb.DayExecutor;
import aoc.loicb.InputToObjectList;

import java.util.*;

public class Day1 implements Day<List<Integer>, Integer> {

    public static void main(String[] args) {
        DayExecutor<List<Integer>> de = new DayExecutor<>(new InputToObjectList<>() {
            @Override
            public Integer transformObject(String string) {
                return Integer.parseInt(string);
            }
        });
        de.execute(new Day1());
    }

    @Override
    public Integer partOne(List<Integer> input) {
        return productOfIds(input, (o1, o2) -> o2 - o1);
    }


    @Override
    public Integer partTwo(List<Integer> input) {
        return productOfIds(input, Comparator.comparingInt(o -> o));
    }

    private Integer productOfIds(List<Integer> input, Comparator<Integer> comparator) {
        var count = countIds(input);
        var reversed = reverseMap(count);
        var occ = reversed.keySet().stream().sorted(comparator).toList();
        var numberOfIds = 0;
        var index = 0;
        var product = 1;
        while (numberOfIds < 3) {
            for (int i : reversed.get(occ.get(index))) {
                product *= i;
                numberOfIds += 1;
            }
            index++;
        }
        return product;
    }


    Map<Integer, Integer> countIds(List<Integer> ids) {
        Map<Integer, Integer> counts = new HashMap<>();
        ids.forEach(id -> {
            var currentCount = counts.getOrDefault(id, 0);
            counts.put(id, currentCount + 1);
        });
        return counts;
    }

    Map<Integer, List<Integer>> reverseMap(Map<Integer, Integer> counts) {
        Map<Integer, List<Integer>> reversedMap = new HashMap<>();
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            var current = reversedMap.getOrDefault(entry.getValue(), new ArrayList<>());
            current.add(entry.getKey());
            reversedMap.put(entry.getValue(), current);
        }
        return reversedMap;
    }
}

