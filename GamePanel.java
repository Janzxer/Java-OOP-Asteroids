
import java.awt.*;
import javax.swing.*;

public class GamePanel extends JPanel {

    private GameLoop gameLoop;
    private Renderer renderer = new Renderer();

    public GamePanel() {
        setBackground(Color.BLACK);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (gameLoop == null) {
            return;
        }

        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        GameState gameState = gameLoop.getGameState();
        renderer.render(g2d, gameState.getShip(), gameState.getProjectiles(), gameState.getAsteroids(), getWidth(), getHeight(), gameState.getScore(), gameState.isGameOver());
    }

    @Override
    public void addNotify() {
        super.addNotify();

        if (gameLoop == null) {
            gameLoop = new GameLoop(this);
            gameLoop.initGame();
            gameLoop.start();
        }
    }
}
