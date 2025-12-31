import model.Bullet;
import model.Tank;
import ui.GameFrame;

import javax.swing.*;


public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new GameFrame();
            } catch (Exception ignored) {
            }
        });
    }
}