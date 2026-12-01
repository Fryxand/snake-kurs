package snake;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Random;

/**
 * Модель игры: поле, змейка и скорость. Не зависит от графической библиотеки.
 */
public class GameModel {
    /**
     * Минимальное число клеток по каждой стороне поля.
     */
    public static final int MIN_CELLS = 16;

    private static final Logger LOG = LogManager.getLogger(GameModel.class);
    private static final int SNAKE_LENGTH = 8;

    private final Random random;
    private final SpeedController speed = new SpeedController();
    private Field field;
    private Snake snake;

    /**
     * Создаёт модель со стандартным источником случайных чисел.
     *
     * @param cols число столбцов поля
     * @param rows число строк поля
     * @throws IllegalArgumentException если поле меньше {@link #MIN_CELLS}
     */
    public GameModel(int cols, int rows) {
        this(cols, rows, new Random());
    }

    /**
     * Создаёт модель с заданным источником случайных чисел (удобно для тестов).
     *
     * @param cols   число столбцов поля
     * @param rows   число строк поля
     * @param random источник случайных чисел
     * @throws IllegalArgumentException если поле меньше {@link #MIN_CELLS}
     */
    public GameModel(int cols, int rows, Random random) {
        if (cols < MIN_CELLS || rows < MIN_CELLS) {
            throw new IllegalArgumentException("Поле слишком мало: " + cols + "x" + rows);
        }
        this.random = random;
        this.field = new Field(cols, rows);
        this.snake = createSnake();
        LOG.info("Модель создана: поле {}x{}, направление {}", cols, rows, snake.getDirection());
    }

    /**
     * Один шаг игры: отражение от границы при необходимости и перемещение змейки.
     */
    public void tick() {
        Direction before = snake.getDirection();
        Direction after = field.reflect(snake.getHead(), before);
        if (!after.equals(before)) {
            LOG.debug("Отражение у границы: {} -> {}", before, after);
        }
        snake.setDirection(after);
        snake.move();
    }

    /**
     * Подстраивает поле под новый размер окна. Слишком маленький размер игнорируется.
     * Если змейка перестала помещаться, она создаётся заново в центре.
     *
     * @param cols новое число столбцов
     * @param rows новое число строк
     */
    public void resize(int cols, int rows) {
        if (cols < MIN_CELLS || rows < MIN_CELLS) {
            LOG.warn("Размер поля {}x{} слишком мал, изменение пропущено", cols, rows);
            return;
        }
        field = new Field(cols, rows);
        if (!field.containsAll(snake.getSegments())) {
            snake = createSnake();
            LOG.info("Змейка не помещалась в поле {}x{} и создана заново", cols, rows);
        }
    }

    /**
     * Возвращает змейку.
     *
     * @return текущая змейка
     */
    public Snake getSnake() {
        return snake;
    }

    /**
     * Возвращает поле.
     *
     * @return текущее поле
     */
    public Field getField() {
        return field;
    }

    /**
     * Возвращает контроллер скорости.
     *
     * @return контроллер скорости
     */
    public SpeedController getSpeed() {
        return speed;
    }

    /** Ставит змейку в центр поля, направление выбирается случайно по диагонали. */
    private Snake createSnake() {
        return new Snake(field.center(), SNAKE_LENGTH, Direction.randomDiagonal(random));
    }
}