package ui;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import net.messages.GameStateMessage;
import net.states.BulletState;
import net.states.TankState;

import java.util.List;
import java.util.Objects;

public class GamePanel extends JPanel {

    private List<TankState> tanks = new ArrayList<>();
    private List<BulletState> bullets = new ArrayList<>();

    private final BufferedImage tankUp = ImageIO.read(getClass().getResource("/images/dendy_style_tank_up.png"));
    private final BufferedImage tankDown = ImageIO.read(getClass().getResource("/images/dendy_style_tank_down.png"));
    private final BufferedImage tankLeft = ImageIO.read(getClass().getResource("/images/dendy_style_tank_left.png"));
    private final BufferedImage tankRight = ImageIO.read(getClass().getResource("/images/dendy_style_tank_right.png"));

    public GamePanel() throws IOException {
    }

    public void updateState(GameStateMessage msg) {
        this.tanks = msg.tanks;
        this.bullets = msg.bullets;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (tanks != null) {
            for (int i = 0; i < tanks.size(); i++) {
                Image img = switch (tanks.get(i).direction){
                    case UP -> tankUp;
                    case DOWN -> tankDown;
                    case LEFT -> tankLeft;
                    case RIGHT -> tankRight;
                };
                if (img != null){
                    g.drawImage(img, tanks.get(i).x, tanks.get(i).y, 60, 60, this);
                }
                else {
                    g.fillRect(tanks.get(i).x, tanks.get(i).y, 60, 60);
                }
            }
        }

        if (bullets != null){
            for (int i = 0; i < bullets.size(); i++) {
                g.setColor(Color.YELLOW);
                g.fillOval(bullets.get(i).x, bullets.get(i).y, 8, 8);
            }
        }
    }

    public void destroy(){
        tanks = null;
        bullets = null;
    }
}