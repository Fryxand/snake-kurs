package snake;

import javafx.application.Application;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Точка входа. Отдельный от {@link App} класс нужен, чтобы приложение
 * запускалось из jar-файла без ошибки «JavaFX runtime components are missing».
 */
public final class Launcher {
    private static final Logger LOG = LogManager.getLogger(Launcher.class);

    /** Объект создавать не нужно, здесь только main. */
    private Launcher() {
    }

    /**
     * Запускает приложение. Любая ошибка запуска записывается в лог.
     *
     * @param args аргументы командной строки (не используются)
     */
    public static void main(String[] args) {
        try {
            Application.launch(App.class, args);
        } catch (RuntimeException e) {
            LOG.fatal("Не удалось запустить приложение", e);
            System.exit(1);
        }
    }
}