package aoc.loicb.y2026;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day2Test {
    private static Stream<Arguments> partOneCaseProvider() {
        return Stream.of(
                Arguments.of("obbvb", 16),
                Arguments.of("roygbv", 11),
                Arguments.of("vbgyor", 30),
                Arguments.of("vvvvvv", 35)
        );
    }

    private static Stream<Arguments> travelsDistanceCaseProvider() {
        return Stream.of(
                Arguments.of('o', 0, 1),
                Arguments.of('b', 1, 3),
                Arguments.of('b', 4, 6),
                Arguments.of('v', 10, 1),
                Arguments.of('b', 11, 5)
        );
    }

    private static Stream<Arguments> partTwoCaseProvider() {
        return Stream.of(
                Arguments.of("rybryb", 32),
                Arguments.of("vrvbvg", 33),
                Arguments.of("groovyyoyo", 55),
                Arguments.of("roygbvroygbvroygbv", 103)
        );
    }

    private static Stream<Arguments> getFurthestMovingColourCaseProvider() {
        return Stream.of(
                Arguments.of("rybryb", 0, 'r'),
                Arguments.of("ybryb", 0, 'r'),
                Arguments.of("ybyb", 0, 'b'),
                Arguments.of("yyb", 4, 'b'),
                Arguments.of("yy", 10, 'y'),
                Arguments.of("y", 14, 'y')
        );
    }

    @ParameterizedTest
    @MethodSource("partOneCaseProvider")
    void partOne(String program, int expectedDistance) {
        var day = new Day2();
        var distance = day.partOne(program);
        assertEquals(expectedDistance, distance);
    }

    @ParameterizedTest
    @MethodSource("travelsDistanceCaseProvider")
    void travelsDistance(char colour, int position, int expectedDistance) {
        var day = new Day2();
        var distance = day.travelsDistance(colour, position);
        assertEquals(expectedDistance, distance);
    }

    @ParameterizedTest
    @MethodSource("partTwoCaseProvider")
    void partTwo(String program, int expectedDistance) {
        var day = new Day2();
        var distance = day.partTwo(program);
        assertEquals(expectedDistance, distance);
    }

    @ParameterizedTest
    @MethodSource("getFurthestMovingColourCaseProvider")
    void getFurthestMovingColour(String program, int position, char expectedColour) {
        var day = new Day2();
        var colour = day.getFurthestMovingColour(program, position);
        assertEquals(expectedColour, colour);
    }
}