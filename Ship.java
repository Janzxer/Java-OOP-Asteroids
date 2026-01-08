
import java.awt.Polygon;

public class Ship {

    private int health;
    private double velocityX = 0;
    private double velocityY = 0;
    private double positionX;
    private double positionY;
    private double angle;
    private boolean thrusting;

    public Ship() {
        health = 1;
        velocityX = 0;
        velocityY = 0;
        positionX = 0;
        positionY = 0;
        angle = 0.0;
        thrusting = false;
    }

    public void takeDamage(int amount) {
        health -= amount;
    }

    public boolean isAlive() {
        return health > 0;
    }

    public void reset() {
        health = 1;
        positionX = 950;
        positionY = 500;
        velocityX = 0;
        velocityY = 0;
        angle = 0;
    }

    public Projectile fire() {
        return new Projectile(positionX, positionY, angle);
    }

    public void rotateLeft(double radians) {
        angle -= radians;
        normalizeAngle();
    }

    public void rotateRight(double radians) {
        angle += radians;
        normalizeAngle();
    }

    public void setThrusting(boolean on) {
        this.thrusting = on;
    }

    public int getHealth() {
        return health;
    }

    public double getVelocityX() {
        return velocityX;
    }

    public double getVelocityY() {
        return velocityY;
    }

    public double getPositionX() {
        return positionX;
    }

    public double getPositionY() {
        return positionY;
    }

    public double getAngle() {
        return angle;
    }

    public void setAngle(double angle) {
        this.angle = angle;
    }

    public void setPosition(double x, double y) {
        positionX = x;
        positionY = y;
    }

    public void update() {
        double thrustPower = 0.1;
        double friction = 0.99;

        if (thrusting) {
            velocityX += Math.cos(angle) * thrustPower;
            velocityY += Math.sin(angle) * thrustPower;
        }

        positionX += velocityX;
        positionY += velocityY;

        velocityX *= friction;
        velocityY *= friction;
    }

    private void normalizeAngle() {
        while (angle < 0) {
            angle += 2 * Math.PI;
        }
        while (angle >= 2 * Math.PI) {
            angle -= 2 * Math.PI;
        }
    }

    public Polygon getShape() {
        int[] xPoints = new int[3];
        int[] yPoints = new int[3];

        double frontX = positionX + Math.cos(angle) * 20;
        double frontY = positionY + Math.sin(angle) * 20;

        double leftX = positionX + Math.cos(angle + Math.PI * 3 / 4) * 15;
        double leftY = positionY + Math.sin(angle + Math.PI * 3 / 4) * 15;

        double rightX = positionX + Math.cos(angle - Math.PI * 3 / 4) * 15;
        double rightY = positionY + Math.sin(angle - Math.PI * 3 / 4) * 15;

        xPoints[0] = (int) frontX;
        yPoints[0] = (int) frontY;

        xPoints[1] = (int) leftX;
        yPoints[1] = (int) leftY;

        xPoints[2] = (int) rightX;
        yPoints[2] = (int) rightY;

        return new Polygon(xPoints, yPoints, 3);
    }
}
