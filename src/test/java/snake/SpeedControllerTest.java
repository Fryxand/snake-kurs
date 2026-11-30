package snake;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SpeedControllerTest {

    @Test
    void startsWithDefaultDelay() {
        SpeedController speed = new SpeedController();

        assertEquals(SpeedController.DEFAULT_DELAY_MS, speed.getDelayMs());
        assertEquals(16, speed.level());
        assertEquals(20, speed.maxLevel());
    }

    @Test
    void fasterDecreasesDelayByStep() {
        SpeedController speed = new SpeedController();

        speed.faster();

        assertEquals(SpeedController.DEFAULT_DELAY_MS - SpeedController.STEP_MS, speed.getDelayMs());
    }

    @Test
    void slowerIncreasesDelayByStep() {
        SpeedController speed = new SpeedController();

        speed.slower();

        assertEquals(SpeedController.DEFAULT_DELAY_MS + SpeedController.STEP_MS, speed.getDelayMs());
    }

    @Test
    void fasterStopsAtMinimumDelay() {
        SpeedController speed = new SpeedController();

        for (int i = 0; i < 100; i++) {
            speed.faster();
        }

        assertEquals(SpeedController.MIN_DELAY_MS, speed.getDelayMs());
        assertEquals(speed.maxLevel(), speed.level());
    }

    @Test
    void slowerStopsAtMaximumDelay() {
        SpeedController speed = new SpeedController();

        for (int i = 0; i < 100; i++) {
            speed.slower();
        }

        assertEquals(SpeedController.MAX_DELAY_MS, speed.getDelayMs());
        assertEquals(1, speed.level());
    }

    @Test
    void constructorClampsOutOfRangeDelay() {
        assertEquals(SpeedController.MIN_DELAY_MS, new SpeedController(5).getDelayMs());
        assertEquals(SpeedController.MAX_DELAY_MS, new SpeedController(1000).getDelayMs());
    }
}
