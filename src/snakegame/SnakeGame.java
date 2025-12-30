package snakegame;

import javax.swing.JFrame;

/**
 * @author Ould_Hamdi
 */
public class SnakeGame {

    public static void main(String[] args) {
        JFrame gameFrame=new JFrame("Snake Game");
        gameFrame.setSize(615,645);
        gameFrame.setResizable(false);
        gameFrame.add(new GamePanel());
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gameFrame.setVisible(true);
    }

}
