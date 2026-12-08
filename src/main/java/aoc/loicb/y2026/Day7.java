package aoc.loicb.y2026;

import aoc.loicb.Day;
import aoc.loicb.DayExecutor;
import aoc.loicb.InputToObjectList;
import aoc.loicb.tools.map.Coordinate;

import java.util.*;

public class Day7 implements Day<List<String>, Coordinate> {
    public static void main(String[] args) {
        DayExecutor<List<String>> de = new DayExecutor<>(new InputToObjectList<>() {
            @Override
            public String transformObject(String string) {
                return string;
            }
        });
        de.execute(new Day7());
    }

    @Override
    public Coordinate partOne(List<String> input) {
        return findLocations(input).get("SHOVEL");
    }

    Map<String, Coordinate> findLocations(List<String> input) {
        return findLocations(input, new HashMap<>());
    }

    Map<String, Coordinate> findLocations(List<String> input, Map<String, Coordinate> knownLocations) {
        boolean keepGoing = true;
        while (keepGoing) {
            var size = knownLocations.size();
            for (String line : input) {
                var location = line.split(" ")[0];
                if (!knownLocations.containsKey(location)) {
                    var coordinate = extractCoordinate(line, knownLocations);
                    coordinate.ifPresent(value -> knownLocations.put(line.split(" ")[0], value));
                } else {
                    var coordinate = extractCoordinateBackward(line, knownLocations);
                    coordinate.ifPresent(value -> knownLocations.put(line.split(" ")[0], value));
                }
            }
            keepGoing = size != knownLocations.size();
        }
        return knownLocations;
    }

    Optional<Coordinate> extractCoordinate(String line, Map<String, Coordinate> knownLocations) {
        if (isAbsoluteCoordinate(line)) return Optional.of(getAbsoluteCoordinate(line));
        if (isRelativeCoordinate(line)) return getRelativeCoordinate(line, knownLocations);
        if (isInBetween(line)) return getInBetweenCoordinate(line, knownLocations);
        return Optional.empty();
    }

    Optional<Coordinate> extractCoordinateBackward(String line, Map<String, Coordinate> knownLocations) {
        if (isRelativeCoordinate(line)) return getRelativeCoordinateBackward(line, knownLocations);
        if (isInBetween(line)) return getInBetweenCoordinateBackward(line, knownLocations);
        return Optional.empty();
    }

    boolean isAbsoluteCoordinate(String line) {
        return line.split(" ")[2].equals("at");
    }

    Coordinate getAbsoluteCoordinate(String line) {
        var coordinateStr = line.split(" ")[3];
        var split = coordinateStr.split(",");
        return new Coordinate(Integer.parseInt(split[0]), Integer.parseInt(split[1]));
    }

    boolean isRelativeCoordinate(String line) {
        return line.split(" ")[3].equals("from");
    }

    Optional<Coordinate> getRelativeCoordinate(String line, Map<String, Coordinate> knownLocations) {
        var split = line.split(" ");
        var coordinateStr = split[2];
        if (!knownLocations.containsKey(split[4])) return Optional.empty();
        var instructions = coordinateStr.split(",");
        var otherCoordinates = knownLocations.get(split[4]);
        var x = otherCoordinates.x() + Integer.parseInt(instructions[0].substring(1)) * (instructions[0].charAt(0) == '-' ? -1 : 1);
        var y = otherCoordinates.y() + Integer.parseInt(instructions[1].substring(1)) * (instructions[1].charAt(0) == '-' ? -1 : 1);
        return Optional.of(new Coordinate(x, y));
    }

    Optional<Coordinate> getRelativeCoordinateBackward(String line, Map<String, Coordinate> knownLocations) {
        var split = line.split(" ");
        var coordinateStr = split[4];
        if (!knownLocations.containsKey(split[2])) return Optional.empty();
        var instructions = coordinateStr.split(",");
        var otherCoordinates = knownLocations.get(split[2]);
        var x = otherCoordinates.x() + Integer.parseInt(instructions[0].substring(1)) * (instructions[0].charAt(0) == '-' ? -1 : 1);
        var y = otherCoordinates.y() + Integer.parseInt(instructions[1].substring(1)) * (instructions[1].charAt(0) == '-' ? -1 : 1);
        return Optional.of(new Coordinate(x, y));
    }


    boolean isInBetween(String line) {
        return line.split(" ")[2].equals("between");
    }


    Optional<Coordinate> getInBetweenCoordinate(String line, Map<String, Coordinate> knownLocations) {
        var split = line.split(" ");
        if (!knownLocations.containsKey(split[3])
                || !knownLocations.containsKey(split[5])) return Optional.empty();
        var coordinate1 = knownLocations.get(split[3]);
        var coordinate2 = knownLocations.get(split[5]);
        var x = Math.abs(coordinate1.x() - coordinate2.x()) / 2 + Math.min(coordinate1.x(), coordinate2.x());
        var y = Math.abs(coordinate1.y() - coordinate2.y()) / 2 + Math.min(coordinate1.y(), coordinate2.y());
        return Optional.of(new Coordinate(x, y));
    }

    Optional<Coordinate> getInBetweenCoordinateBackward(String line, Map<String, Coordinate> knownLocations) {
        var split = line.split(" ");
        if (!knownLocations.containsKey(split[3])
                || !knownLocations.containsKey(split[5])) return Optional.empty();
        var coordinate1 = knownLocations.get(split[3]);
        var coordinate2 = knownLocations.get(split[5]);
        var x = Math.abs(coordinate1.x() - coordinate2.x()) / 2 + Math.min(coordinate1.x(), coordinate2.x());
        var y = Math.abs(coordinate1.y() - coordinate2.y()) / 2 + Math.min(coordinate1.y(), coordinate2.y());
        return Optional.of(new Coordinate(x, y));
    }

    @Override
    public Coordinate partTwo(List<String> input) {
        Map<String, Coordinate> knownLocations = findLocations(input);
        System.out.println(knownLocations.size());
        boolean keepGoing = true;
        while (!knownLocations.containsKey("X") && keepGoing) {
            keepGoing = false;
            int size = knownLocations.size();
            List<String> know = input.stream().filter(s -> knownLocations.containsKey(getLineLocation(s))).toList();
            List<String> unknow = input.stream().filter(s -> !knownLocations.containsKey(getLineLocation(s))).toList();
            for (String line : unknow) {
                var instruction = line.substring(line.indexOf(' '));
//                if (!knownLocations.containsKey(instruction)) {
                var similar = know.stream().filter(s -> s.endsWith(instruction)).toList();
                for (String otherLine : similar) {
                    keepGoing = true;
                    var otherInstruction = otherLine.substring(otherLine.indexOf(' '));
                    var otherLocation = getLineLocation(otherLine);
                    System.out.println(otherLocation + " ? " + knownLocations.get(otherLocation));
                    if (knownLocations.containsKey(otherLocation))
                        knownLocations.put(getLineLocation(line), knownLocations.get(otherLocation));
                }
            }
            knownLocations.putAll(findLocations(unknow, knownLocations));
            keepGoing = size != knownLocations.size();
        }
//        deepSearch("X", input, knownLocations);
        List<String> unknow = input.stream().filter(s -> !knownLocations.containsKey(getLineLocation(s))).toList();
        System.out.println(unknow);
        System.out.println(knownLocations.get("QP"));
        System.out.println(knownLocations.get("JVCWK"));
        System.out.println(knownLocations.get("NVFK"));
        System.out.println(knownLocations.get("RD"));
        System.out.println(knownLocations.size());
        deepSearch("X", input, knownLocations);
        return knownLocations.get("X");
    }

    private Coordinate deepSearch(String location, List<String> input, Map<String, Coordinate> knownLocations) {
        Deque<String> queue = new ArrayDeque<>();
        queue.add(location);
        Set<String> visited = new HashSet<>();
        int cpt = 0;
        while (!queue.isEmpty() && !knownLocations.containsKey(location)) {
            var current = queue.poll();
            System.out.println("CURRENT " + current);
            if (cpt++ == 2) System.exit(0);
            var lines = input.stream().filter(s -> s.contains(current)).filter(s -> visited.add(s)).toList();
//            var lines = input.stream().filter(s -> getLineLocation(s).equals(current)).toList();
            for (String line : lines) {
                System.out.println(line);
                var coordinate = extractCoordinate(line, knownLocations);
                if (coordinate.isPresent()) {
                    knownLocations.put(line.split(" ")[0], coordinate.get());
                } else {
                    if (isRelativeCoordinate(line)) {
                        queue.addFirst(line.split(" ")[4]);
                    } else if (isInBetween(line)) {
                        queue.addFirst(line.split(" ")[3]);
                        queue.addFirst(line.split(" ")[5]);
                    }
                    queue.addLast(current);
                }
            }
            System.out.println(queue);
//            if (!knownLocations.containsKey(current)) queue.add(current);
        }
        return knownLocations.get(location);
    }

    private String getLineLocation(String line) {
        return line.split(" ")[0];
    }

}
