/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Recent Calls (Stack) + Main Window      Owner: Person 5
 * File   : MainWindow.java
 *
 * The main window: a side menu on the left, and the screens on the right.
 * Every screen is made by a different person:
 *   Reception      Part 1   ReceptionPanel
 *   Take a ticket  Part 3   QueuePanel
 *   Doctor's room  Part 4   DoctorPanel
 *   Waiting hall   Part 2   HallScreenPanel
 *
 * Run:  cd src   then   javac *.java   then   java MainWindow
 */
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainWindow extends JFrame {

    Hospital hospital = new Hospital();
    CardLayout cards = new CardLayout();
    JPanel content = new JPanel(cards);

    String[] names = {"Reception", "Take a ticket", "Doctor's room", "Waiting hall"};
    int[] icons = {Icons.PERSON, Icons.TICKET, Icons.DOCTOR, Icons.SCREEN};
    JPanel[] screens;                              // ARRAY of the 4 screens
    MenuItem[] menuItems = new MenuItem[names.length];
    int selected = -1;

    public MainWindow() {
        super("Smart Clinic Queue");
        hospital.loadSampleData();

        screens = new JPanel[] {
            new ReceptionPanel(hospital),
            new QueuePanel(hospital),
            new DoctorPanel(hospital),
            new HallScreenPanel(hospital)
        };
        for (int i = 0; i < screens.length; i++) {
            content.add(screens[i], names[i]);
        }

        JPanel root = new JPanel(new BorderLayout());
        root.add(sideMenu(), BorderLayout.WEST);
        root.add(content, BorderLayout.CENTER);
        setContentPane(root);

        open(0);
        setSize(1240, 780);
        setMinimumSize(new Dimension(1120, 700));
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    JPanel sideMenu() {
        JPanel side = new JPanel(new BorderLayout());
        side.setBackground(Theme.SIDEBAR);
        side.setPreferredSize(new Dimension(240, 0));

        // logo + name
        Theme.RoundPanel logo = new Theme.RoundPanel(new GridBagLayout(), Theme.PRIMARY, 12, false);
        logo.setPreferredSize(new Dimension(40, 40));
        logo.add(new JLabel(new Icons(Icons.LOGO, Color.WHITE, 22)));
        JPanel brandText = new JPanel(new GridLayout(2, 1));
        brandText.setOpaque(false);
        brandText.add(Theme.label("Smart Clinic", Font.BOLD, 17, Color.WHITE));
        brandText.add(Theme.label("Queue system", Font.PLAIN, 12, Theme.SIDEBAR_TEXT));
        JPanel brand = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 0));
        brand.setOpaque(false);
        brand.setBorder(new EmptyBorder(28, 14, 30, 10));
        brand.add(logo);
        brand.add(brandText);
        side.add(brand, BorderLayout.NORTH);

        // menu
        JPanel menu = new JPanel(new GridLayout(names.length, 1, 0, 6));
        menu.setOpaque(false);
        menu.setBorder(new EmptyBorder(0, 14, 0, 14));
        for (int i = 0; i < names.length; i++) {
            menuItems[i] = new MenuItem(i);
            menu.add(menuItems[i]);
        }
        JPanel menuHolder = new JPanel(new BorderLayout());
        menuHolder.setOpaque(false);
        menuHolder.add(menu, BorderLayout.NORTH);
        side.add(menuHolder, BorderLayout.CENTER);
        return side;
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
            boolean on = (index == selected);
            if (on || hover) {
                g2.setColor(on ? Theme.SIDEBAR_ITEM : new Color(0x16213A));
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            }
            if (on) {
                g2.setColor(Theme.PRIMARY);
                g2.fillRoundRect(0, 11, 4, getHeight() - 22, 4, 4);
            }
            Color c = on ? Color.WHITE : Theme.SIDEBAR_TEXT;
            new Icons(icons[index], on ? new Color(0x5EEAD4) : Theme.SIDEBAR_TEXT, 20)
                    .paintIcon(this, g2, 16, (getHeight() - 20) / 2);
            g2.setColor(c);
            g2.setFont(Theme.font(Font.BOLD, 14));
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(names[index], 48, (getHeight() - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }

    // Show screen number i and tell it to reload its data
    void open(int i) {
        selected = i;
        for (int k = 0; k < menuItems.length; k++) {
            menuItems[k].repaint();
        }
        cards.show(content, names[i]);
        ((Refreshable) screens[i]).refresh();
    }

    public static void main(String[] args) {
        System.setProperty("awt.useSystemAAFontSettings", "on");
        System.setProperty("swing.aatext", "true");
        SwingUtilities.invokeLater(() -> new MainWindow().setVisible(true));
    }
}
