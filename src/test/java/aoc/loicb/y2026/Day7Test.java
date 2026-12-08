package aoc.loicb.y2026;

import aoc.loicb.tools.map.Coordinate;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day7Test {

    private final static List<String> input = List.of(
            "A is at 10606,13707",
            "B is +17,-161 from A",
            "C is -91,+60 from D",
            "E is at 10379,13888",
            "G is +0,-0 from H",
            "SHOVEL is between F and C",
            "F is at 9960,13817",
            "D is between E and B"
    );

    @Test
    void partOne() {
        var day = new Day7();
        var shovel = day.partOne(input);
        assertEquals(new Coordinate(10185, 13797), shovel);
    }

    @Test
    void extractCoordinate_withCoordinates() {
        var day = new Day7();
        var coordinate = day.extractCoordinate("A is at 10606,13707", new HashMap<>());
        assertEquals(Optional.of(new Coordinate(10606, 13707)), coordinate);
    }

    @Test
    void extractCoordinate_withRelativeCoordinatesEmpty() {
        var day = new Day7();
        var coordinate = day.extractCoordinate("B is +17,-161 from A", new HashMap<>());
        assertEquals(Optional.empty(), coordinate);
    }

    @Test
    void extractCoordinate_withRelativeCoordinates() {
        var day = new Day7();
        var coordinate = day.extractCoordinate("B is +17,-161 from A", Map.of("A", new Coordinate(10606, 13707)));
        assertEquals(Optional.of(new Coordinate(10623, 13546)), coordinate);
    }

    @Test
    void extractCoordinate_inBetweenEmpty() {
        var day = new Day7();
        var coordinate = day.extractCoordinate("D is between E and B", new HashMap<>());
        assertEquals(Optional.empty(), coordinate);
    }

    @Test
    void extractCoordinate_inBetween() {
        var day = new Day7();
        var coordinate = day.extractCoordinate("D is between E and B", Map.of("B", new Coordinate(10623, 13546), "E", new Coordinate(10379, 13888)));
        assertEquals(Optional.of(new Coordinate(10501, 13717)), coordinate);
    }

    @Test
    void partTwo() {
    }
}