package snake;

import org.junit.jupiter.api.Test;

import java.util.Random;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DirectionTest {

    @Test
    void reflectXChangesOnlyDx() {
        assertEquals(new Direction(-1, -1), new Direction(1, -1).reflectX());
    }

    @Test
    void reflectYChangesOnlyDy() {
        assertEquals(new Direction(1, 1), new Direction(1, -1).reflectY());
    }

    @Test
    void doubleReflectionRestoresDirection() {
        Direction direction = new Direction(-1, 1);

        assertEquals(direction, direction.reflectX().reflectX());
        assertEquals(direction, direction.reflectY().reflectY());
    }

    @Test
    void reflectionInCornerChangesBothComponents() {
        assertEquals(new Direction(-1, 1), new Direction(1, -1).reflectX().reflectY());
    }

    @Test
    void randomDiagonalAlwaysReturnsDiagonal() {
        Random random = new Random(7);

        boolean allDiagonal = IntStream.range(0, 200)
                .mapToObj(i -> Direction.randomDiagonal(random))
                .allMatch(d -> Math.abs(d.dx()) == 1 && Math.abs(d.dy()) == 1);

        assertTrue(allDiagonal);
    }
}
