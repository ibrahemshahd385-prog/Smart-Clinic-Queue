/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Recent Calls (Stack) + Main Window      Owner: Person 5
 * File   : Theme.java
 *
 * The design of the program in one place: colors, fonts, and ready-made
 * components (rounded cards, buttons, text fields, drop-downs, tables, pills).
 * Every screen uses these helpers, so all screens look the same.
 */
import javax.swing.*;
import javax.swing.border.AbstractBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.plaf.basic.BasicComboBoxUI;
import javax.swing.plaf.basic.BasicScrollBarUI;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;

public class Theme {

    // ----- colors -----
    static final Color SIDEBAR      = new Color(0x0F172A);
    static final Color SIDEBAR_ITEM = new Color(0x1E293B);
    static final Color SIDEBAR_TEXT = new Color(0x94A3B8);
    static final Color PRIMARY      = new Color(0x0D9488);   // teal
    static final Color PRIMARY_SOFT = new Color(0xE6F6F4);
    static final Color BLUE         = new Color(0x2563EB);
    static final Color BLUE_SOFT    = new Color(0xEFF6FF);
    static final Color AMBER        = new Color(0xD97706);
    static final Color AMBER_SOFT   = new Color(0xFEF3C7);
    static final Color PURPLE       = new Color(0x7C3AED);
    static final Color PURPLE_SOFT  = new Color(0xEDE9FE);
    static final Color RED          = new Color(0xDC2626);
    static final Color RED_SOFT     = new Color(0xFEE2E2);
    static final Color GRAY_SOFT    = new Color(0xF1F5F9);
    static final Color BG           = new Color(0xF1F5F9);
    static final Color BORDER       = new Color(0xE2E8F0);
    static final Color TEXT         = new Color(0x0F172A);
    static final Color MUTED        = new Color(0x64748B);
    static final Color OK_TEXT      = new Color(0x047857);
    static final Color ERR_TEXT     = new Color(0xB91C1C);

    // drop-downs that are switched off stay white with grey text
    static {
        UIManager.put("ComboBox.disabledBackground", Color.WHITE);
        UIManager.put("ComboBox.disabledForeground", new Color(0x94A3B8));
    }

    // ----- fonts -----
    static Font font(int style, int size) {
        return new Font("Segoe UI", style, size);      // falls back to the default font if missing
    }

    static void smooth(Graphics2D g2) {
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_STROKE_CONTROL, RenderingHints.VALUE_STROKE_PURE);
    }

    // ----- labels -----
    static JLabel label(String text, int style, int size, Color color) {
        JLabel l = new JLabel(text);
        l.setFont(font(style, size));
        l.setForeground(color);
        return l;
    }

    // Page title + one line under it
    static JPanel pageHeader(String title, String subtitle) {
        JPanel p = new JPanel(new GridLayout(2, 1, 0, 2));
        p.setOpaque(false);
        p.setBorder(new EmptyBorder(0, 4, 16, 0));
        p.add(label(title, Font.BOLD, 24, TEXT));
        p.add(label(subtitle, Font.PLAIN, 14, MUTED));
        return p;
    }

    // ----- rounded panel (with an optional soft shadow) -----
    static class RoundPanel extends JPanel {
        Color fill;
        int radius;
        boolean shadow;

        RoundPanel(LayoutManager layout, Color fill, int radius, boolean shadow) {
            super(layout);
            this.fill = fill;
            this.radius = radius;
            this.shadow = shadow;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            int m = shadow ? 4 : 0;
            int w = getWidth() - 2 * m;
            int h = getHeight() - 2 * m - (shadow ? 2 : 0);
            if (shadow) {
                for (int i = 0; i < 4; i++) {
                    g2.setColor(new Color(15, 23, 42, 9 - i * 2));
                    g2.fillRoundRect(m - i, m - i + 3, w + 2 * i, h + 2 * i, radius + 2 * i, radius + 2 * i);
                }
            }
            g2.setColor(fill);
            g2.fillRoundRect(m, m, w, h, radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // A white card with a title. Put the content in BorderLayout.CENTER / SOUTH.
    static RoundPanel card(String title) {
        RoundPanel p = new RoundPanel(new BorderLayout(0, 14), Color.WHITE, 18, true);
        p.setBorder(new EmptyBorder(20, 24, 22, 24));
        if (title != null) {
            p.add(label(title, Font.BOLD, 16, TEXT), BorderLayout.NORTH);
        }
        return p;
    }

    // ----- buttons -----
    static JButton button(String text, Color color) {
        return new RoundButton(text, color, false);
    }

    // white button with a colored border and colored text
    static JButton outlineButton(String text, Color color) {
        return new RoundButton(text, color, true);
    }

    static class RoundButton extends JButton {
        Color color;
        boolean outline;

        RoundButton(String text, Color color, boolean outline) {
            super(text);
            this.color = color;
            this.outline = outline;
            setForeground(outline ? color : Color.WHITE);
            setFont(font(Font.BOLD, 14));
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setOpaque(false);
            setBorder(new EmptyBorder(11, 20, 11, 20));
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            Color c = color;
            if (!isEnabled()) {
                c = new Color(0xCBD5E1);
            } else if (getModel().isPressed()) {
                c = color.darker();
            } else if (getModel().isRollover()) {
                c = mix(color, Color.WHITE, 0.12f);
            }
            if (outline) {
                g2.setColor(isEnabled() && getModel().isRollover() ? mix(color, Color.WHITE, 0.9f) : Color.WHITE);
                g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);
                g2.setColor(c);
                g2.setStroke(new BasicStroke(1.4f));
                g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 12, 12);
                setForeground(isEnabled() ? color : new Color(0xCBD5E1));
            } else {
                g2.setColor(c);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 12, 12);
            }
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static Color mix(Color a, Color b, float t) {
        return new Color(
                (int) (a.getRed() + (b.getRed() - a.getRed()) * t),
                (int) (a.getGreen() + (b.getGreen() - a.getGreen()) * t),
                (int) (a.getBlue() + (b.getBlue() - a.getBlue()) * t));
    }

    // ----- rounded border that turns teal when the field is focused -----
    static class RoundBorder extends AbstractBorder {
        Color color;
        int radius;
        Insets insets;

        RoundBorder(Color color, int radius, Insets insets) {
            this.color = color;
            this.radius = radius;
            this.insets = insets;
        }

        @Override
        public void paintBorder(Component c, Graphics g, int x, int y, int w, int h) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            g2.setColor(color);
            g2.setStroke(new BasicStroke(color == PRIMARY ? 1.6f : 1.1f));
            g2.drawRoundRect(x + 1, y + 1, w - 3, h - 3, radius, radius);
            g2.dispose();
        }

        @Override
        public Insets getBorderInsets(Component c) {
            return insets;
        }
    }

    static void focusColor(final JComponent c, final RoundBorder border) {
        c.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                border.color = PRIMARY;
                c.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                border.color = BORDER;
                c.repaint();
            }
        });
    }

    // A text field with a grey hint inside when it is empty
    static class HintField extends JTextField {
        String hint;

        HintField(int columns, String hint) {
            super(columns);
            this.hint = hint;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (getText().isEmpty() && hint != null) {
                Graphics2D g2 = (Graphics2D) g.create();
                smooth(g2);
                g2.setColor(new Color(0x94A3B8));
                g2.setFont(getFont());
                Insets in = getInsets();
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(hint, in.left, (getHeight() - fm.getHeight()) / 2 + fm.getAscent());
                g2.dispose();
            }
        }
    }

    static JTextField field(int columns) {
        return field(columns, null);
    }

    static JTextField field(int columns, String hint) {
        HintField f = new HintField(columns, hint);
        f.setFont(font(Font.PLAIN, 14));
        f.setForeground(TEXT);
        f.setCaretColor(PRIMARY);
        RoundBorder border = new RoundBorder(BORDER, 12, new Insets(9, 12, 9, 12));
        f.setBorder(border);
        focusColor(f, border);
        return f;
    }

    // ----- drop-down list -----
    static <T> JComboBox<T> combo() {
        JComboBox<T> c = new JComboBox<T>();
        c.setFont(font(Font.PLAIN, 14));
        c.setBackground(Color.WHITE);
        c.setForeground(TEXT);
        c.setBorder(new RoundBorder(BORDER, 12, new Insets(5, 8, 5, 4)));
        c.setUI(new BasicComboBoxUI() {
            @Override
            protected JButton createArrowButton() {
                JButton b = new JButton(new ChevronIcon());
                b.setBorder(new EmptyBorder(0, 6, 0, 8));
                b.setContentAreaFilled(false);
                b.setFocusPainted(false);
                b.setOpaque(false);
                return b;
            }

            @Override
            public void paintCurrentValueBackground(Graphics g, Rectangle bounds, boolean hasFocus) {
                g.setColor(Color.WHITE);
                g.fillRect(bounds.x, bounds.y, bounds.width, bounds.height);
            }

            @Override
            public void paintCurrentValue(Graphics g, Rectangle bounds, boolean hasFocus) {
                super.paintCurrentValue(g, bounds, false);
            }
        });
        c.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                                                          boolean selected, boolean focus) {
                JLabel l = (JLabel) super.getListCellRendererComponent(list, value, index, selected, focus);
                l.setBorder(new EmptyBorder(6, 8, 6, 8));
                l.setFont(font(Font.PLAIN, 14));
                if (selected && index >= 0) {
                    l.setBackground(PRIMARY_SOFT);
                    l.setForeground(TEXT);
                }
                return l;
            }
        });
        c.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return c;
    }

    static class ChevronIcon implements Icon {
        public int getIconWidth() {
            return 12;
        }

        public int getIconHeight() {
            return 8;
        }

        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            g2.setColor(MUTED);
            g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g2.drawLine(x + 2, y + 2, x + 6, y + 6);
            g2.drawLine(x + 6, y + 6, x + 10, y + 2);
            g2.dispose();
        }
    }

    // ----- check box with a rounded teal box -----
    static JCheckBox checkbox(String text) {
        JCheckBox b = new JCheckBox(text);
        b.setOpaque(false);
        b.setFont(font(Font.PLAIN, 14));
        b.setForeground(TEXT);
        b.setFocusPainted(false);
        b.setIconTextGap(10);
        b.setIcon(new CheckIcon(false));
        b.setSelectedIcon(new CheckIcon(true));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    static class CheckIcon implements Icon {
        boolean on;

        CheckIcon(boolean on) {
            this.on = on;
        }

        public int getIconWidth() {
            return 20;
        }

        public int getIconHeight() {
            return 20;
        }

        public void paintIcon(Component c, Graphics g, int x, int y) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            if (on) {
                g2.setColor(PRIMARY);
                g2.fillRoundRect(x + 1, y + 1, 18, 18, 7, 7);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2.2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawLine(x + 5, y + 10, x + 9, y + 14);
                g2.drawLine(x + 9, y + 14, x + 15, y + 6);
            } else {
                g2.setColor(Color.WHITE);
                g2.fillRoundRect(x + 1, y + 1, 18, 18, 7, 7);
                g2.setColor(new Color(0xCBD5E1));
                g2.setStroke(new BasicStroke(1.4f));
                g2.drawRoundRect(x + 1, y + 1, 18, 18, 7, 7);
            }
            g2.dispose();
        }
    }

    // ----- pills (small rounded tags like "Priority" or "Normal") -----
    // returns {background, text color} for a word
    static Color[] pillColors(String text) {
        if (text.contains("2nd chance")) {
            return new Color[] {RED_SOFT, RED};
        }
        if (text.startsWith("Priority") || text.startsWith("Elderly")) {
            return new Color[] {AMBER_SOFT, AMBER};
        }
        if (text.startsWith("Pregnant")) {
            return new Color[] {PURPLE_SOFT, PURPLE};
        }
        if (text.startsWith("#") || text.startsWith("File")) {
            return new Color[] {PRIMARY_SOFT, PRIMARY};
        }
        return new Color[] {GRAY_SOFT, new Color(0x475569)};
    }

    static class Pill extends JLabel {
        Pill(String text) {
            super(text);
            setFont(font(Font.BOLD, 12));
            setBorder(new EmptyBorder(4, 11, 4, 11));
            setColors(text);
        }

        void setColors(String text) {
            setForeground(pillColors(text)[1]);
        }

        @Override
        public void setText(String text) {
            super.setText(text);
            if (text != null) {
                setForeground(pillColors(text)[1]);
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            g2.setColor(pillColors(getText())[0]);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), getHeight(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    static Pill pill(String text) {
        return new Pill(text);
    }

    // Table cell that shows its text as a pill
    static class PillRenderer extends JPanel implements TableCellRenderer {
        Pill pill = new Pill(" ");

        PillRenderer() {
            super(new FlowLayout(FlowLayout.LEFT, 10, 8));
            add(pill);
        }

        public Component getTableCellRendererComponent(JTable table, Object value, boolean selected,
                                                       boolean focus, int row, int column) {
            pill.setText(value == null ? "" : value.toString());
            setBackground(selected ? table.getSelectionBackground() : Color.WHITE);
            return this;
        }
    }

    // ----- layout helpers -----
    // labels ABOVE the fields
    static JPanel form(String[] labels, JComponent[] fields) {
        JPanel p = new JPanel(new GridBagLayout());
        p.setOpaque(false);
        GridBagConstraints c = new GridBagConstraints();
        c.gridx = 0;
        c.weightx = 1;
        c.fill = GridBagConstraints.HORIZONTAL;
        c.anchor = GridBagConstraints.WEST;
        int y = 0;
        for (int i = 0; i < labels.length; i++) {
            c.gridy = y++;
            c.insets = new Insets(i == 0 ? 0 : 12, 0, 6, 0);
            p.add(label(labels[i], Font.BOLD, 13, MUTED), c);
            c.gridy = y++;
            c.insets = new Insets(0, 0, 0, 0);
            p.add(fields[i], c);
        }
        return p;
    }

    // components in a row from left to right
    static JPanel row(JComponent... items) {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        p.setOpaque(false);
        for (JComponent item : items) {
            p.add(item);
        }
        return p;
    }

    // ----- status line under a form: green = done, red = error -----
    static JLabel status() {
        return label(" ", Font.PLAIN, 13, MUTED);
    }

    static void ok(JLabel status, String text) {
        status.setForeground(OK_TEXT);
        status.setText(text);
    }

    static void error(JLabel status, String text) {
        status.setForeground(ERR_TEXT);
        status.setText(text);
    }

    // ----- tables -----
    static DefaultTableModel model(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    static JTable table(DefaultTableModel model) {
        JTable t = new JTable(model) {
            // show the full text when the mouse is on a cell that is cut
            @Override
            public String getToolTipText(java.awt.event.MouseEvent e) {
                int row = rowAtPoint(e.getPoint());
                int column = columnAtPoint(e.getPoint());
                if (row < 0 || column < 0) {
                    return null;
                }
                Object v = getValueAt(row, column);
                return v == null ? null : v.toString();
            }
        };
        t.setRowHeight(42);
        t.setFont(font(Font.PLAIN, 14));
        t.setForeground(TEXT);
        t.setShowVerticalLines(false);
        t.setShowHorizontalLines(true);
        t.setGridColor(new Color(0xEEF2F6));
        t.setIntercellSpacing(new Dimension(0, 1));
        t.setSelectionBackground(PRIMARY_SOFT);
        t.setSelectionForeground(TEXT);
        t.setFillsViewportHeight(true);
        t.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        t.setBackground(Color.WHITE);

        DefaultTableCellRenderer cell = new DefaultTableCellRenderer();
        cell.setBorder(new EmptyBorder(0, 12, 0, 12));
        cell.setHorizontalAlignment(SwingConstants.LEFT);
        t.setDefaultRenderer(Object.class, cell);

        JTableHeader header = t.getTableHeader();
        header.setReorderingAllowed(false);
        header.setPreferredSize(new Dimension(0, 40));
        header.setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value, boolean sel,
                                                           boolean focus, int row, int column) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(table, value, sel, focus, row, column);
                l.setBackground(new Color(0xF8FAFC));
                l.setForeground(MUTED);
                l.setFont(font(Font.BOLD, 13));
                l.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER), new EmptyBorder(0, 12, 0, 12)));
                return l;
            }
        });
        return t;
    }

    // show column 'column' of the table as pills
    static void pillColumn(JTable t, int column) {
        t.getColumnModel().getColumn(column).setCellRenderer(new PillRenderer());
    }

    static JScrollPane scroll(JComponent c) {
        JScrollPane s = new JScrollPane(c);
        s.setBorder(BorderFactory.createEmptyBorder());
        s.getViewport().setBackground(Color.WHITE);
        s.getVerticalScrollBar().setUI(new ThinScrollBar());
        s.getHorizontalScrollBar().setUI(new ThinScrollBar());
        s.getVerticalScrollBar().setPreferredSize(new Dimension(8, 0));
        s.getHorizontalScrollBar().setPreferredSize(new Dimension(0, 8));
        s.getVerticalScrollBar().setUnitIncrement(16);
        return s;
    }

    static class ThinScrollBar extends BasicScrollBarUI {
        @Override
        protected void configureScrollBarColors() {
            thumbColor = new Color(0xCBD5E1);
            trackColor = Color.WHITE;
        }

        @Override
        protected JButton createDecreaseButton(int orientation) {
            return noButton();
        }

        @Override
        protected JButton createIncreaseButton(int orientation) {
            return noButton();
        }

        JButton noButton() {
            JButton b = new JButton();
            b.setPreferredSize(new Dimension(0, 0));
            return b;
        }

        @Override
        protected void paintTrack(Graphics g, JComponent c, Rectangle r) {
            g.setColor(Color.WHITE);
            g.fillRect(r.x, r.y, r.width, r.height);
        }

        @Override
        protected void paintThumb(Graphics g, JComponent c, Rectangle r) {
            if (r.isEmpty()) {
                return;
            }
            Graphics2D g2 = (Graphics2D) g.create();
            smooth(g2);
            g2.setColor(thumbColor);
            g2.fillRoundRect(r.x + 1, r.y, r.width - 2, r.height, 8, 8);
            g2.dispose();
        }
    }

    // Read a whole number from a text field, or -1 if it is not a number
    static int readInt(JTextField field) {
        try {
            return Integer.parseInt(field.getText().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
