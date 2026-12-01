package aoc.loicb.y2026;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

class Day1Test {
    private final static List<Integer> ID_LIST = List.of(
            57,
            57,
            55,
            57,
            76,
            78,
            57,
            45,
            43,
            78,
            43,
            76,
            43,
            78,
            57,
            45,
            57,
            76,
            43,
            43,
            76
    );

    @Test
    void partOne() {
        var day = new Day1();
        var product = day.partOne(ID_LIST);
        assertEquals(186276, product);
    }

    @Test
    void countIds() {
        var day = new Day1();
        var count = day.countIds(ID_LIST);
        assertNotNull(count);
        assertEquals(4, count.get(76));
        assertEquals(6, count.get(57));
        assertEquals(5, count.get(43));
    }

    @Test
    void reverseMap() {
        var day = new Day1();
        var count = day.reverseMap(day.countIds(ID_LIST));
        assertNotNull(count);
        assertEquals(76, count.get(4).getFirst());
        assertEquals(57, count.get(6).getFirst());
        assertEquals(43, count.get(5).getFirst());
    }

    @Test
    void partTwo() {
        var day = new Day1();
        var product = day.partTwo(ID_LIST);
        assertEquals(193050, product);
    }
}