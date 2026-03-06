import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SnakeGame extends JPanel implements KeyListener, ActionListener {
    private final int SIZE = 20; 
    private int snakeX = 100, snakeY = 100, foodX, foodY, score = 0;
    private int velX = 0, velY = 0;
    private Timer timer;
    private Random rand = new Random();

    public SnakeGame() {
        this.setPreferredSize(new Dimension(400,400));
        this.setBackground(Color.BLACK);
        this.setFocusable(true);
        this.addKeyListener(this);
        spawnFood();
        timer = new Timer(100, this);
        timer.start();
    }

    private void spawnFood() {
        foodX = rand.nextInt(20) * SIZE;
        foodY = rand.nextInt(20) * SIZE;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.GREEN);
        g.fillRect(snakeX, snakeY, SIZE, SIZE);
        g.setColor(Color.RED);
        g.fillRect(foodX, foodY, SIZE, SIZE);
        g.setColor(Color.WHITE);
        g.drawString("Score: " + score, 10, 10);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        snakeX += velX * SIZE;
        snakeY += velY * SIZE;

        // Snake eats food
        if(snakeX == foodX && snakeY == foodY){
            score++;
            spawnFood();
        }
        repaint();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch(e.getKeyCode()){
            case KeyEvent.VK_UP -> { velX = 0; velY = -1; }
            case KeyEvent.VK_DOWN -> { velX = 0; velY = 1; }
            case KeyEvent.VK_LEFT -> { velX = -1; velY = 0; }
            case KeyEvent.VK_RIGHT -> { velX = 1; velY = 0; }
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
    @Override
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake Game");
        SnakeGame game = new SnakeGame();
        frame.add(game);
        frame.pack();
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
