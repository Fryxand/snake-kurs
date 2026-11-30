package snake;

import org.junit.jupiter.api.Test;

import java.util.HashSet;
import java.util.Random;
import java.util.Set;
import java.util.stream.IntStream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GameModelTest {

    @Test
    void rejectsTooSmallField() {
        assertThrows(IllegalArgumentException.class, () -> new GameModel(10, 10));
    }

    @Test
    void tickMovesHeadAlongDirection() {
        GameModel model = new GameModel(40, 30, new Random(1));
        Cell before = model.getSnake().getHead();
        Direction direction = model.getSnake().getDirection();

        model.tick();

        assertEquals(before.moved(direction, 1), model.getSnake().getHead());
    }

    @Test
    void snakeNeverLeavesFieldForAnyStart() {
        boolean allInside = IntStream.range(0, 20).allMatch(seed -> staysInsideField(seed, 3000));

        assertTrue(allInside);
    }

    @Test
    void directionChangesAfterHittingWalls() {
        GameModel model = new GameModel(20, 20, new Random(3));
        Set<Direction> seen = new HashSet<>();

        for (int i = 0; i < 100; i++) {
            model.tick();
            seen.add(model.getSnake().getDirection());
        }

        assertTrue(seen.size() > 1);
    }

    @Test
    void resizeKeepsSnakeWhenItFits() {
        GameModel model = new GameModel(40, 30, new Random(1));
        Snake before = model.getSnake();

        model.resize(50, 40);

        assertSame(before, model.getSnake());
        assertEquals(50, model.getField().getCols());
    }

    @Test
    void resizeRecreatesSnakeWhenItDoesNotFit() {
        GameModel model = new GameModel(40, 30, new Random(1));
        Snake before = model.getSnake();

        model.resize(16, 16);

        assertNotSame(before, model.getSnake());
        assertTrue(model.getField().containsAll(model.getSnake().getSegments()));
    }

    @Test
    void resizeIgnoresTooSmallSize() {
        GameModel model = new GameModel(40, 30, new Random(1));

        model.resize(5, 5);

        assertEquals(40, model.getField().getCols());
        assertEquals(30, model.getField().getRows());
    }

    private boolean staysInsideField(int seed, int ticks) {
        GameModel model = new GameModel(20, 20, new Random(seed));
        return IntStream.range(0, ticks).allMatch(i -> {
            model.tick();
            return model.getField().containsAll(model.getSnake().getSegments());
        });
    }
}
