package net.messages;

public class DisconnectMessage implements Message {
    public int playerId;

    public DisconnectMessage(int playerId) {
        this.playerId = playerId;
    }

    @Override
    public int getPlayerId() {
        return playerId;
    }

    @Override
    public MessageType getMessageType() {
        return MessageType.DisconnectMessage;
    }
}