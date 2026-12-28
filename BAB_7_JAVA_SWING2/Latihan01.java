package BAB_7_JAVA_SWING2;

import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class Latihan01 extends JFrame {

    public Latihan01() {
        setTitle("Latihan 01");
        setSize(360, 160);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        generateUI();
    }

    private void generateUI() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 20));

        JButton btnHalo = new JButton("ハロー");
        JButton btnMinna = new JButton("ทุกคน");
        JButton btnIbik = new JButton("IBIK");

        btnHalo.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                        Latihan01.this,
                        "ハロー is a word for 'Hello'",
                        "You just click ハロー",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        btnMinna.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                        Latihan01.this,
                        "ทุกคน is a word for 'Everyone'",
                        "You just click ทุกคน",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        btnIbik.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(
                        Latihan01.this,
                        "IBIK is an acronym for 'Institute Bisnis dan Informatika Kesatuan'",
                        "You just click IBIK",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        });

        panel.add(btnHalo);
        panel.add(btnMinna);
        panel.add(btnIbik);

        setContentPane(panel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new Latihan01().setVisible(true);
            }
        });
    }
}