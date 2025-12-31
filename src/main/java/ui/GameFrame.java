package ui;

import net.client.GameClient;

import javax.swing.*;
import java.awt.*;


public class GameFrame extends JFrame {

    public GameFrame() throws Exception {
        setTitle("Tanks");
        setSize(720, 720);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        GamePanel panel = new GamePanel();
        panel.setBackground(Color.black);
        GameClient client = new GameClient(panel, this);

        client.connect();

        addKeyListener(new Keyboard(client));
        add(panel);

        setVisible(true);
    }
}