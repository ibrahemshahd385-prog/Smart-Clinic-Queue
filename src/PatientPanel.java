/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 3 : The Clinic Queue (Queue)                                     Owner: Person 3
 * File   : PatientPanel.java
 *
 * The "My turn" screen, for a patient who logged in:
 *   - his/her tickets in all the clinics, with the position and the expected wait
 *     (it updates itself every 2 seconds while the screen is open)
 *   - "Leave queue" for the selected ticket (delete by key)
 *   - his/her visit history (newest first)
 */
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PatientPanel extends JPanel implements Refreshable {

    Hospital hospital;
    Patient patient;                 // the patient who logged in
    int[] rowTickets = new int[0];   // ARRAY: the ticket number of every row in the table

    JLabel hello = Theme.label(" ", Font.BOLD, 24, Theme.TEXT);
    JLabel info = Theme.label(" ", Font.PLAIN, 14, Theme.MUTED);
    JLabel emptyText = Theme.label(" ", Font.PLAIN, 14, Theme.MUTED);
    JLabel status = Theme.status();

    DefaultTableModel ticketModel = Theme.model("Clinic", "Ticket", "Position", "Expected wait");
    JTable ticketTable = Theme.table(ticketModel);
    DefaultTableModel visitModel = Theme.model("Date", "Clinic", "Note");
    JTable visitTable = Theme.table(visitModel);
    Timer timer;

    public PatientPanel(Hospital hospital) {
        this.hospital = hospital;
        setLayout(new BorderLayout());
        setBackground(Theme.BG);
        setBorder(new EmptyBorder(28, 28, 24, 28));

        JPanel header = new JPanel(new GridLayout(2, 1, 0, 2));
        header.setOpaque(false);
        header.setBorder(new EmptyBorder(0, 4, 16, 0));
        header.add(hello);
        header.add(info);
        add(header, BorderLayout.NORTH);

        // ----- my tickets -----
        Theme.RoundPanel ticketCard = Theme.card("My tickets");
        JPanel ticketBody = new JPanel(new BorderLayout(0, 8));
        ticketBody.setOpaque(false);
        ticketBody.add(emptyText, BorderLayout.NORTH);
        ticketBody.add(Theme.scroll(ticketTable), BorderLayout.CENTER);
        ticketCard.add(ticketBody, BorderLayout.CENTER);
        JButton leaveButton = Theme.outlineButton("Leave selected queue", Theme.AMBER);
        JPanel ticketBottom = new JPanel(new BorderLayout(12, 0));
        ticketBottom.setOpaque(false);
        ticketBottom.add(leaveButton, BorderLayout.LINE_START);
        ticketBottom.add(status, BorderLayout.CENTER);
        ticketCard.add(ticketBottom, BorderLayout.SOUTH);
        ticketCard.setPreferredSize(new Dimension(0, 290));
        Theme.pillColumn(ticketTable, 2);

        // ----- my visits -----
        Theme.RoundPanel visitCard = Theme.card("My visits");
        visitCard.add(Theme.scroll(visitTable), BorderLayout.CENTER);
        visitTable.getColumnModel().getColumn(0).setMinWidth(105);
        visitTable.getColumnModel().getColumn(0).setMaxWidth(115);
        visitTable.getColumnModel().getColumn(1).setPreferredWidth(150);
        visitTable.getColumnModel().getColumn(2).setPreferredWidth(400);

        JPanel center = new JPanel(new BorderLayout(0, 18));
        center.setOpaque(false);
        center.add(ticketCard, BorderLayout.NORTH);
        center.add(visitCard, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        leaveButton.addActionListener(e -> leaveSelected());

        // update every 2 seconds while the screen is open (the queue moves)
        timer = new Timer(2000, e -> {
            if (isShowing() && patient != null) {
                fillTickets();
            }
        });
        timer.start();
    }

    void setPatient(Patient p) {
        patient = p;
        status.setText(" ");
        refresh();
    }

    // Look for the patient in the queues of ALL the clinics (clinics ARRAY)
    void fillTickets() {
        int selected = ticketTable.getSelectedRow();
        int selectedTicket = (selected >= 0 && selected < rowTickets.length) ? rowTickets[selected] : -1;

        Clinic[] clinics = hospital.clinics.toArray();
        int[] tickets = new int[clinics.length];      // at most one ticket in every clinic
        int rows = 0;
        ticketModel.setRowCount(0);

        for (int i = 0; i < clinics.length; i++) {
            Clinic c = clinics[i];
            if (c.nowPatient == patient) {                       // the doctor is calling him/her now
                ticketModel.addRow(new Object[] {c.name, "#" + c.nowCalling, "Called now", "Go in now"});
                tickets[rows++] = c.nowCalling;
                continue;
            }
            QueueNode n = c.findByFile(patient.fileNo);
            if (n != null) {
                int position = c.positionOf(n.ticketNo);
                ticketModel.addRow(new Object[] {c.name, "#" + n.ticketNo,
                        position == 1 ? "Next" : String.valueOf(position),
                        position == 1 ? "You are next" : Lang.f("~{0} min", c.expectedWaitOf(n.ticketNo))});
                tickets[rows++] = n.ticketNo;
            }
        }
        rowTickets = tickets;

        emptyText.setText(rows == 0 ? Lang.tr("You have no tickets now. Ask the reception for a ticket.") : " ");
        for (int r = 0; r < rows; r++) {
            if (rowTickets[r] == selectedTicket) {
                ticketTable.setRowSelectionInterval(r, r);
            }
        }
    }

    void leaveSelected() {
        int row = ticketTable.getSelectedRow();
        if (row < 0) {
            Theme.error(status, "Select a ticket first.");
            return;
        }
        QueueNode removed = hospital.leaveQueue(rowTickets[row]);     // delete by key
        if (removed == null) {
            Theme.error(status, "This ticket is not waiting anymore.");
        } else {
            Theme.ok(status, Lang.f("You left the queue (ticket #{0}).", removed.ticketNo));
        }
        fillTickets();
    }

    // visits come from the patient's linked list as an ARRAY (newest first)
    void fillVisits() {
        visitModel.setRowCount(0);
        Visit[] visits = patient.history.toArray();
        for (int i = 0; i < visits.length; i++) {
            String note = visits[i].note.isEmpty() ? "No notes" : visits[i].note;
            visitModel.addRow(new Object[] {visits[i].date, visits[i].clinic, note});
        }
    }

    @Override
    public void refresh() {
        if (patient == null) {
            return;
        }
        hello.setText(Lang.f("Hello, {0}", patient.name));
        info.setText(Lang.f("File number {0}  -  {1}", patient.fileNo, Lang.tr(patient.category())));
        fillTickets();
        fillVisits();
    }
}
