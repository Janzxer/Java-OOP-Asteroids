
import java.util.List;

public class CollisionManager {

    public void checkCollision(Ship ship, List<Projectile> projectiles, List<Asteroid> asteroids) {
        for (Projectile p : projectiles) {
            if (!p.isAlive()) {
                continue;
            }
            for (Asteroid a : asteroids) {
                if (a.isDestroyed()) {
                    continue;
                }

                double dx = p.getPositionX() - a.getPositionX();
                double dy = p.getPositionY() - a.getPositionY();
                double distance = Math.sqrt(dx * dx + dy * dy);

                if (distance < a.getSize() / 2 + 2) {
                    p.hit();
                    a.takeDamage(1);
                }
            }
        }

        if (ship.isAlive()) {
            for (Asteroid a : asteroids) {
                if (a.isDestroyed()) {
                    continue;
                }

                double dx = ship.getPositionX() - a.getPositionX();
                double dy = ship.getPositionY() - a.getPositionY();
                double distance = Math.sqrt(dx * dx + dy * dy);

                if (distance < 15 + a.getSize() / 2) {
                    ship.takeDamage(1);
                    a.takeDamage(1);
                }
            }
        }
    }
}
