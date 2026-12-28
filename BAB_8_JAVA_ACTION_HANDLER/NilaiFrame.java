package BAB_8_JAVA_ACTION_HANDLER;

import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.WindowConstants;
import javax.swing.table.DefaultTableModel;

public class NilaiFrame extends JFrame {

    private DefaultTableModel model;
    private JTextField txtNpm, txtNama, txtNilai;

    public NilaiFrame() {
        setTitle("Latihan 05");
        setSize(640, 420);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initMenu();
        initUI();
    }

    private void initMenu() {
        JMenuBar menuBar = new JMenuBar();
        JMenu menuFile = new JMenu("File");
        JMenuItem itemNew = new JMenuItem("New");
        JMenuItem itemSave = new JMenuItem("Save");
        JMenuItem itemExit = new JMenuItem("Exit");

        itemNew.addActionListener(e -> clearForm());
        itemSave.addActionListener(e -> JOptionPane.showMessageDialog(this, "Data tabel tersimpan di memori."));
        itemExit.addActionListener(e -> System.exit(0));

        menuFile.add(itemNew);
        menuFile.add(itemSave);
        menuFile.addSeparator();
        menuFile.add(itemExit);

        menuBar.add(menuFile);
        menuBar.add(new JMenu("Edit"));
        menuBar.add(new JMenu("Help"));
        setJMenuBar(menuBar);
    }

    private void initUI() {
        JLabel title = new JLabel("FORM PENILAIAN MATAKULIAH PBO", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));

        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        txtNpm = new JTextField();
        txtNama = new JTextField();
        txtNilai = new JTextField();

        form.add(new JLabel("NPM"));
        form.add(txtNpm);
        form.add(new JLabel("Nama"));
        form.add(txtNama);
        form.add(new JLabel("Nilai"));
        form.add(txtNilai);

        JButton btnSubmit = new JButton("Submit");
        JButton btnClear = new JButton("Clear");
        JPanel buttons = new JPanel();
        buttons.add(btnSubmit);
        buttons.add(btnClear);

        JPanel topPanel = new JPanel(new BorderLayout(8, 8));
        topPanel.add(title, BorderLayout.NORTH);
        topPanel.add(form, BorderLayout.CENTER);
        topPanel.add(buttons, BorderLayout.SOUTH);

        model = new DefaultTableModel(new Object[]{"NPM", "Nama", "Nilai"}, 0);
        model.addRow(new Object[]{"212310018", "FATHURAHMAN AL FARIDZI", "B"});
        model.addRow(new Object[]{"212310019", "MUHAMMAD RAFI ZUHAIR ARTA", "C"});
        model.addRow(new Object[]{"212310020", "MUHAMAD SUBHAN RIZKI AFIA", "A"});

        JTable table = new JTable(model);

        btnSubmit.addActionListener(e -> {
            String npm = txtNpm.getText().trim();
            String nama = txtNama.getText().trim();
            String nilai = txtNilai.getText().trim().toUpperCase();
            if (npm.isEmpty() || nama.isEmpty() || nilai.isEmpty()) {
                JOptionPane.showMessageDialog(this, "NPM, Nama, dan Nilai wajib diisi.");
                return;
            }
            model.addRow(new Object[]{npm, nama, nilai});
            clearForm();
        });

        btnClear.addActionListener(e -> clearForm());

        setLayout(new BorderLayout(10, 10));
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    private void clearForm() {
        txtNpm.setText("");
        txtNama.setText("");
        txtNilai.setText("");
    }
}