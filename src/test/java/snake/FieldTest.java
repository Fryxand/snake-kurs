package snake;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FieldTest {
    private final Field field = new Field(10, 10);

    @Test
    void centerIsInTheMiddle() {
        assertEquals(new Cell(20, 15), new Field(40, 30).center());
    }

    @Test
    void containsDetectsBorders() {
        assertTrue(field.contains(new Cell(0, 0)));
        assertTrue(field.contains(new Cell(9, 9)));
        assertFalse(field.contains(new Cell(-1, 5)));
        assertFalse(field.contains(new Cell(10, 5)));
        assertFalse(field.contains(new Cell(5, -1)));
        assertFalse(field.contains(new Cell(5, 10)));
    }

    @Test
    void containsAllRequiresEveryCellInside() {
        assertTrue(field.containsAll(List.of(new Cell(1, 1), new Cell(2, 2))));
        assertFalse(field.containsAll(List.of(new Cell(1, 1), new Cell(10, 2))));
    }

    @Test
    void reflectsFromLeftWall() {
        assertEquals(new Direction(1, 1), field.reflect(new Cell(0, 5), new Direction(-1, 1)));
    }

    @Test
    void reflectsFromRightWall() {
        assertEquals(new Direction(-1, -1), field.reflect(new Cell(9, 5), new Direction(1, -1)));
    }

    @Test
    void reflectsFromTopWall() {
        assertEquals(new Direction(1, 1), field.reflect(new Cell(5, 0), new Direction(1, -1)));
    }

    @Test
    void reflectsFromBottomWall() {
        assertEquals(new Direction(1, -1), field.reflect(new Cell(5, 9), new Direction(1, 1)));
    }

    @Test
    void reflectsFromCornerInBothAxes() {
        assertEquals(new Direction(1, 1), field.reflect(new Cell(0, 0), new Direction(-1, -1)));
    }

    @Test
    void keepsDirectionInsideField() {
        Direction direction = new Direction(1, 1);

        assertEquals(direction, field.reflect(new Cell(5, 5), direction));
    }

    @Test
    void rejectsNonPositiveSize() {
        assertThrows(IllegalArgumentException.class, () -> new Field(0, 10));
        assertThrows(IllegalArgumentException.class, () -> new Field(10, -1));
    }
}
