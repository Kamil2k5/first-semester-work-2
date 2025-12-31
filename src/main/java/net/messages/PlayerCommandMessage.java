package net.messages;

import net.commands.PlayerCommand;

public class PlayerCommandMessage implements Message {
    public int playerId;
    public PlayerCommand command;

    public PlayerCommandMessage(int playerId, PlayerCommand command) {
        this.playerId = playerId;
        this.command = command;
    }

    @Override
    public int getPlayerId() {
        return playerId;
    }

    @Override
    public MessageType getMessageType() {
        return MessageType.PlayerCommandMessage;
    }
}