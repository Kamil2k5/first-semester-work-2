package net.messages;

import java.io.Serializable;

public interface Message extends Serializable {
    int getPlayerId();
    MessageType getMessageType();
}