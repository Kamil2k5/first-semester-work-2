package net.messages;

public class ConnectMessage implements Message {
    public int playerId;

    public ConnectMessage(int playerId) {
        this.playerId = playerId;
    }

    @Override
    public int getPlayerId() {
        return playerId;
    }

    @Override
    public MessageType getMessageType() {
        return MessageType.ConnectMessage;
    }
}