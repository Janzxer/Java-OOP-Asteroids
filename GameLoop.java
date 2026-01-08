
import javax.swing.Timer;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class GameLoop {

    private final GamePanel panel;
    private final GameState gameState;
    private final Timer timer;

    public GameLoop(GamePanel panel) {
        this.panel = panel;
        this.gameState = new GameState();

        timer = new Timer(16, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                gameState.update(panel.getWidth(), panel.getHeight());
                panel.repaint();
            }
        }
        );
    }

    public void initGame() {
        gameState.getShip().setPosition(990, 510);
        int width = panel.getWidth();
        int height = panel.getHeight();

        if (width <= 0 || height <= 0) {
            width = 1900;
            height = 1000;
        }
        gameState.generateAsteroids(5, width, height);

        new InputHandler(panel, gameState);
    }

    public void start() {
        timer.start();
    }

    public GameState getGameState() {
        return gameState;
    }
}
