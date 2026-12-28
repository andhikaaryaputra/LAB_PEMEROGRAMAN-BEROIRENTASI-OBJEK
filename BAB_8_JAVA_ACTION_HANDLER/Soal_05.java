package BAB_8_JAVA_ACTION_HANDLER;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class Soal_05 extends JFrame implements KeyListener {

    private int x = 180;
    private int y = 140;
    private int spriteIndex = 0;
    private final String[] sprites = {"[★]", "[◆]", "[●]"};
    private final Color[] colors = {Color.BLUE, Color.RED, new Color(0, 128, 0)};

    private final JPanel canvas = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.DARK_GRAY);
            g.drawString("Kontrol: [W/A/S/D] atau Panah | Menyentuh tepi = ganti objek", 15, 25);
            g.setFont(new Font("SansSerif", Font.BOLD, 32));
            g.setColor(colors[spriteIndex]);
            g.drawString(sprites[spriteIndex], x, y);
        }
    };

    public Soal_05() {
        setTitle("Contoh Key Listener");
        setSize(460, 360);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        canvas.setFocusable(true);
        canvas.addKeyListener(this);
        add(canvas);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int step = 20;
        switch (e.getKeyCode()) {
            case KeyEvent.VK_A:
            case KeyEvent.VK_LEFT:
                x -= step;
                break;
            case KeyEvent.VK_D:
            case KeyEvent.VK_RIGHT:
                x += step;
                break;
            case KeyEvent.VK_W:
            case KeyEvent.VK_UP:
                y -= step;
                break;
            case KeyEvent.VK_S:
            case KeyEvent.VK_DOWN:
                y += step;
                break;
            default:
                return;
        }

        boolean hitEdge = false;
        int maxX = Math.max(40, canvas.getWidth() - 70);
        int maxY = Math.max(60, canvas.getHeight() - 30);

        if (x < 10) {
            x = maxX;
            hitEdge = true;
        } else if (x > maxX) {
            x = 10;
            hitEdge = true;
        }

        if (y < 45) {
            y = maxY;
            hitEdge = true;
        } else if (y > maxY) {
            y = 45;
            hitEdge = true;
        }

        if (hitEdge) {
            spriteIndex = (spriteIndex + 1) % sprites.length;
        }
        canvas.repaint();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Soal_05().setVisible(true));
    }
}