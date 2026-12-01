package snake;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Графический интерфейс на JavaFX: поле со змейкой и панель управления скоростью.
 */
public class App extends Application {
    private static final Logger LOG = LogManager.getLogger(App.class);
    private static final String TITLE = "Змейка: отражение от границ";
    private static final int INITIAL_COLS = 40;
    private static final int INITIAL_ROWS = 28;
    private static final double SCENE_WIDTH = 800;
    private static final double SCENE_HEIGHT = 640;
    private static final double MIN_WINDOW_WIDTH = 400;
    private static final double MIN_WINDOW_HEIGHT = 440;
    private static final long NANOS_PER_MS = 1_000_000L;

    private final GameModel model = new GameModel(INITIAL_COLS, INITIAL_ROWS);
    private final GameView view = new GameView();
    private final Label speedLabel = new Label();
    private AnimationTimer timer;

    /**
     * Строит окно и запускает игровой цикл.
     *
     * @param stage главное окно приложения
     */
    @Override
    public void start(Stage stage) {
        BorderPane root = new BorderPane();
        root.setTop(createToolbar());
        root.setCenter(createCanvasPane());
        Scene scene = new Scene(root, SCENE_WIDTH, SCENE_HEIGHT);
        scene.addEventFilter(KeyEvent.KEY_PRESSED, this::onKeyPressed);
        stage.setTitle(TITLE);
        stage.setMinWidth(MIN_WINDOW_WIDTH);
        stage.setMinHeight(MIN_WINDOW_HEIGHT);
        stage.setScene(scene);
        stage.show();
        startLoop();
        LOG.info("Окно открыто");
    }

    /** Верхняя панель: кнопки скорости и надпись с уровнем. */
    private HBox createToolbar() {
        Button slower = createSpeedButton("Медленнее", () -> model.getSpeed().slower());
        Button faster = createSpeedButton("Быстрее", () -> model.getSpeed().faster());
        Label hint = new Label("(клавиши ↑ и ↓)");
        HBox bar = new HBox(10, slower, speedLabel, faster, hint);
        bar.setAlignment(Pos.CENTER);
        bar.setPadding(new Insets(8));
        updateSpeedLabel();
        return bar;
    }

    /** Делает кнопку: нажали, выполнилось действие, надпись обновилась. */
    private Button createSpeedButton(String text, Runnable action) {
        Button button = new Button(text);
        button.setFocusTraversable(false);
        button.setOnAction(event -> {
            action.run();
            updateSpeedLabel();
        });
        return button;
    }

    /** Панель с полотном, оно растягивается вместе с окном. */
    private Pane createCanvasPane() {
        Canvas canvas = view.getCanvas();
        Pane pane = new Pane(canvas);
        pane.setMinSize(0, 0);
        canvas.widthProperty().bind(pane.widthProperty());
        canvas.heightProperty().bind(pane.heightProperty());
        canvas.widthProperty().addListener((obs, oldValue, newValue) -> onCanvasResized());
        canvas.heightProperty().addListener((obs, oldValue, newValue) -> onCanvasResized());
        return pane;
    }

    /** Окно поменяло размер: говорим модели новый размер в клетках и рисуем заново. */
    private void onCanvasResized() {
        Canvas canvas = view.getCanvas();
        model.resize((int) (canvas.getWidth() / GameView.CELL), (int) (canvas.getHeight() / GameView.CELL));
        view.draw(model.getSnake());
    }

    /** Стрелка вверх ускоряет змейку, стрелка вниз замедляет. */
    private void onKeyPressed(KeyEvent event) {
        if (event.getCode() == KeyCode.UP) {
            model.getSpeed().faster();
        } else if (event.getCode() == KeyCode.DOWN) {
            model.getSpeed().slower();
        } else {
            return;
        }
        event.consume();
        updateSpeedLabel();
    }

    /** Меняет надпись со скоростью и пишет в лог. */
    private void updateSpeedLabel() {
        SpeedController speed = model.getSpeed();
        speedLabel.setText("Скорость: " + speed.level() + " из " + speed.maxLevel());
        LOG.debug("Скорость: уровень {}, задержка {} мс", speed.level(), speed.getDelayMs());
    }

    /** Запускает таймер, по нему змейка делает шаги с нужной задержкой. */
    private void startLoop() {
        timer = new AnimationTimer() {
            private long lastStep;

            @Override
            public void handle(long now) {
                if (now - lastStep >= model.getSpeed().getDelayMs() * NANOS_PER_MS) {
                    lastStep = now;
                    step();
                }
            }
        };
        timer.start();
    }

    /** Один шаг змейки и перерисовка. Если ошибка, пишем в лог и стопаем таймер. */
    private void step() {
        try {
            model.tick();
            view.draw(model.getSnake());
        } catch (RuntimeException e) {
            LOG.error("Ошибка шага игры, анимация остановлена", e);
            timer.stop();
        }
    }
}