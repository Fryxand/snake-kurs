package snake;

import java.util.List;
import java.util.Random;

/**
 * Направление движения: смещение по осям за один шаг.
 *
 * @param dx смещение по горизонтали (-1, 0 или 1)
 * @param dy смещение по вертикали (-1, 0 или 1)
 */
public record Direction(int dx, int dy) {

    private static final List<Direction> DIAGONALS = List.of(
            new Direction(1, 1),
            new Direction(1, -1),
            new Direction(-1, 1),
            new Direction(-1, -1));

    /**
     * Отражение от вертикальной стены (левой или правой границы).
     *
     * @return направление с изменённым знаком dx
     */
    public Direction reflectX() {
        return new Direction(-dx, dy);
    }

    /**
     * Отражение от горизонтальной стены (верхней или нижней границы).
     *
     * @return направление с изменённым знаком dy
     */
    public Direction reflectY() {
        return new Direction(dx, -dy);
    }

    /**
     * Выбирает случайное диагональное направление.
     *
     * @param random источник случайных чисел
     * @return одно из четырёх диагональных направлений
     */
    public static Direction randomDiagonal(Random random) {
        return DIAGONALS.get(random.nextInt(DIAGONALS.size()));
    }
}
