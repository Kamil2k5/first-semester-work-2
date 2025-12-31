package net.server;

import net.messages.GameStateMessage;

import java.net.*;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class GameServer {

    private final GameWorld world = new GameWorld();
    private final List<ClientHandler> clients = new CopyOnWriteArrayList<>();
    private int nextId = 0;

    public void start() throws Exception {
        ServerSocket serverSocket = new ServerSocket(1234);
        startGameLoop();

        //Socket tempSocket = new Socket("localhost", 1234);
        //world.addPlayer(0);
        //ClientHandler clientHandler = new ClientHandler(tempSocket, 0, world);
        //clients.add(clientHandler);
        //clientHandler.start();

        while (true) {
            Socket socket = serverSocket.accept();
            int id = nextId++;

            world.addPlayer(id);

            ClientHandler handler = new ClientHandler(socket, id, world);
            clients.add(handler);

            handler.start();
        }
    }

    private void startGameLoop() {
        new Thread(() -> {
            while (true) {
                world.update();
                GameStateMessage state = world.buildState();

                for (ClientHandler c : clients) {
                    c.send(state);
                }

                try {
                    Thread.sleep(16);
                } catch (InterruptedException ignored) {}
            }
        }).start();
    }

    public static void main(String[] args) throws Exception {
        new GameServer().start();
    }
}