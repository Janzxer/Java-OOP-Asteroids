import java.awt.*;

public class Asteroid
{
    private double positionX;
    private double positionY;
    private double velocityX;
    private double velocityY;
    private int size;
    private int durability;

    public Asteroid(double positionX, double positionY, double velocityX, double velocityY, int size)
    {
        this(positionX, positionY, velocityX, velocityY, size, 1);
    }

    public Asteroid(double positionX, double positionY, double velocityX, double velocityY, int size, int durability)
    {
        this.positionX = positionX;
        this.positionY = positionY;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.size = size;
        this.durability = durability;
    }

    public void update (int width, int height)
    {
        positionX += velocityX;
        positionY += velocityY;

        if (positionX < 0) positionX += width;
        if (positionX > width) positionX -= width;
        if (positionY < 0) positionY += height;
        if (positionY > height) positionY -=height;
    }

    public void draw(Graphics2D g2d)
    {
        g2d.fillOval((int)(positionX - size / 2), (int)(positionY - size / 2), size, size);
    }

    public double getPositionX()
    {
        return positionX;
    }

    public double getPositionY()
    {
        return positionY;
    }

    public int getSize()
    {
        return size;
    }

    public int getDurability()
    {
        return durability;
    }

    public void takeDamage(int amount)
    {
        durability -= amount;
    }

    public boolean isDestroyed()
    {
        return durability <= 0;
    }
}