package net.server;

import net.commands.PlayerCommand;
import net.messages.DisconnectMessage;
import net.messages.PlayerCommandMessage;
import net.messages.ConnectMessage;
import net.messages.Message;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

public class ClientHandler extends Thread {

    private final Socket socket;
    private final int playerId;
    private final GameWorld world;
    private ObjectInputStream in;
    private ObjectOutputStream out;

    public ClientHandler(Socket socket, int playerId, GameWorld world) {
        this.socket = socket;
        this.playerId = playerId;
        this.world = world;
    }

    public void send(Message msg) {
        try {
            out.writeObject(msg);
            out.flush();
        } catch (IOException e) {
            //System.out.println(e.getMessage());
        }
    }

    @Override
    public void run() {
        try {
            out = new ObjectOutputStream(socket.getOutputStream());
            out.flush();
            in = new ObjectInputStream(socket.getInputStream());

            out.writeObject(new ConnectMessage(playerId));

            while (true) {
                try {
                    Message msg = (Message) in.readObject();
                    switch (msg.getMessageType()){
                        case PlayerCommandMessage:
                            world.enqueueCommand((PlayerCommandMessage) msg);
                            break;
                        case DisconnectMessage:
                            this.in.close();
                            this.out.close();
                            world.removePlayer(playerId);
                            this.socket.close();
                            interrupt();
                    }

                }
                catch (Exception ignored) {
                    this.in.close();
                    this.out.close();
                    world.removePlayer(playerId);
                    this.socket.close();
                    interrupt();
                }
            }
        } catch (Exception e) {
            //e.printStackTrace();
        }
    }
}