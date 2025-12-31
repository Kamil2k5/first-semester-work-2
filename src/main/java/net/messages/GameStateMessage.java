package net.messages;

import net.states.BulletState;
import net.states.TankState;

import java.util.List;

public class GameStateMessage implements Message {
    public List<TankState> tanks;
    public List<BulletState> bullets;

    public GameStateMessage(List<TankState> tanks, List<BulletState> bullets) {
        this.tanks = tanks;
        this.bullets = bullets;
    }

    public int getPlayerId(){
        return -1;
    }

    @Override
    public MessageType getMessageType() {
        return MessageType.GameStateMessage;
    }
}