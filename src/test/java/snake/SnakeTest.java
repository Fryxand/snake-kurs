package snake;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class SnakeTest {

    @Test
    void bodyIsBuiltBehindHead() {
        Snake snake = new Snake(new Cell(10, 10), 3, new Direction(1, 1));

        assertEquals(List.of(new Cell(10, 10), new Cell(9, 9), new Cell(8, 8)), snake.getSegments());
    }

    @Test
    void moveShiftsHeadAndKeepsLength() {
        Snake snake = new Snake(new Cell(10, 10), 3, new Direction(1, 1));

        snake.move();

        assertEquals(new Cell(11, 11), snake.getHead());
        assertEquals(3, snake.getSegments().size());
        assertEquals(new Cell(9, 9), snake.getSegments().get(2));
    }

    @Test
    void moveFollowsChangedDirection() {
        Snake snake = new Snake(new Cell(10, 10), 3, new Direction(1, 1));

        snake.setDirection(snake.getDirection().reflectX());
        snake.move();

        assertEquals(new Cell(9, 11), snake.getHead());
    }

    @Test
    void rejectsNonPositiveLength() {
        assertThrows(IllegalArgumentException.class,
                () -> new Snake(new Cell(1, 1), 0, new Direction(1, 1)));
    }

    @Test
    void rejectsMissingDirection() {
        assertThrows(NullPointerException.class,
                () -> new Snake(new Cell(1, 1), 3, null));
    }
}
