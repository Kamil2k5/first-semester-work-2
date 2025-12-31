package net.states;

import model.Direction;

import java.io.Serializable;

public class TankState implements Serializable {
    public int id;
    public int x, y;
    public Direction direction;

    public TankState(int id, int x, int y, Direction direction) {
        this.id = id;
        this.x = x;
        this.y = y;
        this.direction = direction;
    }
}