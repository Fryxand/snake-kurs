package snake;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CellTest {

    @Test
    void movedForwardShiftsByDirection() {
        Cell result = new Cell(3, 4).moved(new Direction(1, -1), 2);

        assertEquals(new Cell(5, 2), result);
    }

    @Test
    void movedBackwardShiftsAgainstDirection() {
        Cell result = new Cell(3, 4).moved(new Direction(1, -1), -1);

        assertEquals(new Cell(2, 5), result);
    }
}
