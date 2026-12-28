package BAB_8_JAVA_ACTION_HANDLER;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JRadioButton;
import javax.swing.JTextField;
import javax.swing.WindowConstants;

public class RegisterFrame extends JFrame {

    private final LoginFrame loginFrame;

    public RegisterFrame(LoginFrame loginFrame) {
        this.loginFrame = loginFrame;
        setTitle("Register");
        setSize(440, 320);
        setDefaultCloseOperation(WindowConstants.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        initUI();
    }

    private void initUI() {
        JPanel form = new JPanel(new GridLayout(7, 2, 8, 8));

        JTextField txtFullname = new JTextField();
        JTextField txtEmail = new JTextField();
        JPasswordField txtPassword = new JPasswordField("123456");
        JTextField txtPhone = new JTextField();

        JRadioButton rbFemale = new JRadioButton("Female");
        JRadioButton rbMale = new JRadioButton("Male", true);
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbFemale);
        genderGroup.add(rbMale);
        JPanel genderPanel = new JPanel();
        genderPanel.add(rbFemale);
        genderPanel.add(rbMale);

        JComboBox<String> cbCitizenship = new JComboBox<>(new String[]{"Indonesia", "Japan", "Other"});

        form.add(new JLabel("Fullname"));
        form.add(txtFullname);
        form.add(new JLabel("Email"));
        form.add(txtEmail);
        form.add(new JLabel("Password"));
        form.add(txtPassword);
        form.add(new JLabel("Phone"));
        form.add(txtPhone);
        form.add(new JLabel("Gender"));
        form.add(genderPanel);
        form.add(new JLabel("Citizenship"));
        form.add(cbCitizenship);

        JButton btnSubmit = new JButton("Submit");
        JButton btnBack = new JButton("Back to Login");
        JPanel bottom = new JPanel();
        bottom.add(btnSubmit);
        bottom.add(btnBack);

        setLayout(new BorderLayout(10, 10));
        add(form, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        btnSubmit.addActionListener(e -> {
            String fullname = txtFullname.getText().trim();
            String email = txtEmail.getText().trim();
            String password = new String(txtPassword.getPassword());
            String phone = txtPhone.getText().trim();
            String gender = rbMale.isSelected() ? "Male" : "Female";
            String citizenship = (String) cbCitizenship.getSelectedItem();

            if (fullname.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Lengkapi semua field.", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }

            LoginFrame.daftarAkun.add(new LoginFrame.Akun(fullname, email, password, phone, gender, citizenship));

            String info = "Data anda adalah\n"
                    + "Fullname: " + fullname + "\n"
                    + "Email: " + email + "\n"
                    + "Phone: " + phone + "\n"
                    + "Gender: " + gender + "\n"
                    + "Citizenship: " + citizenship;

            JOptionPane.showMessageDialog(this, info, "Berhasil ditambahkan", JOptionPane.INFORMATION_MESSAGE);
            loginFrame.setVisible(true);
            dispose();
        });

        btnBack.addActionListener(e -> {
            loginFrame.setVisible(true);
            dispose();
        });
    }
}