package model;

public enum StartPosition {

    LEFT_UPPER(20, 20),
    RIGHT_UPPER(1200, 20),
    RIGHT_LOWER(1200, 650),
    LEFT_LOWER(20, 650);

    public final int dx;
    public final int dy;

    StartPosition(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

}
