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

    @Test
    void partOne() {
        var day = new Day4();
        var instructions = day.partOne(BARCODES);
        assertEquals(16, instructions);
    }

    private static Stream<Arguments> countInstructionsPerBarcodeCaseProvider() {
        return Stream.of(
                Arguments.of("rgbrgbrgbr", 3),
                Arguments.of("?rv", 2),
                Arguments.of("o??v???y", 5),
                Arguments.of("ovyvoovy", 5),
                Arguments.of("??bg?v??", 4),
                Arguments.of("??b?????", 1),
                Arguments.of("???", 1),
                Arguments.of("bo", 2),
                Arguments.of("???v?br?", 4)
        );
    }

    @ParameterizedTest
    @MethodSource("countInstructionsPerBarcodeCaseProvider")
    void countInstructionsPerBarcode(String barcode, int expectedInstructions) {
        var day = new Day4();
        day.countInstructionsPerBarcode(barcode);
        var instructions = day.countInstructionsPerBarcode(barcode);
        assertEquals(expectedInstructions, instructions);
    }

    @Test
    void partTwo() {
        var barcodes = List.of("rro??",
                "?g",
                "?g???",
                "??r?????",
                "??g?",
                "??",
                "yy?v?o",
                "???v",
                "b?g??",
                "?y??v?or",
                "????r?o",
                "??",
                "?????",
                "?r??v?r");
        var day = new Day4();
        var instructions = day.partTwo(barcodes);
        assertEquals(16, instructions);

    }
}