package net.client;

import net.messages.GameStateMessage;
import ui.GamePanel;

import java.io.ObjectInputStream;

public class ListeningThread extends Thread{

    private ObjectInputStream in;
    private GamePanel panel;

    ListeningThread(ObjectInputStream in, GamePanel panel){
        this.in = in;
        this.panel = panel;
    }

    public void run(){
        try {
            while (true) {
                GameStateMessage msg = (GameStateMessage) in.readObject();
                //System.out.println("STATE: tanks=" + msg.tanks.size());
                panel.updateState(msg);
            }
        } catch (Exception e) {
        }
    }

}
