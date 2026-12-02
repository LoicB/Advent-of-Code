package aoc.loicb.y2026;

import aoc.loicb.Day;
import aoc.loicb.DayExecutor;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Day2 implements Day<String, Integer> {
    public static void main(String[] args) {
        DayExecutor<String> de = new DayExecutor<>(rawInput -> rawInput);
        de.execute(new Day2());
    }

    @Override
    public Integer partOne(String program) {
        int position = 0;
        for (int i = 0; i < program.length(); i++) {
            var travel = travelsDistance(program.charAt(i), position);
            position += travel;
        }
        return position;
    }

    int travelsDistance(char colour, int position) {
        var distance = "roygbv".indexOf(colour);
        if (distance == position % 6) return 6;
        return (((distance - position) % 6) + 6) % 6;
    }

    @Override
    public Integer partTwo(String input) {
        var colourCount = colourCount(input);
        int position = 0;
        while (!colourCount.isEmpty()) {
            char colour = getFurthestMovingColour(colourCount.keySet(), position);
            var travel = travelsDistance(colour, position);
            removeColour(colourCount, colour);
            position += travel;
        }
        return position;
    }

    private Map<Character, Integer> colourCount(String program) {
        Map<Character, Integer> colourCount = new HashMap<>();
        for (int i = 0; i < program.length(); i++) {
            char c = program.charAt(i);
            var count = colourCount.getOrDefault(c, 0);
            colourCount.put(c, count + 1);
        }
        return colourCount;
    }

    private void removeColour(Map<Character, Integer> colourCount, char colour) {
        colourCount.computeIfPresent(colour, (_, n) -> n == 1 ? null : n - 1);
    }

    char getFurthestMovingColour(String program, int position) {
        Set<Character> colours = program.chars()
                .mapToObj(e -> (char) e)
                .collect(Collectors.toCollection(HashSet::new));
        return getFurthestMovingColour(colours, position);
    }

    private char getFurthestMovingColour(Set<Character> colours, int position) {
        int distance = 0;
        char output = 'r';
        for (Character colour : colours) {
            var current = travelsDistance(colour, position);
            if (current > distance) {
                distance = current;
                output = colour;
            }
        }
        return output;
    }
}
