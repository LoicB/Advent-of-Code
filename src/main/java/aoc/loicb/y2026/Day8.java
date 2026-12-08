package aoc.loicb.y2026;

import aoc.loicb.Day;
import aoc.loicb.DayExecutor;

public class Day8 implements Day<String, String> {
    public static void main(String[] args) {
        DayExecutor<String> de = new DayExecutor<>(rawInput -> rawInput);
        de.execute(new Day8());
    }

    @Override
    public String partOne(String input) {
        var config = PasswordConfig.fromString(input);
        var seed = config.seed();
        var step = 1;
        while (seed.length() < config.start() + config.length()) {
            System.out.println(seed);
            seed = extendSeed(seed, step++);
        }
        return seed.substring(config.start() - 1, config.start() + config.length() - 1);
    }

    private String generatePassword(PasswordConfig config) {
        var seed = config.seed();
        var step = 1;
        while (seed.length() < config.start() + config.length()) {
            System.out.println(seed);
            seed = extendSeed(seed, step++);
        }
        return seed.substring(config.start() - 1, config.start() + config.length() - 1);
    }


    String extendSeed(String seed, int stepNumber) {
        String sb = seed + new StringBuilder(seed.substring(stepNumber - 1, 2 * stepNumber - 1)).reverse();
        return sb;
    }

    private void extendSeed(StringBuilder seed, int stepNumber) {
        seed.append(new StringBuilder(seed.substring(stepNumber - 1, 2 * stepNumber - 1)).reverse());
    }

    @Override
    public String partTwo(String input) {
        var config = PasswordConfig.fromString(input);
        var seed = new StringBuilder(config.seed());
        var step = 1;
        long length = seed.length();
        while (length < config.start() + config.length()) {
            length += step;
            extendSeed2(seed, step++);
        }
        System.out.println(length);
        return seed.substring(0, config.length() - 1);
    }

    private void extendSeed2(StringBuilder seed, int stepNumber) {
        System.out.println(seed.substring(0, stepNumber));
        seed.append(new StringBuilder(seed.substring(0, stepNumber)).reverse());
        seed.delete(0, 1);
    }

    record PasswordConfig(String seed, int start, int length) {
        static PasswordConfig fromString(String input) {
            var lines = input.split("\\r?\\n");
            return new PasswordConfig(
                    lines[0].substring(6),
                    Integer.parseInt(lines[1].substring(16)),
                    Integer.parseInt(lines[2].substring(17))
            );
        }

    }
}

