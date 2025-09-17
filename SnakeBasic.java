import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;

public class SnakeBasic extends JPanel implements ActionListener, KeyListener {
    int size = 20, width = 600, height = 600;
    int[] x = new int[400], y = new int[400];
    int length, appleX, appleY;
    char dir;
    boolean running;
    Timer timer;
    Random rand = new Random();
    JFrame frame;
    JButton restartBtn;

    SnakeBasic(JFrame f) {
        frame = f;
        setPreferredSize(new Dimension(width, height));
        setBackground(Color.black);
        setFocusable(true);
        addKeyListener(this);
        setupGame();
        timer = new Timer(100, this);
        timer.start();
    }

    // Reset everything for a new game
    public void setupGame() {
        length = 5;
        dir = 'R';
        running = true;
        for (int i = 0; i < length; i++) {
            x[i] = 100 - i * size;
            y[i] = 100;
        }
        newApple();
        if (restartBtn != null) frame.remove(restartBtn);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(Color.red);
        g.fillOval(appleX, appleY, size, size);
        g.setColor(Color.green);
        for (int i = 0; i < length; i++) g.fillRect(x[i], y[i], size, size);

        if (!running) {
            g.setColor(Color.white);
            g.drawString("Game Over", width / 2 - 30, height / 2);

            // Show restart button only once
            if (restartBtn == null) {
                restartBtn = new JButton("Restart");
                restartBtn.setBounds(width/2 - 60, height/2 + 20, 120, 40);
                restartBtn.addActionListener(e -> {
                    setupGame();
                    restartBtn = null;
                    frame.revalidate();
                    frame.repaint();
                    timer.start();
                });
                this.setLayout(null);
                this.add(restartBtn);
                frame.revalidate();
            }
        }
    }

    public void move() {
        for (int i = length; i > 0; i--) {
            x[i] = x[i - 1];
            y[i] = y[i - 1];
        }
        if (dir == 'U') y[0] -= size;
        if (dir == 'D') y[0] += size;
        if (dir == 'L') x[0] -= size;
        if (dir == 'R') x[0] += size;
    }

    public void check() {
        if (x[0] == appleX && y[0] == appleY) { length++; newApple(); }
        if (x[0] < 0 || y[0] < 0 || x[0] >= width || y[0] >= height) { running = false; timer.stop(); }
        for (int i = 1; i < length; i++) if (x[0] == x[i] && y[0] == y[i]) { running = false; timer.stop(); }
    }

    public void newApple() {
        appleX = rand.nextInt(width / size) * size;
        appleY = rand.nextInt(height / size) * size;
    }

    public void actionPerformed(ActionEvent e) {
        if (running) { move(); check(); }
        repaint();
    }

    public void keyPressed(KeyEvent e) {
        int k = e.getKeyCode();
        if (k == KeyEvent.VK_UP && dir != 'D') dir = 'U';
        if (k == KeyEvent.VK_DOWN && dir != 'U') dir = 'D';
        if (k == KeyEvent.VK_LEFT && dir != 'R') dir = 'L';
        if (k == KeyEvent.VK_RIGHT && dir != 'L') dir = 'R';
    }
    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        JFrame f = new JFrame("Snake Game");
        SnakeBasic game = new SnakeBasic(f);
        f.add(game);
        f.pack();
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
