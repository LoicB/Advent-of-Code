package aoc.loicb.y2026;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Day4Test {
    private final static List<String> BARCODES =
            List.of("rgbrgbrgbr",
                    "?rv",
                    "o??v???y",
                    "??bg?v??",
                    "??b?????",
                    "???");

    private static Stream<Arguments> countInstructionsPerBarcodeCaseProvider() {
        return Stream.of(
                Arguments.of(0, 3),
                Arguments.of(1, 2),
                Arguments.of(2, 5),
                Arguments.of(3, 4),
                Arguments.of(4, 1),
                Arguments.of(5, 1)
        );
    }

    @Test
    void partOne() {
        var day = new Day4();
        var instructions = day.partOne(BARCODES);
        assertEquals(16, instructions);
    }

    @ParameterizedTest
    @MethodSource("countInstructionsPerBarcodeCaseProvider")
    void countInstructionsPerBarcode(int barcodeIndex, int expectedInstructions) {
        var day = new Day4();
        var instructions = day.countInstructionsPerBarcode(BARCODES.get(barcodeIndex));
        assertEquals(expectedInstructions, instructions);
    }

    @Test
    void partTwo() {
    }
}