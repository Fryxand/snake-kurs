package snake;

/**
 * Управление скоростью движения. Скорость задаётся задержкой между шагами:
 * чем меньше задержка, тем быстрее движется змейка.
 */
public class SpeedController {
    /**
     * Минимальная задержка между шагами, мс (максимальная скорость).
     */
    public static final int MIN_DELAY_MS = 20;
    /**
     * Максимальная задержка между шагами, мс (минимальная скорость).
     */
    public static final int MAX_DELAY_MS = 400;
    /**
     * Шаг изменения задержки, мс.
     */
    public static final int STEP_MS = 20;
    /**
     * Задержка по умолчанию, мс.
     */
    public static final int DEFAULT_DELAY_MS = 100;

    private int delayMs;

    /**
     * Создаёт контроллер с задержкой по умолчанию.
     */
    public SpeedController() {
        this(DEFAULT_DELAY_MS);
    }

    /**
     * Создаёт контроллер с заданной задержкой. Значение приводится к допустимому диапазону.
     *
     * @param delayMs начальная задержка, мс
     */
    public SpeedController(int delayMs) {
        this.delayMs = clamp(delayMs);
    }

    /**
     * Увеличивает скорость (уменьшает задержку), не выходя за допустимый диапазон.
     */
    public void faster() {
        delayMs = clamp(delayMs - STEP_MS);
    }

    /**
     * Уменьшает скорость (увеличивает задержку), не выходя за допустимый диапазон.
     */
    public void slower() {
        delayMs = clamp(delayMs + STEP_MS);
    }

    /**
     * Возвращает текущую задержку между шагами.
     *
     * @return задержка, мс
     */
    public int getDelayMs() {
        return delayMs;
    }

    /**
     * Возвращает номер текущего уровня скорости (чем больше, тем быстрее).
     *
     * @return уровень от 1 до {@link #maxLevel()}
     */
    public int level() {
        return (MAX_DELAY_MS - delayMs) / STEP_MS + 1;
    }

    /**
     * Возвращает число уровней скорости.
     *
     * @return максимальный уровень
     */
    public int maxLevel() {
        return (MAX_DELAY_MS - MIN_DELAY_MS) / STEP_MS + 1;
    }

    /** Не даёт задержке выйти за минимум и максимум. */
    private static int clamp(int value) {
        return Math.max(MIN_DELAY_MS, Math.min(MAX_DELAY_MS, value));
    }
}