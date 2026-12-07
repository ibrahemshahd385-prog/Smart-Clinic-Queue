/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Login + Accounts + Main Window (Linked List + Array)         Owner: Person 5
 * File   : LoginPanel.java
 *
 * The login screen. The user chooses who he/she is:
 *   Patient   -> file number + last 4 digits of the phone   (search in the PatientList)
 *   Reception -> staff ID + password                         (search in the AccountList)
 *   Doctor    -> staff ID + password                         (search in the AccountList)
 * Then the main window shows only the screens of that role.
 *
 * At the top there are two switches: dark / light look, and Arabic / English.
 */
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class LoginPanel extends JPanel {

    Hospital hospital;
    MainWindow window;

    JTextField idField = Theme.field(14, "File number");
    Theme.HintPassword passwordField = Theme.passwordField("Last 4 digits of your phone");
    JRadioButton patientRadio = Theme.radio("Patient");
    JRadioButton receptionRadio = Theme.radio("Reception");
    JRadioButton doctorRadio = Theme.radio("Doctor");
    JLabel idLabel = Theme.label("File number", Font.BOLD, 13, Theme.MUTED);
    JLabel status = Theme.status();

    public LoginPanel(Hospital hospital, MainWindow window) {
        this.hospital = hospital;
        this.window = window;
        setLayout(new GridLayout(1, 2));

        add(new BrandSide());

        // ----- the login card -----
        Theme.RoundPanel card = new Theme.RoundPanel(new GridBagLayout(), Theme.CARD, 22, true);
        card.setBorder(new EmptyBorder(34, 34, 32, 34));
        card.setPreferredSize(new Dimension(420, 470));

        ButtonGroup group = new ButtonGroup();
        group.add(patientRadio);
        group.add(receptionRadio);
        group.add(doctorRadio);
        patientRadio.setSelected(true);
        JPanel roles = new JPanel(new FlowLayout(FlowLayout.LEADING, 0, 0));
        roles.setOpaque(false);
        roles.add(patientRadio);
        roles.add(Box.createHorizontalStrut(18));
        roles.add(receptionRadio);
        roles.add(Box.createHorizontalStrut(18));
        roles.add(doctorRadio);

        JLabel forgot = Theme.label(Lang.html("<u>" + Lang.tr("Forgot your password?") + "</u>"),
                Font.PLAIN, 13, Theme.LINK);
        forgot.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        forgot.setHorizontalAlignment(SwingConstants.TRAILING);

        JButton loginButton = Theme.button("Login", Theme.PRIMARY);

        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.LINE_START;
        int y = 0;
        c.gridy = y++;
        card.add(Theme.label("Welcome", Font.BOLD, 26, Theme.TEXT), c);
        c.gridy = y++;
        c.insets = new Insets(2, 0, 22, 0);
        card.add(Theme.label("Sign in to continue", Font.PLAIN, 14, Theme.MUTED), c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 8, 0);
        card.add(Theme.label("I am a", Font.BOLD, 13, Theme.MUTED), c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 18, 0);
        card.add(roles, c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 6, 0);
        card.add(idLabel, c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 14, 0);
        card.add(Theme.iconField(idField, Icons.PERSON), c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 6, 0);
        card.add(Theme.label("Password", Font.BOLD, 13, Theme.MUTED), c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 8, 0);
        card.add(Theme.iconField(passwordField, Icons.LOCK), c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 18, 0);
        card.add(forgot, c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 10, 0);
        card.add(loginButton, c);
        c.gridy = y++;
        c.insets = new Insets(0, 0, 0, 0);
        card.add(status, c);

        // ----- the two switches at the top: language + dark / light -----
        JButton languageButton = Theme.chipButton(Lang.otherLanguage(),
                Icons.GLOBE, Theme.CARD, Theme.BORDER, Theme.TEXT);           // "English" or the word "Arabic" in Arabic
        JButton themeButton = Theme.chipButton(Lang.tr(Theme.dark ? "Light" : "Dark"),
                Theme.dark ? Icons.SUN : Icons.MOON, Theme.CARD, Theme.BORDER, Theme.TEXT);
        JPanel switches = new JPanel(new FlowLayout(FlowLayout.TRAILING, 10, 0));
        switches.setOpaque(false);
        switches.setBorder(new EmptyBorder(22, 22, 0, 22));
        switches.add(languageButton);
        switches.add(themeButton);

        JPanel cardHolder = new JPanel(new GridBagLayout());
        cardHolder.setOpaque(false);
        cardHolder.add(card);

        JPanel right = new JPanel(new BorderLayout());
        right.setBackground(Theme.BG);
        right.add(switches, BorderLayout.NORTH);
        right.add(cardHolder, BorderLayout.CENTER);
        add(right);

        // ----- actions -----
        patientRadio.addActionListener(e -> roleChanged());
        receptionRadio.addActionListener(e -> roleChanged());
        doctorRadio.addActionListener(e -> roleChanged());
        loginButton.addActionListener(e -> login());
        passwordField.addActionListener(e -> login());
        idField.addActionListener(e -> passwordField.requestFocusInWindow());
        languageButton.addActionListener(e -> window.switchLanguage());
        themeButton.addActionListener(e -> window.switchTheme());
        forgot.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (patientRadio.isSelected()) {
                    Theme.ok(status, "Your password is the last 4 digits of your phone.");
                } else {
                    Theme.ok(status, "Please ask the hospital IT office.");
                }
            }
        });
    }

    void roleChanged() {
        boolean patient = patientRadio.isSelected();
        idLabel.setText(Lang.tr(patient ? "File number" : "Staff ID"));
        ((Theme.HintField) idField).hint = Lang.tr(patient ? "File number" : "Staff ID");
        passwordField.hint = Lang.tr(patient ? "Last 4 digits of your phone" : "Password");
        status.setText(" ");
        idField.repaint();
        passwordField.repaint();
    }

    void login() {
        int id = Theme.readInt(idField);
        String password = new String(passwordField.getPassword());

        if (id <= 0 || password.isEmpty()) {
            Theme.error(status, "Write your ID and password.");
            return;
        }

        if (patientRadio.isSelected()) {
            Patient p = hospital.patientLogin(id, password);          // search in the PatientList
            if (p == null) {
                Theme.error(status, "Wrong file number or password.");
                return;
            }
            window.loginPatient(p);
        } else {
            String role = receptionRadio.isSelected() ? "Reception" : "Doctor";
            Account a = hospital.accounts.login(id, password, role);  // search in the AccountList
            if (a == null) {
                Theme.error(status, "Wrong ID or password.");
                return;
            }
            window.loginStaff(a);
        }
        reset();
    }

    void reset() {
        idField.setText("");
        passwordField.setText("");
        status.setText(" ");
    }

    // After the language or the look changes, the new login screen keeps what was written
    void copyFrom(LoginPanel old) {
        if (old == null) {
            return;
        }
        receptionRadio.setSelected(old.receptionRadio.isSelected());
        doctorRadio.setSelected(old.doctorRadio.isSelected());
        patientRadio.setSelected(old.patientRadio.isSelected());
        roleChanged();
        idField.setText(old.idField.getText());
        passwordField.setText(new String(old.passwordField.getPassword()));
    }

    // The other half: the color of the program with the logo and the name
    static class BrandSide extends JPanel {
        BrandSide() {
            super(new GridBagLayout());
            setBackground(Theme.BRAND);

            Theme.RoundPanel logo = new Theme.RoundPanel(new GridBagLayout(), Color.WHITE, 24, false);
            logo.setPreferredSize(new Dimension(84, 84));
            logo.add(new JLabel(new Icons(Icons.LOGO, Theme.BRAND, 46)));
            JPanel logoRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
            logoRow.setOpaque(false);
            logoRow.add(logo);

            JLabel name = Theme.label("Smart Clinic Queue", Font.BOLD, 34, Color.WHITE);
            name.setHorizontalAlignment(SwingConstants.CENTER);

            JPanel text = new JPanel(new BorderLayout(0, 24));
            text.setOpaque(false);
            text.add(logoRow, BorderLayout.NORTH);
            text.add(name, BorderLayout.CENTER);
            add(text);
        }

        // soft circles in the background
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            Theme.smooth(g2);
            g2.setColor(new Color(255, 255, 255, 18));
            g2.fillOval(-120, -140, 380, 380);
            g2.fillOval(getWidth() - 220, getHeight() - 200, 360, 360);
            g2.setColor(new Color(255, 255, 255, 10));
            g2.fillOval(getWidth() - 160, 60, 120, 120);
            g2.dispose();
        }
    }
}
