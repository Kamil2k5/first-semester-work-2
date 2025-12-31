package ui;

import net.client.GameClient;
import net.commands.PlayerCommand;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Keyboard extends KeyAdapter {

    private final GameClient client;

    public Keyboard(GameClient client) {
        this.client = client;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_W -> client.sendCommand(PlayerCommand.MOVE_UP);
            case KeyEvent.VK_S -> client.sendCommand(PlayerCommand.MOVE_DOWN);
            case KeyEvent.VK_A -> client.sendCommand(PlayerCommand.MOVE_LEFT);
            case KeyEvent.VK_D -> client.sendCommand(PlayerCommand.MOVE_RIGHT);
            case KeyEvent.VK_X -> client.sendCommand(PlayerCommand.STOP);
            case KeyEvent.VK_R -> client.sendCommand(PlayerCommand.RESPAWN);
            case KeyEvent.VK_SPACE -> client.sendCommand(PlayerCommand.SHOOT);
            case KeyEvent.VK_P -> client.disconnect();
        }
    }
}