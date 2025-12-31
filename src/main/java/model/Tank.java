package model;

public class Tank {
    private int playerId;
    private int x, y;
    private int height = 60;
    private int width = 60;
    private int speed = 0;
    private boolean isDestroyed;
    private Direction direction = Direction.UP;

    public Tank(int playerId, int x, int y) {
        this.playerId = playerId;
        this.x = x;
        this.y = y;
        this.isDestroyed = false;
    }

    public void update() {
        if (!isDestroyed) {
            switch (direction) {
                case UP -> y -= speed;
                case DOWN -> y += speed;
                case LEFT -> x -= speed;
                case RIGHT -> x += speed;
            }
        }
    }

    public void intersects(Bullet bullet){
        //System.out.println("COLLISION CHECK");
        if (x <= bullet.getX() && x + width >= bullet.getX() + 8 &&
                y <= bullet.getY() && y + height >= bullet.getY() + 8){
            isDestroyed = true;
            bullet.destroy();
            System.out.println("DESTROYED");
        }
    }

    public void intersects(Tank tank){
        boolean withinX = x < tank.getX() && x + width > tank.getX() ||
                x < tank.getX() + tank.width && x + width > tank.getX() + tank.width ||
                tank.getX() < x && x < tank.getX() + tank.width ||
                tank.getX() < x + width && x + width < tank.getX() + tank.width;
        boolean withinY = y < tank.getY() && y + height > tank.getY() ||
                y < tank.getY() + tank.height && y + height > tank.getY() + tank.height ||
                tank.getY() < y && y < tank.getY() + tank.height ||
                tank.getY() < y + height && y + height < tank.getY() + tank.height;
        boolean collided_left = withinY && x > tank.getX() && x < tank.getX() + tank.width;
        boolean collided_right = withinY && x + width > tank.getX() && x + width < tank.getX() + tank.width;
        boolean collided_top = withinX && y > tank.getY() && y < tank.getY() + tank.height;
        boolean collided_bottom = withinX && y + height > tank.getY() && y + height < tank.getY() + tank.height;
        if (speed != 0) {
            if (collided_right && collided_top){
                if (Math.abs(x + width - tank.getX()) < Math.abs(y - tank.getY() - tank.height)){
                    collided_top = false;
                }
                else{
                    collided_right = false;
                }
            }
            if (collided_right && collided_bottom){
                if (Math.abs(x + width - tank.getX()) < Math.abs(y + height - tank.getY())){
                    collided_bottom = false;
                }
                else{
                    collided_right = false;
                }
            }
            if (collided_left && collided_bottom){
                if (Math.abs(x - tank.getX() - tank.width) < Math.abs(y + height - tank.getY())){
                    collided_bottom = false;
                }
                else{
                    collided_left = false;
                }
            }
            if (collided_left && collided_top){
                if (Math.abs(x - tank.getX() - tank.width) < Math.abs(y - tank.getY() - tank.height)){
                    collided_top = false;
                }
                else{
                    collided_left = false;
                }
            }
            if (collided_left) {
                x = tank.getX() + tank.width;
            }
            if (collided_right) {
                x = tank.getX() - width;
            }
            if (collided_top){
                y = tank.getY() + tank.height;
            }
            if (collided_bottom){
                y = tank.getY() - height;
            }
        }
    }

    public Bullet shoot() {
        return new Bullet(x + height / 2 - 4 + direction.dx * 45,
                y + width / 2 - 4 + direction.dy * 45, direction);
    }

    public int getPlayerId() { return playerId; }
    public int getX() { return x; }
    public int getY() { return y; }
    public Direction getDirection() { return direction; }

    public void setDirection(Direction d) { direction = d; }
    public void setSpeed(int s) { speed = s; }

    public boolean isDestroyed() {
        return isDestroyed;
    }

    public void setDestroyed(boolean destroyed) {
        isDestroyed = destroyed;
    }

    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public void setWidth(int width) {
        this.width = width;
    }
}