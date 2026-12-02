package aoc.loicb.y2026;

import aoc.loicb.Day;
import aoc.loicb.DayExecutor;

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
        System.out.println(colour + " " + position);
        int distance = 1;
        int newPosition = position + 1;
        String colours = "roygbv";
        while (colours.charAt(newPosition % colours.length()) != colour) {
            newPosition++;
        }
        System.out.println((newPosition - position));
        return newPosition - position;
//        var distance = switch (colour) {
//            case 'r' -> 0;
//            case 'o' -> 1;
//            case 'y' -> 2;
//            case 'g' -> 3;
//            case 'b' -> 4;
//            case 'v' -> 5;
//            default -> throw new IllegalStateException("Unexpected value: " + colour);
//        };
////        return position + (distance - position) % 6;
//        return 6 - position + distance;
    }

    @Override
    public Integer partTwo(String input) {
        return 0;
    }

    String removeColour(String program, char colour) {
        return program.substring(0, program.indexOf(colour))
                + program.substring(program.indexOf(colour) + 1);
    }

    char largestDistance(String program, int position) {
        int distance = 0;
        char colour = program.charAt(0);
        for (int i = 1; i < program.length(); i++) {
            var current = travelsDistance(program.charAt(i), position);
            if (current > distance) {
                distance = current;
                colour = program.charAt(i);
            }
//            distance = Math.max(distance, travelsDistance(program.charAt(i), position));
        }
        return colour;
    }
}
