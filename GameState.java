
import java.util.ArrayList;
import java.util.List;

public class GameState {

    private Ship ship;
    private List<Projectile> projectiles = new ArrayList<>();
    private List<Asteroid> asteroids = new ArrayList<>();
    private CollisionManager collisionManager = new CollisionManager();
    private int score = 0;
    private boolean gameOver = false;

    public boolean isGameOver() {
        return gameOver;
    }

    public int getScore() {
        return score;
    }

    public GameState() {
        ship = new Ship();
    }

    public Ship getShip() {
        return ship;
    }

    public List<Projectile> getProjectiles() {
        return projectiles;
    }

    public List<Asteroid> getAsteroids() {
        return asteroids;
    }

    public void resetGame() {
        score = 0;
        ship.reset();
        asteroids.clear();
        gameOver = false;
    }

    public void update(int width, int height) {

        if (gameOver) {
            return;
        }

        ship.update();
        projectiles.forEach(Projectile::update);
        asteroids.forEach(a -> a.update(width, height));

        collisionManager.checkCollision(ship, projectiles, asteroids);

        for (Asteroid a : asteroids) {
            if (a.isDestroyed()) {
                score += 1;
            }
        }

        if (!ship.isAlive()) {
            gameOver = true;
        }

        projectiles.removeIf(p -> !p.isAlive() || p.offScreen(width, height));
        asteroids.removeIf(Asteroid::isDestroyed);

        if (asteroids.size() < 5) {
            generateAsteroids(1, width, height);
        }
    }

    public void generateAsteroids(int count, int width, int height) {
        for (int i = 0; i < count; i++) {
            double x = Math.random() * width;
            double y = Math.random() * height;
            double velocityX = Math.random() * 2 - 1;
            double velocityY = Math.random() * 2 - 1;
            int size = 40 + (int) (Math.random() * 20);
            asteroids.add(new Asteroid(x, y, velocityX, velocityY, size, 1));
        }
    }
}
