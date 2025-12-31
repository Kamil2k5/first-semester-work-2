package net.server;

import model.Bullet;
import model.Direction;
import model.Tank;

import java.util.ArrayList;
import java.util.List;

import net.messages.GameStateMessage;
import net.messages.PlayerCommandMessage;
import net.states.BulletState;
import net.states.TankState;

import java.util.*;

public class GameWorld {

    private final List<Tank> tanks = new ArrayList<>();
    private final List<Bullet> bullets = new ArrayList<>();
    private final Queue<PlayerCommandMessage> commands = new LinkedList<>();

    public void addPlayer(int playerId) {
        Tank tank = new Tank(playerId, 100 + playerId * 100, 300);
        tanks.add(tank);
    }

    public void removePlayer(int id){
        tanks.remove(tanks.stream()
                .filter(t -> t.getPlayerId() == id)
                .findFirst().orElse(null));
        System.out.println("Tank has been removed id " + id);
    }

    public void enqueueCommand(PlayerCommandMessage msg) {
        commands.add(msg);
    }

    public void update() {
        processCommands();

        for (Tank t : tanks){
            t.update();
        }
        for (Bullet b : bullets){
            b.update();
        }

        for (Tank t : tanks){
            for (Bullet b : bullets){
                t.intersects(b);
            }
        }

        for (int i = 0; i < tanks.size(); i++){
            for (int j = 0; j < tanks.size(); j++){
                if (i == j){
                    continue;
                }
                tanks.get(i).intersects(tanks.get(j));
            }
        }

        //bullets.removeIf(b -> !b.isAlive());
        bullets.removeIf(b -> !b.isAlive());
    }

    private void processCommands() {
        while (!commands.isEmpty()) {
            PlayerCommandMessage msg = commands.poll();

            Tank tank = tanks.stream()
                    .filter(t -> t.getPlayerId() == msg.playerId)
                    .findFirst().orElse(null);

            if (tank == null) continue;

            if (!tank.isDestroyed()) {
                switch (msg.command) {
                    case MOVE_UP:
                        if (tank.getDirection() == Direction.UP) {
                            tank.setSpeed(5);
                        } else {
                            tank.setSpeed(0);
                            tank.setDirection(Direction.UP);
                        }
                        break;
                    case MOVE_DOWN:
                        if (tank.getDirection() == Direction.DOWN) {
                            tank.setSpeed(5);
                        } else {
                            tank.setSpeed(0);
                            tank.setDirection(Direction.DOWN);
                        }
                        break;
                    case MOVE_LEFT:
                        if (tank.getDirection() == Direction.LEFT) {
                            tank.setSpeed(5);
                        } else {
                            tank.setSpeed(0);
                            tank.setDirection(Direction.LEFT);
                        }
                        break;
                    case MOVE_RIGHT:
                        if (tank.getDirection() == Direction.RIGHT) {
                            tank.setSpeed(5);
                        } else {
                            tank.setSpeed(0);
                            tank.setDirection(Direction.RIGHT);
                        }
                        break;
                    case STOP:
                        tank.setSpeed(0);
                        break;
                    case SHOOT:
                        bullets.add(tank.shoot());
                        break;
                }
            }
            else{
                switch (msg.command) {
                    case RESPAWN:
                        tank.setX(10);
                        tank.setY(10);
                        tank.setDestroyed(false);
                        break;
                }
            }
        }
    }

    public GameStateMessage buildState() {
        List<TankState> ts = new ArrayList<>();
        List<BulletState> bs = new ArrayList<>();

        for (Tank t : tanks)
            ts.add(new TankState(t.getPlayerId(), t.getX(), t.getY(), t.getDirection()));

        for (Bullet b : bullets)
            bs.add(new BulletState(b.getX(), b.getY()));

        //System.out.println(tanks.size());

        return new GameStateMessage(ts, bs);
    }
}