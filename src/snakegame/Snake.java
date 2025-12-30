package snakegame;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import javax.swing.JPanel;

/**
 * @author Ould_Hamdi
 */
public class Snake extends JPanel {
    ArrayList<Integer> snakePosX;
    ArrayList<Integer> snakePosY;
    public Snake(){
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        g.setColor(Color.red);
        g.fillRect(0, 0, 30, 30);
    }
    
}
