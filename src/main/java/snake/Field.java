package snake;

import java.util.Collection;

/**
 * Игровое поле, заданное в клетках. Знает свои границы и умеет отражать направление.
 */
public class Field {
    private final int cols;
    private final int rows;

    /**
     * Создаёт поле.
     *
     * @param cols число столбцов (не меньше 1)
     * @param rows число строк (не меньше 1)
     * @throws IllegalArgumentException если размер меньше 1
     */
    public Field(int cols, int rows) {
        if (cols < 1 || rows < 1) {
            throw new IllegalArgumentException("Размер поля должен быть положительным: " + cols + "x" + rows);
        }
        this.cols = cols;
        this.rows = rows;
    }

    /**
     * Возвращает число столбцов.
     *
     * @return ширина поля в клетках
     */
    public int getCols() {
        return cols;
    }

    /**
     * Возвращает число строк.
     *
     * @return высота поля в клетках
     */
    public int getRows() {
        return rows;
    }

    /**
     * Возвращает центральную клетку поля.
     *
     * @return центр поля
     */
    public Cell center() {
        return new Cell(cols / 2, rows / 2);
    }

    /**
     * Проверяет, что клетка лежит внутри поля.
     *
     * @param cell проверяемая клетка
     * @return true, если клетка внутри границ
     */
    public boolean contains(Cell cell) {
        return cell.x() >= 0 && cell.x() < cols && cell.y() >= 0 && cell.y() < rows;
    }

    /**
     * Проверяет, что все клетки лежат внутри поля.
     *
     * @param cells проверяемые клетки
     * @return true, если внутри границ находятся все клетки
     */
    public boolean containsAll(Collection<Cell> cells) {
        return cells.stream().allMatch(this::contains);
    }

    /**
     * Применяет закон отражения: если следующий шаг выходит за границу,
     * компонента направления, перпендикулярная стене, меняет знак.
     * При ударе в угол меняются обе компоненты.
     *
     * @param head      текущая клетка головы
     * @param direction текущее направление
     * @return направление, с которым голова безопасно сделает следующий шаг
     */
    public Direction reflect(Cell head, Direction direction) {
        Cell next = head.moved(direction, 1);
        Direction result = direction;
        if (next.x() < 0 || next.x() >= cols) {
            result = result.reflectX();
        }
        if (next.y() < 0 || next.y() >= rows) {
            result = result.reflectY();
        }
        return result;
    }
}
