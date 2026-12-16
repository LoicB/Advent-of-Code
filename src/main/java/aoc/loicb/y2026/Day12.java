package aoc.loicb.y2026;

import aoc.loicb.Day;
import aoc.loicb.DayExecutor;
import aoc.loicb.tools.map.Coordinate;

import java.util.*;
import java.util.stream.Stream;

public class Day12 implements Day<String, Long> {
    public static void main(String[] args) {
        DayExecutor<String> de = new DayExecutor<>(rawInput -> rawInput);
        de.execute(new Day12());
    }

    @Override
    public Long partOne(String input) {
        var workshops = parseInput(input);
        return calculateExpandedDistance(workshops, 8);
    }

    Long calculateExpandedDistance(List<Workshop> workshops, int totalExpansions) {
        var distances = calculateMundaneDistances(workshops);
        var expandedRoom = expandRoom(workshops, distances);
        for (int i = 0; i < totalExpansions; i++) {
            expandedRoom = expandRoom(workshops, expandedRoom);
        }
        return expandedRoom.get('T').getDistance(Side.Left, Side.Right).orElse(0L);
    }

    List<Workshop> parseInput(String input) {
        List<Workshop> workshops = new ArrayList<>();
        var lines = input.split("\\r?\\n");
        int cpt = 0;
        while (cpt < lines.length) {
            char room = lines[cpt].charAt(6);
            cpt += 2;
            List<String> recursive = new ArrayList<>();
            while (!lines[cpt].isEmpty()) {
                recursive.add(lines[cpt++]);
            }
            cpt++;
            List<String> mundane = new ArrayList<>();
            while (cpt < lines.length && !lines[cpt].isEmpty()) {
                mundane.add(lines[cpt++]);
            }
            workshops.add(new Workshop(room, recursive, mundane));
            cpt += 2;
        }
        return workshops;
    }


    Map<Character, WorkshopDistances> calculateMundaneDistances(List<Workshop> workshops) {
        Map<Character, WorkshopDistances> distances = new HashMap<>();
        for (Workshop workshop : workshops) {
            Map<Side, Map<Side, Long>> workshopDistance = new EnumMap<>(Side.class);
            for (Side entrance : Side.values()) {
                workshopDistance.put(entrance, getMundaneDistancesFrom(entrance, workshop.mundane()));
            }
            distances.put(workshop.room(), new WorkshopDistances(workshopDistance));
        }
        return distances;
    }

    Map<Character, WorkshopDistances> expandRoom(List<Workshop> workshops,
                                                 Map<Character, WorkshopDistances> currentDistances) {
        Map<Character, WorkshopDistances> distances = new HashMap<>();
        for (Workshop workshop : workshops) {
            Map<Side, Map<Side, Long>> workshopDistance = new EnumMap<>(Side.class);
            for (Side startSide : Side.values()) {
                Map<Side, Long> dijkstra = dijkstra(workshop.recursive(), currentDistances, startSide);
                workshopDistance.put(startSide, dijkstra);
            }
            distances.put(workshop.room(), new WorkshopDistances(workshopDistance));
        }
        return distances;
    }

    Map<Side, Long> dijkstra(List<String> recursive,
                             Map<Character, WorkshopDistances> mundaneDistances,
                             Side startSide) {
        Map<Side, Long> exitDistances = new EnumMap<>(Side.class);
        long[][][] distances = initRecursiveDistances(recursive);
        PriorityQueue<DijkstraStatus> queue = new PriorityQueue<>(Comparator.comparingLong(DijkstraStatus::distance));
        var origin = getSideCoordinate(startSide, recursive);
        queue.add(new DijkstraStatus(origin, startSide, 0));

        while (!queue.isEmpty()) {
            var current = queue.poll();
            int y = current.coordinate().y();
            int x = current.coordinate().x();
            var currentRoom = recursive.get(current.coordinate().y()).charAt(current.coordinate().x());
            var currentSide = current.entrance();
            var mundaneDistance = mundaneDistances.get(currentRoom);
            long currentDistance = current.distance();
            if (currentDistance > distances[y][x][currentSide.ordinal()]) {
                continue;
            }
            for (Side exit : Side.values()) {
                var distance = mundaneDistance.getDistance(currentSide, exit);
                if (distance.isEmpty()) continue;
                var newCoordinates = moveCoordinate(exit, current.coordinate());
                Side nextEntrance = getOppositeSide(exit);
                var newDistance = currentDistance + distance.getAsLong() + 1;
                if (!isInside(newCoordinates, recursive)) {
                    if (getSideCoordinate(exit, recursive).equals(current.coordinate())) {
                        exitDistances.merge(exit, currentDistance + distance.getAsLong(), Math::min);
                    }
                } else if (newDistance < distances[newCoordinates.y()][newCoordinates.x()][nextEntrance.ordinal()]) {
                    distances[newCoordinates.y()][newCoordinates.x()][nextEntrance.ordinal()] = newDistance;
                    queue.add(new DijkstraStatus(newCoordinates, nextEntrance, newDistance));
                }
            }
        }
        return exitDistances;
    }

    long calculateRecursiveDistances(List<String> recursive,
                                     Map<Character, WorkshopDistances> mundaneDistances) {
        return dijkstra(recursive, mundaneDistances, Side.Left).get(Side.Right);
    }

    private boolean isInside(Coordinate coordinate, List<String> grid) {
        return coordinate.y() >= 0
                && coordinate.y() < grid.size()
                && coordinate.x() >= 0
                && coordinate.x() < grid.getFirst().length();
    }

    private int[][] initMundaneDistances(List<String> mundane) {
        int[][] distances = new int[mundane.size()][];
        for (int y = 0; y < distances.length; y++) {
            distances[y] = new int[mundane.get(y).length()];
            for (int x = 0; x < distances[y].length; x++) {
                if (mundane.get(y).charAt(x) == '#') {
                    distances[y][x] = -1;
                } else {
                    distances[y][x] = Integer.MAX_VALUE;
                }
            }
        }
        return distances;
    }

    private long[][][] initRecursiveDistances(List<String> recursive) {
        long[][][] distances = new long[recursive.size()][recursive.getFirst().length()][Side.values().length];
        for (long[][] grid : distances) {
            for (long[] row : grid) {
                Arrays.fill(row, Long.MAX_VALUE);
            }
        }
        return distances;
    }

    Map<Side, Long> getMundaneDistancesFrom(Side entrance, List<String> mundane) {
        Map<Side, Long> distancesFrom = new EnumMap<>(Side.class);
        var distances = initMundaneDistances(mundane);
        Deque<Coordinate> queue = new ArrayDeque<>();
        var origin = getSideCoordinate(entrance, mundane);
        queue.add(origin);
        distances[origin.y()][origin.x()] = 0;
        while (!queue.isEmpty()) {
            var current = queue.poll();
            int currentDistance = distances[current.y()][current.x()];
            var next = Stream.of(
                    new Coordinate(current.x(), current.y() - 1),
                    new Coordinate(current.x() - 1, current.y()),
                    new Coordinate(current.x() + 1, current.y()),
                    new Coordinate(current.x(), current.y() + 1)
            ).filter(coordinate -> isInside(coordinate, mundane)).toList();
            for (Coordinate coordinate : next) {
                if (currentDistance + 1 < distances[coordinate.y()][coordinate.x()]) {
                    distances[coordinate.y()][coordinate.x()] = currentDistance + 1;
                    queue.add(coordinate);
                }
            }
        }
        getDistancesTo(Side.Up, distances).ifPresent(distance -> distancesFrom.put(Side.Up, distance));
        getDistancesTo(Side.Down, distances).ifPresent(distance -> distancesFrom.put(Side.Down, distance));
        getDistancesTo(Side.Left, distances).ifPresent(distance -> distancesFrom.put(Side.Left, distance));
        getDistancesTo(Side.Right, distances).ifPresent(distance -> distancesFrom.put(Side.Right, distance));
        return distancesFrom;
    }

    private OptionalLong getDistancesTo(Side exit, int[][] distances) {
        var coordinate = getSideCoordinate(exit, distances.length, distances[0].length);
        if (distances[coordinate.y()][coordinate.x()] == Integer.MAX_VALUE) return OptionalLong.empty();
        return OptionalLong.of(distances[coordinate.y()][coordinate.x()]);
    }

    private Side getOppositeSide(Side side) {
        return switch (side) {
            case Side.Up -> Side.Down;
            case Side.Down -> Side.Up;
            case Side.Left -> Side.Right;
            case Side.Right -> Side.Left;
        };
    }

    private Coordinate getSideCoordinate(Side side, List<String> grid) {
        return getSideCoordinate(side, grid.size(), grid.getFirst().length());
    }

    private Coordinate getSideCoordinate(Side side, int height, int width) {
        int midX = width / 2;
        int midY = height / 2;

        return switch (side) {
            case Up -> new Coordinate(midX, 0);
            case Down -> new Coordinate(midX, height - 1);
            case Left -> new Coordinate(0, midY);
            case Right -> new Coordinate(width - 1, midY);
        };
    }

    private Coordinate moveCoordinate(Side side, Coordinate coordinate) {
        return switch (side) {
            case Side.Up -> new Coordinate(coordinate.x(), coordinate.y() - 1);
            case Side.Down -> new Coordinate(coordinate.x(), coordinate.y() + 1);
            case Side.Left -> new Coordinate(coordinate.x() - 1, coordinate.y());
            case Side.Right -> new Coordinate(coordinate.x() + 1, coordinate.y());
        };
    }

    @Override
    public Long partTwo(String input) {
        return null;
    }


    enum Side {
        Up, Down, Left, Right
    }

    record DijkstraStatus(Coordinate coordinate, Side entrance, long distance) {
    }

    record WorkshopDistances(Map<Side, Map<Side, Long>> distances) {
        public OptionalLong getDistance(Side entrance, Side exit) {
            Map<Side, Long> exits = distances.get(entrance);
            if (exits == null || !exits.containsKey(exit)) {
                return OptionalLong.empty();
            }
            return OptionalLong.of(exits.get(exit));
        }
    }

    record Workshop(char room, List<String> recursive, List<String> mundane) {
    }

}
