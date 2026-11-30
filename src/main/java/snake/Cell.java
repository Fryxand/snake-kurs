package snake;

/**
 * Клетка игрового поля. Позиции хранятся в клетках, а не в пикселях.
 *
 * @param x номер столбца
 * @param y номер строки
 */
public record Cell(int x, int y) {

    /**
     * Возвращает клетку, смещённую в заданном направлении.
     *
     * @param direction направление смещения
     * @param steps     число шагов (может быть отрицательным для смещения назад)
     * @return новая клетка
     */
    public Cell moved(Direction direction, int steps) {
        return new Cell(x + direction.dx() * steps, y + direction.dy() * steps);
    }
}
