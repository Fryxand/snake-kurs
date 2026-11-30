package snake;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Objects;
import java.util.stream.IntStream;

/**
 * Модель змейки: список сегментов и направление движения.
 * Не зависит от графической библиотеки.
 */
public class Snake {
    private final Deque<Cell> segments = new ArrayDeque<>();
    private Direction direction;

    /**
     * Создаёт змейку, тело которой тянется позади головы против направления движения.
     *
     * @param head      клетка головы
     * @param length    длина змейки в сегментах (не меньше 1)
     * @param direction начальное направление
     * @throws IllegalArgumentException если длина меньше 1
     * @throws NullPointerException     если голова или направление равны null
     */
    public Snake(Cell head, int length, Direction direction) {
        Objects.requireNonNull(head, "Голова не задана");
        this.direction = Objects.requireNonNull(direction, "Направление не задано");
        if (length < 1) {
            throw new IllegalArgumentException("Длина змейки должна быть не меньше 1: " + length);
        }
        IntStream.range(0, length)
                .mapToObj(i -> head.moved(direction, -i))
                .forEach(segments::addLast);
    }

    /**
     * Возвращает копию списка сегментов.
     *
     * @return сегменты от головы к хвосту
     */
    public List<Cell> getSegments() {
        return List.copyOf(segments);
    }

    /**
     * Возвращает клетку головы.
     *
     * @return голова змейки
     */
    public Cell getHead() {
        return segments.peekFirst();
    }

    /**
     * Возвращает текущее направление движения.
     *
     * @return направление
     */
    public Direction getDirection() {
        return direction;
    }

    /**
     * Меняет направление движения.
     *
     * @param direction новое направление
     * @throws NullPointerException если направление равно null
     */
    public void setDirection(Direction direction) {
        this.direction = Objects.requireNonNull(direction, "Направление не задано");
    }

    /**
     * Делает один шаг: добавляет новую голову впереди и убирает хвост.
     */
    public void move() {
        segments.addFirst(getHead().moved(direction, 1));
        segments.removeLast();
    }
}
