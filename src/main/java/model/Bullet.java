package model;

public class Bullet {
    private int x, y;
    private int speed;
    private Direction direction;
    private boolean alive = true;

    public Bullet(int x, int y, Direction direction) {
        this.x = x;
        this.y = y;
        this.speed = 10;
        this.direction = direction;
    }

    public void update() {;
        switch (direction) {
            case UP -> y -= speed;
            case DOWN -> y += speed;
            case LEFT -> x -= speed;
            case RIGHT -> x += speed;
        }
        if (x > 1280 || x < 0 || y < 0 || y > 720){
            destroy();
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isAlive() { return alive; }
    public void destroy() { alive = false; }
}