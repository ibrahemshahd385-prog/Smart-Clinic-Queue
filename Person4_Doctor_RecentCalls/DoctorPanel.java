/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 4 : Doctor's Room + Recent Calls (Linked List + Stack)           Owner: Person 4
 * File   : DoctorPanel.java
 *
 * The "Doctor's room" screen:
 *   - call the next patient (priority queue first)
 *   - the doctor sees the patient's LAST visit (the head of the visits linked list)
 *   - "Came": a new visit is inserted at the beginning of the history
 *     (the doctor can write a note, but it is not required)
 *   - "Didn't come": second chance (back 3 places), or removed the second time
 *   - the visits of the clinic: ALL the patients the doctor saw, newest first
 *     (the clinic's visits linked list comes as an ARRAY). Nothing from other clinics.
 */
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class DoctorPanel extends JPanel implements Refreshable {

    Hospital hospital;
    Clinic[] clinicArray = new Clinic[0];

    QueueNode current;        // the patient in the room now (null = nobody)
    Clinic currentClinic;
    Clinic lockedClinic;      // the clinic of the doctor who logged in

    JComboBox<String> clinicBox = Theme.combo();
    Theme.Pill waitingPill = Theme.pill(Lang.f("{0} waiting", 0));
    JButton callButton = Theme.button("Call next patient", Theme.PRIMARY);

    Avatar avatar = new Avatar();
    JLabel roomName = Theme.label("Nobody in the room", Font.BOLD, 19, Theme.TEXT);
    Theme.Pill ticketPill = Theme.pill("#----");
    Theme.Pill agePill = Theme.pill(" ");
    Theme.Pill categoryPill = Theme.pill(" ");
    Theme.Pill filePill = Theme.pill(" ");
    JLabel lastVisit = Theme.label("Press \"Call next patient\" to start.", Font.PLAIN, 14, Theme.TEXT);
    JTextArea noteArea = new JTextArea(4, 20);
    JButton cameButton = Theme.button("Came - save visit", Theme.PRIMARY);
    JButton noShowButton = Theme.outlineButton("Didn't come", Theme.AMBER);
    JLabel deskStatus = Theme.status();

    JLabel historyName = Theme.label(" ", Font.PLAIN, 14, Theme.MUTED);
    DefaultTableModel historyModel = Theme.model("Date", "Time", "Patient", "Note");
    JTable historyTable = Theme.table(historyModel);

    public DoctorPanel(Hospital hospital) {
        this.hospital = hospital;
        setLayout(new BorderLayout());
        setBackground(Theme.BG);
        setBorder(new EmptyBorder(28, 28, 24, 28));

        // ----- header + clinic bar -----
        JPanel top = new JPanel(new BorderLayout(0, 0));
        top.setOpaque(false);
        top.setBorder(new EmptyBorder(0, 0, 14, 0));
        top.add(Theme.pageHeader("Doctor's room", "Call the next patient, see the last visit, save today's visit."),
                BorderLayout.NORTH);
        Theme.RoundPanel bar = new Theme.RoundPanel(new BorderLayout(12, 0), Theme.CARD, 18, true);
        bar.setBorder(new EmptyBorder(14, 18, 16, 18));
        clinicBox.setPreferredSize(new Dimension(230, 42));
        JPanel barLeft = Theme.row(clinicBox, waitingPill);
        ((FlowLayout) barLeft.getLayout()).setHgap(12);
        bar.add(barLeft, BorderLayout.LINE_START);
        bar.add(callButton, BorderLayout.LINE_END);
        top.add(bar, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        // ----- left: the patient in the room -----
        Theme.RoundPanel roomCard = Theme.card(null);

        JPanel nameLine = Theme.row(roomName, ticketPill);
        ((FlowLayout) nameLine.getLayout()).setHgap(10);
        JPanel pills = Theme.row(agePill, categoryPill, filePill);
        ((FlowLayout) pills.getLayout()).setHgap(6);
        JPanel who = new JPanel(new GridLayout(2, 1, 0, 4));
        who.setOpaque(false);
        who.add(nameLine);
        who.add(pills);
        JPanel whoRow = new JPanel(new BorderLayout(14, 0));
        whoRow.setOpaque(false);
        whoRow.add(avatar, BorderLayout.LINE_START);
        whoRow.add(who, BorderLayout.CENTER);

        Theme.RoundPanel lastBox = new Theme.RoundPanel(new BorderLayout(0, 6), Theme.BLUE_SOFT, 14, false);
        lastBox.setBorder(new EmptyBorder(12, 14, 12, 14));
        lastBox.add(Theme.label("LAST VISIT", Font.BOLD, 11, Theme.BLUE_TEXT), BorderLayout.NORTH);
        lastBox.add(lastVisit, BorderLayout.CENTER);

        Theme.fieldColors(noteArea);
        noteArea.setLineWrap(true);
        noteArea.setWrapStyleWord(true);
        noteArea.setBorder(new EmptyBorder(4, 4, 4, 4));
        JScrollPane noteScroll = Theme.scroll(noteArea);
        Theme.RoundBorder noteBorder = new Theme.RoundBorder(Theme.BORDER, 12, new Insets(6, 8, 6, 8));
        noteScroll.setBorder(noteBorder);
        noteScroll.setOpaque(true);
        noteScroll.setBackground(Theme.CARD);
        Theme.focusColor(noteArea, noteBorder);
        noteArea.addFocusListener(new java.awt.event.FocusAdapter() {
            @Override
            public void focusGained(java.awt.event.FocusEvent e) {
                noteScroll.repaint();
            }

            @Override
            public void focusLost(java.awt.event.FocusEvent e) {
                noteScroll.repaint();
            }
        });
        JPanel noteBox = new JPanel(new BorderLayout(0, 6));
        noteBox.setOpaque(false);
        noteBox.add(Theme.label("Doctor's note (optional)", Font.BOLD, 13, Theme.MUTED), BorderLayout.NORTH);
        noteBox.add(noteScroll, BorderLayout.CENTER);

        JPanel roomTop = new JPanel(new BorderLayout(0, 14));
        roomTop.setOpaque(false);
        roomTop.add(whoRow, BorderLayout.NORTH);
        roomTop.add(lastBox, BorderLayout.CENTER);
        JPanel roomBody = new JPanel(new BorderLayout(0, 14));
        roomBody.setOpaque(false);
        roomBody.add(roomTop, BorderLayout.NORTH);
        roomBody.add(noteBox, BorderLayout.CENTER);
        roomCard.add(roomBody, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(1, 2, 10, 0));
        buttons.setOpaque(false);
        buttons.add(cameButton);
        buttons.add(noShowButton);
        JPanel roomBottom = new JPanel(new BorderLayout(0, 8));
        roomBottom.setOpaque(false);
        roomBottom.add(buttons, BorderLayout.NORTH);
        roomBottom.add(deskStatus, BorderLayout.SOUTH);
        roomCard.add(roomBottom, BorderLayout.SOUTH);
        roomCard.setPreferredSize(new Dimension(430, 0));

        // ----- right: visit history of the patient in the room -----
        Theme.RoundPanel historyCard = Theme.card(null);
        JPanel historyTop = new JPanel(new GridLayout(2, 1, 0, 2));
        historyTop.setOpaque(false);
        historyTop.add(Theme.label("Visit history", Font.BOLD, 16, Theme.TEXT));
        historyTop.add(historyName);
        historyCard.add(historyTop, BorderLayout.NORTH);
        historyCard.add(Theme.scroll(historyTable), BorderLayout.CENTER);
        historyTable.getColumnModel().getColumn(0).setMinWidth(105);
        historyTable.getColumnModel().getColumn(0).setMaxWidth(115);
        historyTable.getColumnModel().getColumn(1).setMinWidth(60);
        historyTable.getColumnModel().getColumn(1).setMaxWidth(75);
        historyTable.getColumnModel().getColumn(2).setPreferredWidth(150);
        historyTable.getColumnModel().getColumn(3).setPreferredWidth(340);   // wide enough for a normal note
        historyTable.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);   // keep the widths: the table scrolls sideways if needed

        JPanel center = new JPanel(new BorderLayout(20, 0));
        center.setOpaque(false);
        center.add(roomCard, BorderLayout.LINE_START);
        center.add(historyCard, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        clearRoom();

        callButton.addActionListener(e -> callNext());
        cameButton.addActionListener(e -> patientCame());
        noShowButton.addActionListener(e -> didNotCome());
        clinicBox.addActionListener(e -> {
            updateWaiting();
            showHistory();
        });
    }

    Clinic selectedClinic() {
        int i = clinicBox.getSelectedIndex();
        return (i >= 0 && i < clinicArray.length) ? clinicArray[i] : null;
    }

    void setRoomButtons(boolean patientInRoom) {
        cameButton.setEnabled(patientInRoom);
        noShowButton.setEnabled(patientInRoom);
        noteArea.setEnabled(patientInRoom);
        callButton.setEnabled(!patientInRoom);
        clinicBox.setEnabled(!patientInRoom && lockedClinic == null);
    }

    // After a doctor logs in, the screen works only for his/her clinic
    void setDoctorClinic(Clinic c) {
        lockedClinic = c;
        refresh();
    }

    void updateWaiting() {
        Clinic c = selectedClinic();
        waitingPill.setText(Lang.f("{0} waiting", c == null ? 0 : c.waitingCount()));
    }

    void callNext() {
        Clinic c = selectedClinic();
        if (c == null) {
            return;
        }
        QueueNode node = hospital.callNext(c);        // dequeue + push on the recent-calls stack
        if (node == null) {
            Theme.error(deskStatus, "Nobody is waiting.");
            return;
        }
        current = node;
        currentClinic = c;
        showPatient(node);
        noteArea.setText("");
        deskStatus.setText(" ");
        noteArea.requestFocusInWindow();
    }

    // Show the patient who is in the room
    void showPatient(QueueNode node) {
        Patient p = node.patient;
        avatar.setName(p.name);
        roomName.setText(p.name);
        ticketPill.setText("#" + node.ticketNo);
        agePill.setText(Lang.f("Age {0}", p.age));
        categoryPill.setText(p.category());
        filePill.show("File", Lang.f("File {0}", p.fileNo));
        setPillsVisible(true);

        Visit last = p.history.last();               // the head of the visits list
        lastVisit.setText(last == null ? Lang.tr("First visit - no history yet.")
                : Lang.html("<b>" + last.date + "</b>  -  " + Lang.tr(last.clinic) + "<br>" + Lang.note(last.note)));

        setRoomButtons(true);
        updateWaiting();
    }

    // After the language or the look changes: the same patient stays in the room
    void takeRoomFrom(DoctorPanel old) {
        if (old == null || old.current == null) {
            return;
        }
        current = old.current;
        currentClinic = old.currentClinic;
        showPatient(current);
        noteArea.setText(old.noteArea.getText());
    }

    void patientCame() {
        String note = noteArea.getText().trim();            // the note is optional (it can be empty)
        DoctorDesk.attend(currentClinic, current, note);   // insert at beginning of the history
        clearRoom();
        showHistory();                                      // the new visit appears at the top
        Theme.ok(deskStatus, "Visit saved.");
    }

    void didNotCome() {
        String name = current.patient.name;
        boolean secondChance = DoctorDesk.noShow(currentClinic, current);
        clearRoom();
        if (secondChance) {
            Theme.ok(deskStatus, Lang.f("{0} goes back 3 places (2nd chance).", name));
        } else {
            Theme.error(deskStatus, Lang.f("{0} missed twice: removed.", name));
        }
    }

    void setPillsVisible(boolean visible) {
        ticketPill.setVisible(visible);
        agePill.setVisible(visible);
        categoryPill.setVisible(visible);
        filePill.setVisible(visible);
    }

    void clearRoom() {
        current = null;
        currentClinic = null;
        avatar.setName(null);
        roomName.setText(Lang.tr("Nobody in the room"));
        setPillsVisible(false);
        lastVisit.setText(Lang.tr("Press \"Call next patient\" to start."));
        noteArea.setText("");
        deskStatus.setText(" ");
        setRoomButtons(false);
        updateWaiting();
    }

    // Fill the table with ALL the visits of this clinic, newest first
    // (the clinic's visits linked list comes as an ARRAY)
    void showHistory() {
        Clinic c = (lockedClinic != null) ? lockedClinic : selectedClinic();
        historyModel.setRowCount(0);
        if (c == null) {
            historyName.setText(" ");
            return;
        }
        Visit[] visits = c.visits.toArray();
        for (int i = 0; i < visits.length; i++) {
            Visit v = visits[i];
            String note = v.note.isEmpty() ? "No notes" : v.note;
            historyModel.addRow(new Object[] {v.date, v.time, v.patientName, note});
        }
        historyName.setText(Lang.f("{0}  -  {1} visit(s)", Lang.tr(c.name), visits.length));
    }

    @Override
    public void refresh() {
        if (current != null) {           // a patient is in the room: keep everything as it is
            updateWaiting();
            return;
        }
        Clinic sel = (lockedClinic != null) ? lockedClinic : selectedClinic();
        clinicArray = hospital.clinics.toArray();
        clinicBox.removeAllItems();
        for (int i = 0; i < clinicArray.length; i++) {
            clinicBox.addItem(clinicArray[i].name);
            if (clinicArray[i] == sel) {
                clinicBox.setSelectedIndex(i);
            }
        }
        clinicBox.setEnabled(lockedClinic == null);
        updateWaiting();
        showHistory();
    }

    // A circle with the patient's initials
    static class Avatar extends JComponent {
        String initials = null;

        Avatar() {
            setPreferredSize(new Dimension(58, 58));
        }

        @Override
        public void setName(String name) {
            if (name == null || name.trim().isEmpty()) {
                initials = null;
            } else {
                String[] parts = name.trim().split("\\s+");
                initials = parts[0].substring(0, 1).toUpperCase();
                if (parts.length > 1) {
                    initials += parts[1].substring(0, 1).toUpperCase();
                }
            }
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            Theme.smooth(g2);
            int d = Math.min(getWidth(), getHeight()) - 2;
            g2.setColor(initials == null ? Theme.GRAY_SOFT : Theme.PRIMARY_SOFT);
            g2.fillOval(1, 1, d, d);
            g2.setColor(initials == null ? Theme.CONTROL_LINE : Theme.PRIMARY_TEXT);
            g2.setFont(Theme.font(Font.BOLD, 20));
            String s = initials == null ? "-" : initials;
            FontMetrics fm = g2.getFontMetrics();
            g2.drawString(s, 1 + (d - fm.stringWidth(s)) / 2, 1 + (d - fm.getHeight()) / 2 + fm.getAscent());
            g2.dispose();
        }
    }
}
