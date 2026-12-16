package aoc.loicb.y2026;

import aoc.loicb.y2026.Day12.Side;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class Day12Test {
    private final static List<String> MUNDANE_1 = List.of(
            "##.##",
            "##..#",
            "..#..",
            "#...#",
            "##.##"
    );
    private final static List<String> MUNDANE_2 = List.of(
            "##.##",
            "##..#",
            "..#..",
            "#..##",
            "##.##"
    );
    private final static List<String> MUNDANE_3 = List.of(
            "##.##",
            "###.#",
            "..#..",
            "#.###",
            "##.##"
    );
    private final static List<String> MUNDANE_4 = List.of(
            "##.##",
            "#..##",
            "..#..",
            "##..#",
            "##.##"
    );

    private static Stream<Arguments> getDistancesFromCaseProvider() {
        return Stream.of(
                Arguments.of(MUNDANE_1, Side.Up, 0L, 6L, 8L, 4L),
                Arguments.of(MUNDANE_1, Side.Down, 6L, 0L, 4L, 4L),
                Arguments.of(MUNDANE_1, Side.Left, 8L, 4L, 0L, 6L),
                Arguments.of(MUNDANE_1, Side.Right, 4L, 4L, 6L, 0L),

                Arguments.of(MUNDANE_2, Side.Up, 0L, null, null, 4L),
                Arguments.of(MUNDANE_2, Side.Down, null, 0L, 4L, null),
                Arguments.of(MUNDANE_2, Side.Left, null, 4L, 0L, null),
                Arguments.of(MUNDANE_2, Side.Right, 4L, null, null, 0L),

                Arguments.of(MUNDANE_3, Side.Up, 0L, null, null, null),
                Arguments.of(MUNDANE_3, Side.Down, null, 0L, null, null),
                Arguments.of(MUNDANE_3, Side.Left, null, null, 0L, null),
                Arguments.of(MUNDANE_3, Side.Right, null, null, null, 0L),

                Arguments.of(MUNDANE_4, Side.Up, 0L, null, 4L, null),
                Arguments.of(MUNDANE_4, Side.Down, null, 0L, null, 4L),
                Arguments.of(MUNDANE_4, Side.Left, 4L, null, 0L, null),
                Arguments.of(MUNDANE_4, Side.Right, null, 4L, null, 0L)
        );
    }

    @Test
    void partOne() throws IOException {
        var input = Files.readString(Path.of("./src/test/resources/aoc.loicb.y2026/Day12.txt"));
        var day = new Day12();
        var steps = day.partOne(input);
        assertEquals(19472200, steps);
    }

    @Test
    void parseInput() throws IOException {
        var input = Files.readString(Path.of("./src/test/resources/aoc.loicb.y2026/Day12.txt"));
        var day = new Day12();
        var workshops = day.parseInput(input);
        assertNotNull(workshops);
        assertEquals(4, workshops.size());
        assertEquals(List.of(
                "t9tt9",
                "9t2tt",
                "t9t9t",
                "tt22t",
                "9tt29"
        ), workshops.get(1).recursive());
        assertEquals(List.of(
                "##.##",
                "###.#",
                "..#..",
                "#.###",
                "##.##"
        ), workshops.get(2).mundane());

    }

    @Test
    void calculateExpandedDistance() throws IOException {
        var input = Files.readString(Path.of("./src/test/resources/aoc.loicb.y2026/Day12.txt"));
        var day = new Day12();
        var workshops = day.parseInput(input);
        var steps = day.calculateExpandedDistance(workshops, 0);
        assertEquals(40, steps);
    }

    @ParameterizedTest
    @MethodSource("getDistancesFromCaseProvider")
    void getMundaneDistancesFrom(List<String> mundane, Day12.Side entrance, Object expectedToUp, Object expectedToDown, Object expectedToLeft, Object expectedToRight) {
        var day = new Day12();
        var distances = day.getMundaneDistancesFrom(entrance, mundane);

        assertEquals(expectedToUp, distances.get(Side.Up));
        assertEquals(expectedToDown, distances.get(Side.Down));
        assertEquals(expectedToLeft, distances.get(Side.Left));
        assertEquals(expectedToRight, distances.get(Side.Right));
    }

    @Test
    void partTwo() {
    }
}