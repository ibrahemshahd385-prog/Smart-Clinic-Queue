/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Login + Accounts + Main Window (Linked List + Array)         Owner: Person 5
 * File   : MainWindow.java
 *
 * The program starts with the login screen. After login the window shows
 * a side menu with ONLY the screens of the user's role:
 *   Reception : Reception, Take a ticket, Waiting hall
 *   Doctor    : Doctor's room (his/her clinic only)
 *   Patient   : My turn, Waiting hall (only the clinics where he/she has a ticket)
 *
 *   Screen          Part   Class
 *   Reception       1      ReceptionPanel
 *   Take a ticket   3      QueuePanel
 *   Doctor's room   4      DoctorPanel
 *   My turn         3      PatientPanel
 *   Waiting hall    2      HallScreenPanel
 *   (login)         5      LoginPanel
 *
 * Dark / light and Arabic / English: the switches change Theme / Lang,
 * then buildScreens() makes all the screens again. The data (Hospital)
 * is not touched, and the user stays logged in.
 *
 * Run:  double-click run.bat (or open the folder in VS Code and run MainWindow)
 */
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainWindow extends JFrame {

    static final int RECEPTION = 0, TICKET = 1, DOCTOR = 2, MY_TURN = 3, HALL = 4;

    Hospital hospital = new Hospital();

    // all the screens of the program (ARRAYS, same index)
    String[] names = {"Reception", "Take a ticket", "Doctor's room", "My turn", "Waiting hall"};
    int[] icons = {Icons.PERSON, Icons.TICKET, Icons.DOCTOR, Icons.CLOCK, Icons.SCREEN};
    JPanel[] screens;

    int[] visible = new int[0];            // the screens the user can open (depends on the role)
    int selected = -1;

    CardLayout rootCards;
    JPanel root;                           // "login" or "app"
    CardLayout cards;
    JPanel content;
    JPanel menu;
    JLabel userName;
    JLabel userRole;
    LoginPanel loginPanel;

    String role = "";
    Account staff;                         // who logged in (staff) ...
    Patient patient;                       // ... or (patient)

    public MainWindow() {
        hospital.loadSampleData();
        buildScreens();
        setSize(1240, 780);
        setMinimumSize(new Dimension(1120, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // Make all the screens with the current colors and language
    void buildScreens() {
        setTitle(Lang.tr("Smart Clinic Queue"));
        screens = new JPanel[] {
            new ReceptionPanel(hospital),
            new QueuePanel(hospital),
            new DoctorPanel(hospital),
            new PatientPanel(hospital),
            new HallScreenPanel(hospital)
        };
        cards = new CardLayout();
        content = new JPanel(cards);
        for (int i = 0; i < screens.length; i++) {
            content.add(screens[i], names[i]);
        }

        menu = new JPanel();
        userName = Theme.label(" ", Font.BOLD, 14, Color.WHITE);
        userRole = Theme.label(" ", Font.PLAIN, 12, Theme.SIDEBAR_TEXT);
        JPanel app = new JPanel(new BorderLayout());
        app.add(sideMenu(), BorderLayout.LINE_START);       // on the left in English, on the right in Arabic
        app.add(content, BorderLayout.CENTER);

        loginPanel = new LoginPanel(hospital, this);
        rootCards = new CardLayout();
        root = new JPanel(rootCards);
        root.add(loginPanel, "login");
        root.add(app, "app");
        root.applyComponentOrientation(Lang.orientation());
        setContentPane(root);
        rootCards.show(root, "login");
        root.revalidate();
        root.repaint();
    }

    // ----- dark / light and Arabic / English -----
    void switchTheme() {
        Theme.setDark(!Theme.dark);
        rebuild();
    }

    void switchLanguage() {
        Lang.arabic = !Lang.arabic;
        rebuild();
    }

    void rebuild() {
        JPanel[] oldScreens = screens;
        LoginPanel oldLogin = loginPanel;
        int wasOpen = selected;
        ((HallScreenPanel) oldScreens[HALL]).timer.stop();       // the old screens stop updating
        ((PatientPanel) oldScreens[MY_TURN]).timer.stop();

        buildScreens();
        loginPanel.copyFrom(oldLogin);
        if (staff != null) {
            loginStaff(staff);
        } else if (patient != null) {
            loginPatient(patient);
        } else {
            return;                                               // still on the login screen
        }
        // the patient who is in the doctor's room stays in the room
        ((DoctorPanel) screens[DOCTOR]).takeRoomFrom((DoctorPanel) oldScreens[DOCTOR]);
        for (int i = 0; i < visible.length; i++) {
            if (visible[i] == wasOpen) {
                open(wasOpen);
            }
        }
    }

    // ----- after login -----
    void loginStaff(Account a) {
        staff = a;
        patient = null;
        role = a.role;
        ((HallScreenPanel) screens[HALL]).setPatient(null);            // reception sees all the clinics
        if (a.role.equals("Doctor")) {
            ((DoctorPanel) screens[DOCTOR]).setDoctorClinic(hospital.clinics.search(a.clinicId));
            showApp(new int[] {DOCTOR}, Lang.tr(a.name), Lang.tr("Doctor"));     // his/her clinic only
        } else {
            showApp(new int[] {RECEPTION, TICKET, HALL}, Lang.tr(a.name), Lang.tr("Reception"));
        }
    }

    void loginPatient(Patient p) {
        patient = p;
        staff = null;
        role = "Patient";
        ((PatientPanel) screens[MY_TURN]).setPatient(p);
        ((HallScreenPanel) screens[HALL]).setPatient(p);               // only the clinics of his/her tickets
        showApp(new int[] {MY_TURN, HALL}, p.name, Lang.f("Patient  -  File {0}", p.fileNo));
    }

    void showApp(int[] screensOfRole, String name, String roleText) {
        visible = screensOfRole;
        userName.setText(name);
        userRole.setText(roleText);
        buildMenu();
        rootCards.show(root, "app");
        open(visible[0]);
    }

    void logout() {
        DoctorPanel doctor = (DoctorPanel) screens[DOCTOR];
        if (role.equals("Doctor") && doctor.current != null) {
            JOptionPane.showMessageDialog(this, Lang.tr("Finish with the patient in the room first."));
            return;
        }
        role = "";
        staff = null;
        patient = null;
        ((HallScreenPanel) screens[HALL]).setPatient(null);
        visible = new int[0];
        loginPanel.reset();
        rootCards.show(root, "login");
    }

    // ----- side menu -----
    JPanel sideMenu() {
        JPanel side = new JPanel(new BorderLayout());
        side.setBackground(Theme.SIDEBAR);
        side.setPreferredSize(new Dimension(240, 0));

        Theme.RoundPanel logo = new Theme.RoundPanel(new GridBagLayout(), Theme.PRIMARY, 12, false);
        logo.setPreferredSize(new Dimension(40, 40));
        logo.add(new JLabel(new Icons(Icons.LOGO, Color.WHITE, 22)));
        JPanel brandText = new JPanel(new GridLayout(2, 1));
        brandText.setOpaque(false);
        brandText.add(Theme.label("Smart Clinic", Font.BOLD, 17, Color.WHITE));
        brandText.add(Theme.label("Queue system", Font.PLAIN, 12, Theme.SIDEBAR_TEXT));
        JPanel brand = new JPanel(new FlowLayout(FlowLayout.LEADING, 12, 0));
        brand.setOpaque(false);
        brand.setBorder(new EmptyBorder(28, 14, 30, 14));
        brand.add(logo);
        brand.add(brandText);
        side.add(brand, BorderLayout.NORTH);

        menu.setOpaque(false);
        menu.setBorder(new EmptyBorder(0, 14, 0, 14));
        JPanel menuHolder = new JPanel(new BorderLayout());
        menuHolder.setOpaque(false);
        menuHolder.add(menu, BorderLayout.NORTH);
        side.add(menuHolder, BorderLayout.CENTER);

        // who is logged in + the two switches + log out
        Theme.RoundPanel userBox = new Theme.RoundPanel(new BorderLayout(0, 10), Theme.SIDEBAR_ITEM, 14, false);
        userBox.setBorder(new EmptyBorder(12, 14, 12, 14));
        JPanel who = new JPanel(new GridLayout(2, 1, 0, 2));
        who.setOpaque(false);
        who.add(userName);
        who.add(userRole);
        userBox.add(who, BorderLayout.NORTH);

        Color line = new Color(0x334155);
        JButton themeButton = Theme.chipButton(Lang.tr(Theme.dark ? "Light" : "Dark"),
                Theme.dark ? Icons.SUN : Icons.MOON, Theme.SIDEBAR, line, Color.WHITE);
        JButton languageButton = Theme.chipButton(Lang.otherLanguage(),
                Icons.GLOBE, Theme.SIDEBAR, line, Color.WHITE);                       // "English" or the word "Arabic" in Arabic
        themeButton.setBorder(new EmptyBorder(7, 6, 7, 6));
        languageButton.setBorder(new EmptyBorder(7, 6, 7, 6));
        JPanel switches = new JPanel(new GridLayout(1, 2, 8, 0));
        switches.setOpaque(false);
        switches.add(themeButton);
        switches.add(languageButton);
        userBox.add(switches, BorderLayout.CENTER);

        JButton logoutButton = Theme.button("Log out", new Color(0x334155));
        logoutButton.setBorder(new EmptyBorder(8, 14, 8, 14));
        userBox.add(logoutButton, BorderLayout.SOUTH);
        JPanel userHolder = new JPanel(new BorderLayout());
        userHolder.setOpaque(false);
        userHolder.setBorder(new EmptyBorder(0, 14, 18, 14));
        userHolder.add(userBox);
        side.add(userHolder, BorderLayout.SOUTH);

        logoutButton.addActionListener(e -> logout());
        themeButton.addActionListener(e -> switchTheme());
        languageButton.addActionListener(e -> switchLanguage());
        return side;
    }

    void buildMenu() {
        menu.removeAll();
        menu.setLayout(new GridLayout(visible.length, 1, 0, 6));
        for (int i = 0; i < visible.length; i++) {
            menu.add(new MenuItem(visible[i]));
        }
        menu.revalidate();
        menu.repaint();
    }

    // One item of the side menu: icon + name, rounded background when selected
    class MenuItem extends JComponent {
        int index;
        boolean hover;

        MenuItem(final int index) {
            this.index = index;
            setPreferredSize(new Dimension(200, 46));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    open(index);
                }

                @Override
                public void mouseEntered(MouseEvent e) {
                    hover = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hover = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            Theme.smooth(g2);
            int w = getWidth();
            boolean on = (index == selected);
            if (on || hover) {
                g2.setColor(on ? Theme.SIDEBAR_ITEM : Theme.SIDEBAR_HOVER);
                g2.fillRoundRect(0, 0, w, getHeight(), 12, 12);
            }
            if (on) {                                          // small teal bar at the start of the item
                g2.setColor(Theme.PRIMARY);
                g2.fillRoundRect(Theme.startX(0, 4, w), 11, 4, getHeight() - 22, 4, 4);
            }
            new Icons(icons[index], on ? new Color(0x5EEAD4) : Theme.SIDEBAR_TEXT, 20)
                    .paintIcon(this, g2, Theme.startX(16, 20, w), (getHeight() - 20) / 2);
            String text = Lang.tr(names[index]);
            g2.setColor(on ? Color.WHITE : Theme.SIDEBAR_TEXT);
            g2.setFont(Theme.font(Font.BOLD, 14));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(text, Theme.startX(48, fm.stringWidth(text), w),
                    (getHeight() - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    // Show screen number i and tell it to reload its data
    void open(int i) {
        selected = i;
        menu.repaint();
        cards.show(content, names[i]);
        ((Refreshable) screens[i]).refresh();
    }

    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}
