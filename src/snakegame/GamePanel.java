package snakegame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 * @author Ould_Hamdi
 */
public class GamePanel extends JPanel implements KeyListener{
    ArrayList<Integer> snakePosX;
    ArrayList<Integer> snakePosY;
    Timer timer;
    Random apple;
    char direction='r';
    boolean running=false;
    int appleX;
    int appleY;
    int score=0;
    public GamePanel(){
        setLayout(null);
        setBackground(Color.black);
        setPreferredSize(new Dimension(600,600));
        setSize(600, 600);
        snakePosX=new ArrayList<>(List.of(150,120,90,60,30,0));
        snakePosY=new ArrayList<>(List.of(0,0,0,0,0,0));
        apple=new Random();
        newApple();
        addKeyListener(this);
        setFocusable(true);
        setDoubleBuffered(true);
        repaint();
        timer=new Timer(100,e->{
           if(!running){
               timer.stop();
               return;
           }
           move(direction);
           repaint();
        });
    }
    private void newApple(){
        appleX=(apple.nextInt(0,600)/30)*30;
        appleY=(apple.nextInt(0,600)/30)*30;
        while(snakePosX.contains(appleX) && snakePosY.contains(appleY))newApple();
    }
    private void move(char direction){
        int x=snakePosX.get(0);
        int y=snakePosY.get(0);
        for(int i=snakePosX.size()-1;i>=1;i--){
            snakePosX.set(i, snakePosX.get(i-1));
            snakePosY.set(i, snakePosY.get(i-1));
        }
        switch(direction){
            case 'u'->{
                if(this.direction=='d')return;
                snakePosY.set(0, (600+y-30)%600);
            }
            case 'd'->{
                if(this.direction=='u')return;
                snakePosY.set(0, (600+y+30)%600);
            }
            case 'l'->{
                if(this.direction=='r')return;
                snakePosX.set(0, (600+x-30)%600);
            }
            case 'r'->{
                if(this.direction=='l')return;
                snakePosX.set(0, (600+x+30)%600);
            }
        }
        this.direction=direction;
        if(snakePosX.get(0)==appleX && snakePosY.get(0)==appleY){
            newApple();
            snakePosX.add(snakePosX.get(snakePosX.size()-1));
            snakePosY.add(snakePosY.get(snakePosY.size()-1));
            score+=50;
        }
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }
    private void draw(Graphics g){
        g.setColor(Color.green);
        for(int i=1;i<snakePosX.size();i++){
            g.fillRect(snakePosX.get(i),snakePosY.get(i), 29, 29);
            
        }
        g.setColor(Color.red);
        g.fillRect(snakePosX.get(0),snakePosY.get(0), 30, 30);
        g.setColor(Color.orange);
        g.fillOval(appleX, appleY, 30, 30);
        g.setColor(Color.white);
        g.drawString("Score:"+score, 20, 20);
    }
    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch(e.getKeyCode()){
            case 32->{
                running=!running;
                if(running)timer.start();
                else timer.stop();
            }
            case 37->move('l');
            case 39->move('r');
            case 38->move('u');
            case 40->move('d');
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
    
}
