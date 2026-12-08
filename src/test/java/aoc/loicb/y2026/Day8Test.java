package aoc.loicb.y2026;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day8Test {

    private static Stream<Arguments> extendSeedCaseProvider() {
        return Stream.of(
                Arguments.of("abcde", 1, "abcdea"),
                Arguments.of("abcdea", 2, "abcdeacb"),
                Arguments.of("abcdeacb", 3, "abcdeacbedc"),
                Arguments.of("abcdeacbedc", 4, "abcdeacbedccaed")
        );
    }

    @Test
    void partOne() {
        var input = """
                Seed: abcde
                Password start: 60
                Password length: 8
                """;
        var day = new Day8();
        var password = day.partOne(input);
        assertEquals("dceacbed", password);
    }

    @ParameterizedTest
    @MethodSource("extendSeedCaseProvider")
    void extendSeed(String seed, int stepNumber, String expectedNewSeed) {
        var day = new Day8();
        var newSeed = day.extendSeed(seed, stepNumber);
        assertEquals(expectedNewSeed, newSeed);
    }

    @Test
    void partTwo() {
        var input = """
                Seed: abcde
                Password start: 60
                Password length: 8
                """;
        var day = new Day8();
        var password = day.partTwo(input);
        assertEquals("edebcaac", password);
    }
}