package net.client;

import net.commands.PlayerCommand;
import net.messages.DisconnectMessage;
import net.messages.PlayerCommandMessage;
import net.messages.ConnectMessage;

import java.io.*;
import java.net.*;

import ui.*;


public class GameClient {

    private ObjectOutputStream out;
    private ObjectInputStream in;
    private int playerId;
    private GamePanel panel;
    private GameFrame frame;
    private Thread listeningThread;

    public GameClient(GamePanel panel, GameFrame frame) {
        this.panel = panel;
        this.frame = frame;
    }

    public void connect() throws Exception {
        Socket socket = new Socket("localhost", 1234);
        out = new ObjectOutputStream(socket.getOutputStream());
        out.flush();
        in = new ObjectInputStream(socket.getInputStream());

        ConnectMessage msg = (ConnectMessage) in.readObject();
        playerId = msg.playerId;

        listen();
        this.listeningThread.start();
    }

    private void listen() {
        this.listeningThread = new ListeningThread(this.in, this.panel);
    }

    public void sendCommand(PlayerCommand command) {
        try {
            out.writeObject(new PlayerCommandMessage(playerId, command));
            out.reset();
        } catch (IOException ignored) {}
    }

    public void disconnect(){
        try {
            out.writeObject(new DisconnectMessage(playerId));
            this.listeningThread.interrupt();
            out.close();
            in.close();
            panel.destroy();
            frame.dispose();
        } catch (IOException ignored) {}
    }
}