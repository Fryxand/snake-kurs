package snake;

public class SpeedController {
    public static final int MIN_DELAY_MS = 20;
    public static final int MAX_DELAY_MS = 400;
    public static final int STEP_MS = 20;
    public static final int DEFAULT_DELAY_MS = 100;

    private int delayMs;

    public SpeedController() {
        this(DEFAULT_DELAY_MS);
    }

    public SpeedController(int delayMs) {
        this.delayMs = clamp(delayMs);
    }

    public void faster() {
        delayMs = clamp(delayMs - STEP_MS);
    }

    public void slower() {
        delayMs = clamp(delayMs + STEP_MS);
    }

    public int getDelayMs() {
        return delayMs;
    }

    public int level() {
        return (MAX_DELAY_MS - delayMs) / STEP_MS + 1;
    }

    public int maxLevel() {
        return (MAX_DELAY_MS - MIN_DELAY_MS) / STEP_MS + 1;
    }

    private static int clamp(int value) {
        return Math.max(MIN_DELAY_MS, Math.min(MAX_DELAY_MS, value));
    }
}