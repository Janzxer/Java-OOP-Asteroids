
public class Projectile {

    private double positionX;
    private double positionY;
    private double speedX;
    private double speedY;
    private int duration;

    public Projectile(double startX, double startY, double angle) {
        positionX = startX;
        positionY = startY;

        double speed = 10.0;
        speedX = Math.cos(angle) * speed;
        speedY = Math.sin(angle) * speed;
        duration = 100;
    }

    public double getPositionX() {
        return positionX;
    }

    public double getPositionY() {
        return positionY;
    }

    public boolean isAlive() {
        return duration > 0;
    }

    public boolean offScreen(int width, int height) {
        return positionX < 0 || positionX > width || positionY < 0 || positionY > height;
    }

    public void update() {
        positionX += speedX;
        positionY += speedY;
        duration--;
    }

    public void hit() {
        this.duration = 0;
    }
}
