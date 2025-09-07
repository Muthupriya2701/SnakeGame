package game;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class SnakeGame extends JFrame {

    public SnakeGame() {
        setTitle("Snake Game 🐍");
        setSize(600, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        add(new GameBoard());
        setVisible(true);
    }

    class GameBoard extends JPanel implements ActionListener, KeyListener {

        private final int SIZE = 20; // snake block size
        private ArrayList<Point> snake = new ArrayList<>();
        private int dx = SIZE, dy = 0; // initial direction
        private int foodX, foodY;
        private Timer timer;
        private Random rand = new Random();
        private int score = 0;

        public GameBoard() {
            setBackground(Color.BLACK);
            setFocusable(true);
            addKeyListener(this);

            // initialize snake with 1 block
            snake.add(new Point(100, 100));

            spawnFood();
            timer = new Timer(100, this);
            timer.start();
        }

        private void spawnFood() {
            foodX = rand.nextInt(30) * SIZE;
            foodY = rand.nextInt(30) * SIZE;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            // Draw snake
            g.setColor(Color.RED);
            for (Point p : snake) {
                g.fillRect(p.x, p.y, SIZE, SIZE);
            }

            // Draw food
            g.setColor(Color.GREEN);
            g.fillRect(foodX, foodY, SIZE, SIZE);

            // Draw score
            g.setColor(Color.WHITE);
            g.drawString("Score: " + score, 10, 10);
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            moveSnake();

            // Check collision with walls
            Point head = snake.get(0);
            if (head.x < 0 || head.x >= 600 || head.y < 0 || head.y >= 600) {
                gameOver();
            }

            // Check collision with self
            for (int i = 1; i < snake.size(); i++) {
                if (head.equals(snake.get(i))) {
                    gameOver();
                }
            }

            // Check if snake eats food
            if (head.x == foodX && head.y == foodY) {
                score++;
                snake.add(new Point(-SIZE, -SIZE)); // add new block
                spawnFood();
            }

            repaint();
        }

        private void moveSnake() {
            // Move body
            for (int i = snake.size() - 1; i > 0; i--) {
                snake.get(i).x = snake.get(i - 1).x;
                snake.get(i).y = snake.get(i - 1).y;
            }

            // Move head
            Point head = snake.get(0);
            head.x += dx;
            head.y += dy;
        }

        private void gameOver() {
            timer.stop();
            JOptionPane.showMessageDialog(this, "Game Over! Your score: " + score);
            System.exit(0);
        }

        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();

            switch (key) {
                case KeyEvent.VK_UP:
                    if (dy == 0) { dx = 0; dy = -SIZE; }
                    break;
                case KeyEvent.VK_DOWN:
                    if (dy == 0) { dx = 0; dy = SIZE; }
                    break;
                case KeyEvent.VK_LEFT:
                    if (dx == 0) { dx = -SIZE; dy = 0; }
                    break;
                case KeyEvent.VK_RIGHT:
                    if (dx == 0) { dx = SIZE; dy = 0; }
                    break;
            }
        }

        @Override
        public void keyReleased(KeyEvent e) { }
        @Override
        public void keyTyped(KeyEvent e) { }
    }

    public static void main(String[] args) {
        new SnakeGame();
    }
}
