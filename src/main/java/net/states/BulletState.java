package net.states;

import java.io.Serializable;

public class BulletState implements Serializable {
    public int x, y;

    public BulletState(int x, int y) {
        this.x = x;
        this.y = y;
    }
}