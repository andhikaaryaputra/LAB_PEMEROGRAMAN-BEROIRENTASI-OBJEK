package BAB_8_JAVA_ACTION_HANDLER;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

public class LoginFrame extends JFrame {

    static class Akun {
        String fullname;
        String email;
        String password;
        String phone;
        String gender;
        String citizenship;

        Akun(String fullname, String email, String password, String phone, String gender, String citizenship) {
            this.fullname = fullname;
            this.email = email;
            this.password = password;
            this.phone = phone;
            this.gender = gender;
            this.citizenship = citizenship;
        }
    }

    static final ArrayList<Akun> daftarAkun = new ArrayList<>();

    private JTextField txtEmail;
    private JPasswordField txtPassword;
    private JCheckBox chkRemember;

    public LoginFrame() {
        if (daftarAkun.isEmpty()) {
            daftarAkun.add(new Akun(
                    "Asisten Dosen PBO",
                    "asdos.pbo@ibik.ac.id",
                    "123456",
                    "08123456789",
                    "Male",
                    "Indonesia"
            ));
        }

        setTitle("Login");
        setSize(420, 230);
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel form = new JPanel(new GridLayout(3, 2, 8, 8));
        txtEmail = new JTextField("asdos.pbo@ibik.ac.id");
        txtPassword = new JPasswordField();
        chkRemember = new JCheckBox("Remember password?");

        form.add(new JLabel("Email"));
        form.add(txtEmail);
        form.add(new JLabel("Password"));
        form.add(txtPassword);
        form.add(new JLabel(""));
        form.add(chkRemember);

        JButton btnRegister = new JButton("Register");
        JButton btnLogin = new JButton("Login");

        JPanel actions = new JPanel();
        actions.add(btnRegister);
        actions.add(btnLogin);

        JLabel footer = new JLabel("copyright IBIK @ 2022", SwingConstants.CENTER);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.add(form, BorderLayout.CENTER);
        root.add(actions, BorderLayout.SOUTH);

        setLayout(new BorderLayout(8, 8));
        add(root, BorderLayout.CENTER);
        add(footer, BorderLayout.SOUTH);

        btnRegister.addActionListener(e -> {
            new RegisterFrame(this).setVisible(true);
            setVisible(false);
        });

        btnLogin.addActionListener(e -> prosesLogin());
    }

    private void prosesLogin() {
        String email = txtEmail.getText().trim();
        String pass = new String(txtPassword.getPassword());

        for (Akun akun : daftarAkun) {
            if (akun.email.equalsIgnoreCase(email) && akun.password.equals(pass)) {
                JOptionPane.showMessageDialog(
                        this,
                        "Selamat datang " + akun.fullname,
                        "Data ditemukan",
                        JOptionPane.INFORMATION_MESSAGE
                );
                new NilaiFrame().setVisible(true);
                dispose();
                return;
            }
        }

        JOptionPane.showMessageDialog(
                this,
                "Email atau password tidak sesuai.",
                "Login Gagal",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}