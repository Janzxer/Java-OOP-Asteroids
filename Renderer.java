
import java.awt.*;
import java.util.List;

public class Renderer {

    public void drawBackground(Graphics2D g2d, int width, int height) {
        g2d.setColor(Color.BLACK);
        g2d.fillRect(0, 0, width, height);
    }

    public void drawShip(Graphics2D g2d, Ship ship) {
        g2d.setColor(Color.WHITE);
        Polygon triangle = ship.getShape();
        g2d.fill(triangle);
    }

    public void drawProjectiles(Graphics2D g2d, List<Projectile> projectiles) {
        g2d.setColor(Color.WHITE);
        for (Projectile p : projectiles) {
            int x = (int) p.getPositionX();
            int y = (int) p.getPositionY();
            g2d.fillOval(x - 2, y - 2, 4, 4);
        }
    }

    public void drawAsteroids(Graphics2D g2d, List<Asteroid> asteroids) {
        g2d.setColor(Color.GRAY);
        for (Asteroid a : asteroids) {
            a.draw(g2d);
        }
    }

    public void drawScore(Graphics2D g2d, int score) {
        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.BOLD, 20));
        g2d.drawString("Score: " + score, 20, 30);
    }

    public void drawGameOver(Graphics2D g2d, int width, int height) {
        String text = "GAME OVER";
        String subtext = "Press ENTER to Restart";

        g2d.setColor(Color.RED);
        g2d.setFont(new Font("Arial", Font.BOLD, 50));

        FontMetrics metrics = g2d.getFontMetrics();
        int x = (width - metrics.stringWidth(text)) / 2;
        int y = height / 2;

        g2d.drawString(text, x, y);

        g2d.setColor(Color.WHITE);
        g2d.setFont(new Font("Arial", Font.PLAIN, 20));
        metrics = g2d.getFontMetrics();
        int x2 = (width - metrics.stringWidth(subtext)) / 2;
        g2d.drawString(subtext, x2, y + 40);
    }

    public void render(Graphics2D g2d, Ship ship, List<Projectile> projectiles, List<Asteroid> asteroids, int width, int height, int score, boolean gameOver) {
        drawBackground(g2d, width, height);
        drawShip(g2d, ship);
        drawProjectiles(g2d, projectiles);
        drawAsteroids(g2d, asteroids);
        drawScore(g2d, score);

        if (gameOver) {
            drawGameOver(g2d, width, height);
        }
    }

}
