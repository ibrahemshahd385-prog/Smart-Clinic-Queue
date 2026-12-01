/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 2 : Clinics (Linked List + Array)           Owner: Person 2
 * File   : HallScreenPanel.java
 *
 * The big screen in the waiting hall (it updates itself every second):
 *   - for every clinic: the ticket called NOW and the NEXT 3 tickets (an int[] ARRAY)
 *   - "Recently called": the top of the recent-calls STACK (Part 5), newest first
 * Only ticket numbers are shown, never patient names (privacy).
 */
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class HallScreenPanel extends JPanel implements Refreshable {

    static final Color SCREEN_BG = new Color(0x0B1120);
    static final Color ROW_BG = new Color(0x131C31);
    static final Color CHIP_BG = new Color(0x1E293B);
    static final Color SOFT = new Color(0x94A3B8);
    static final Color NOW = new Color(0x5EEAD4);
    static final Color NEWEST_BG = new Color(0x134E4A);

    Hospital hospital;
    JLabel clock = Theme.label(" ", Font.BOLD, 20, Color.WHITE);
    JPanel rows = new JPanel();
    JPanel recent = new JPanel();

    public HallScreenPanel(Hospital hospital) {
        this.hospital = hospital;
        setLayout(new BorderLayout(20, 22));
        setBackground(SCREEN_BG);
        setBorder(new EmptyBorder(28, 28, 28, 28));

        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);
        JPanel titles = new JPanel(new GridLayout(2, 1, 0, 2));
        titles.setOpaque(false);
        titles.add(Theme.label("Waiting hall", Font.BOLD, 26, Color.WHITE));
        titles.add(Theme.label("Please watch your ticket number", Font.PLAIN, 14, SOFT));
        header.add(titles, BorderLayout.WEST);
        Theme.RoundPanel clockBox = new Theme.RoundPanel(new GridBagLayout(), ROW_BG, 14, false);
        clockBox.setBorder(new EmptyBorder(10, 18, 10, 18));
        clockBox.add(clock);
        JPanel clockHolder = new JPanel(new BorderLayout());
        clockHolder.setOpaque(false);
        clockHolder.add(clockBox, BorderLayout.NORTH);
        header.add(clockHolder, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        rows.setOpaque(false);
        rows.setLayout(new BoxLayout(rows, BoxLayout.Y_AXIS));
        JPanel rowsHolder = new JPanel(new BorderLayout());
        rowsHolder.setOpaque(false);
        rowsHolder.add(rows, BorderLayout.NORTH);
        add(rowsHolder, BorderLayout.CENTER);

        recent.setOpaque(false);
        recent.setLayout(new BoxLayout(recent, BoxLayout.Y_AXIS));
        Theme.RoundPanel recentBox = new Theme.RoundPanel(new BorderLayout(0, 14), ROW_BG, 18, false);
        recentBox.setBorder(new EmptyBorder(20, 18, 20, 18));
        recentBox.setPreferredSize(new Dimension(280, 0));
        recentBox.add(Theme.label("Recently called", Font.BOLD, 16, Color.WHITE), BorderLayout.NORTH);
        JPanel recentHolder = new JPanel(new BorderLayout());
        recentHolder.setOpaque(false);
        recentHolder.add(recent, BorderLayout.NORTH);
        recentBox.add(recentHolder, BorderLayout.CENTER);
        add(recentBox, BorderLayout.EAST);

        // update every second while the screen is open
        new Timer(1000, e -> {
            if (isShowing()) {
                refresh();
            }
        }).start();
    }

    // a small rounded box with a ticket number
    JComponent chip(String text) {
        Theme.RoundPanel p = new Theme.RoundPanel(new GridBagLayout(), CHIP_BG, 12, false);
        p.setBorder(new EmptyBorder(6, 10, 6, 10));
        p.add(Theme.label(text, Font.BOLD, 15, Color.WHITE));
        return p;
    }

    JPanel clinicRow(Clinic c) {
        Theme.RoundPanel row = new Theme.RoundPanel(new GridBagLayout(), ROW_BG, 18, false);
        row.setBorder(new EmptyBorder(18, 22, 18, 22));
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 108));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel name = new JPanel(new GridLayout(2, 1, 0, 2));
        name.setOpaque(false);
        name.add(Theme.label(c.name, Font.BOLD, 19, Color.WHITE));
        name.add(Theme.label(c.doctor, Font.PLAIN, 13, SOFT));

        JPanel now = new JPanel(new BorderLayout(0, 2));
        now.setOpaque(false);
        now.add(Theme.label("NOW", Font.BOLD, 11, SOFT), BorderLayout.NORTH);
        now.add(Theme.label(c.nowCalling == 0 ? "---" : "#" + c.nowCalling, Font.BOLD, 34,
                c.nowCalling == 0 ? new Color(0x475569) : NOW), BorderLayout.CENTER);

        int[] next = c.nextTickets(3);                 // ARRAY of the next 3 tickets
        JPanel chips = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        chips.setOpaque(false);
        if (next.length == 0) {
            chips.add(Theme.label("nobody waiting", Font.PLAIN, 14, SOFT));
        }
        for (int i = 0; i < next.length; i++) {
            chips.add(chip("#" + next[i]));
            chips.add(Box.createHorizontalStrut(6));
        }
        JPanel nextPanel = new JPanel(new BorderLayout(0, 8));
        nextPanel.setOpaque(false);
        nextPanel.add(Theme.label("NEXT", Font.BOLD, 11, SOFT), BorderLayout.NORTH);
        nextPanel.add(chips, BorderLayout.CENTER);

        now.setPreferredSize(new Dimension(150, 70));
        nextPanel.setPreferredSize(new Dimension(250, 70));
        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.BOTH;
        g.weightx = 1;
        row.add(name, g);
        g.weightx = 0;
        g.insets = new Insets(0, 16, 0, 0);
        row.add(now, g);
        row.add(nextPanel, g);
        return row;
    }

    @Override
    public void refresh() {
        clock.setText(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm:ss")));

        rows.removeAll();
        Clinic[] clinics = hospital.clinics.toArray();
        for (int i = 0; i < clinics.length; i++) {
            rows.add(clinicRow(clinics[i]));
            rows.add(Box.createVerticalStrut(14));
        }

        recent.removeAll();
        CallRecord[] calls = hospital.recentCalls.topCalls(6);   // top of the STACK = newest
        if (calls.length == 0) {
            recent.add(Theme.label("No calls yet", Font.PLAIN, 14, SOFT));
        }
        for (int i = 0; i < calls.length; i++) {
            CallRecord r = calls[i];
            Theme.RoundPanel item = new Theme.RoundPanel(new BorderLayout(), i == 0 ? NEWEST_BG : ROW_BG, 12, false);
            item.setBorder(new EmptyBorder(10, 14, 10, 14));
            item.setMaximumSize(new Dimension(Integer.MAX_VALUE, 64));
            item.setAlignmentX(Component.LEFT_ALIGNMENT);
            item.add(Theme.label("#" + r.ticketNo, Font.BOLD, i == 0 ? 22 : 18, i == 0 ? NOW : Color.WHITE),
                    BorderLayout.WEST);
            item.add(Theme.label(r.time, Font.PLAIN, 13, SOFT), BorderLayout.EAST);
            item.add(Theme.label(r.clinic, Font.PLAIN, 12, SOFT), BorderLayout.SOUTH);
            recent.add(item);
            recent.add(Box.createVerticalStrut(6));
        }
        revalidate();
        repaint();
    }
}
