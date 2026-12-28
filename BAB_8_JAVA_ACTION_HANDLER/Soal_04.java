package BAB_8_JAVA_ACTION_HANDLER;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class Soal_04 extends JFrame {

    private final JLabel[][] cells = new JLabel[3][3];
    private final JLabel lblScore = new JLabel("Score X:0  O:0", SwingConstants.CENTER);
    private boolean turnX = true;
    private int scoreX = 0;
    private int scoreO = 0;

    public Soal_04() {
        setTitle("Tic Tac Toe");
        setSize(360, 400);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        lblScore.setFont(new Font("SansSerif", Font.BOLD, 16));
        add(lblScore, BorderLayout.NORTH);

        JPanel board = new JPanel(new GridLayout(3, 3));
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JLabel cell = new JLabel("", SwingConstants.CENTER);
                cell.setFont(new Font("SansSerif", Font.BOLD, 48));
                cell.setBorder(BorderFactory.createLineBorder(java.awt.Color.GRAY, 2));

                cell.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseClicked(MouseEvent e) {
                        if (!cell.getText().isEmpty()) {
                            return;
                        }
                        String mark = turnX ? "X" : "O";
                        cell.setText(mark);

                        if (cekMenang(mark)) {
                            if (turnX) scoreX++;
                            else scoreO++;
                            updateScore();
                            JOptionPane.showMessageDialog(Soal_04.this, mark + " got point 1", "Message", JOptionPane.INFORMATION_MESSAGE);
                            resetBoard();
                        } else if (papanPenuh()) {
                            JOptionPane.showMessageDialog(Soal_04.this, "Draw!", "Message", JOptionPane.INFORMATION_MESSAGE);
                            resetBoard();
                        } else {
                            turnX = !turnX;
                        }
                    }
                });

                cells[r][c] = cell;
                board.add(cell);
            }
        }
        add(board, BorderLayout.CENTER);
    }

    private boolean cekMenang(String m) {
        for (int i = 0; i < 3; i++) {
            if (m.equals(cells[i][0].getText()) && m.equals(cells[i][1].getText()) && m.equals(cells[i][2].getText())) return true;
            if (m.equals(cells[0][i].getText()) && m.equals(cells[1][i].getText()) && m.equals(cells[2][i].getText())) return true;
        }
        return (m.equals(cells[0][0].getText()) && m.equals(cells[1][1].getText()) && m.equals(cells[2][2].getText()))
                || (m.equals(cells[0][2].getText()) && m.equals(cells[1][1].getText()) && m.equals(cells[2][0].getText()));
    }

    private boolean papanPenuh() {
        for (JLabel[] row : cells) {
            for (JLabel cell : row) {
                if (cell.getText().isEmpty()) return false;
            }
        }
        return true;
    }

    private void resetBoard() {
        for (JLabel[] row : cells) {
            for (JLabel cell : row) {
                cell.setText("");
            }
        }
        turnX = true;
    }

    private void updateScore() {
        lblScore.setText("Score X:" + scoreX + "  O:" + scoreO);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Soal_04().setVisible(true));
    }
}