/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 1 : Reception - Patients (Linked List + Array)     Owner: Person 1
 * File   : ReceptionPanel.java
 *
 * The "Reception" screen:
 *   - register a new patient (insert at end of the PatientList)
 *   - the patients table; typing in the search box filters by name
 *     (the list comes as an ARRAY)
 */
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ReceptionPanel extends JPanel implements Refreshable {

    Hospital hospital;

    JTextField nameField = Theme.field(18, "e.g. Reda Gamal");
    JTextField ageField = Theme.field(6, "e.g. 45");
    JTextField phoneField = Theme.field(12, "11 digits");
    JCheckBox specialBox = Theme.checkbox("Pregnant or a person with a disability");
    JLabel status = Theme.status();

    JTextField searchField = Theme.field(18, "Search by name...");
    JLabel countPill = Theme.pill("0 patients");
    DefaultTableModel model = Theme.model("File #", "Name", "Age", "Category");
    JTable table = Theme.table(model);

    public ReceptionPanel(Hospital hospital) {
        this.hospital = hospital;
        setLayout(new BorderLayout());
        setBackground(Theme.BG);
        setBorder(new EmptyBorder(28, 28, 24, 28));

        add(Theme.pageHeader("Reception", "Register a patient once. The same file number is used on every visit."),
                BorderLayout.NORTH);

        // ----- left: new patient -----
        Theme.RoundPanel formCard = Theme.card("New patient");
        formCard.add(Theme.form(new String[] {"Full name", "Age", "Phone"},
                new JComponent[] {nameField, ageField, phoneField}), BorderLayout.CENTER);

        JButton registerButton = Theme.button("Register patient", Theme.PRIMARY);
        JPanel formBottom = new JPanel(new GridLayout(3, 1, 0, 10));
        formBottom.setOpaque(false);
        formBottom.add(specialBox);
        formBottom.add(registerButton);
        formBottom.add(status);
        formCard.add(formBottom, BorderLayout.SOUTH);

        JPanel left = new JPanel(new BorderLayout());
        left.setOpaque(false);
        left.setPreferredSize(new Dimension(370, 0));
        left.add(formCard, BorderLayout.NORTH);

        // ----- right: patients -----
        Theme.RoundPanel listCard = Theme.card(null);
        JPanel listTop = new JPanel(new BorderLayout(12, 0));
        listTop.setOpaque(false);
        JPanel titleRow = Theme.row(Theme.label("Patients", Font.BOLD, 16, Theme.TEXT), countPill);
        ((FlowLayout) titleRow.getLayout()).setHgap(10);
        listTop.add(titleRow, BorderLayout.WEST);
        searchField.setPreferredSize(new Dimension(240, 40));
        listTop.add(searchField, BorderLayout.EAST);
        listCard.add(listTop, BorderLayout.NORTH);
        listCard.add(Theme.scroll(table), BorderLayout.CENTER);

        table.getColumnModel().getColumn(0).setMaxWidth(80);
        table.getColumnModel().getColumn(2).setMaxWidth(70);
        table.getColumnModel().getColumn(3).setPreferredWidth(190);
        Theme.pillColumn(table, 3);

        JPanel center = new JPanel(new BorderLayout(20, 0));
        center.setOpaque(false);
        center.add(left, BorderLayout.WEST);
        center.add(listCard, BorderLayout.CENTER);
        add(center, BorderLayout.CENTER);

        registerButton.addActionListener(e -> register());
        // search while typing
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) {
                fillTable();
            }

            public void removeUpdate(DocumentEvent e) {
                fillTable();
            }

            public void changedUpdate(DocumentEvent e) {
                fillTable();
            }
        });
    }

    void register() {
        String name = nameField.getText().trim();
        int age = Theme.readInt(ageField);
        String phone = phoneField.getText().trim();

        if (name.isEmpty()) {
            Theme.error(status, "Please write the patient's name.");
            return;
        }
        if (age < 0 || age > 120) {
            Theme.error(status, "Age must be a number from 0 to 120.");
            return;
        }
        if (!phone.matches("[0-9]{11}")) {
            Theme.error(status, "Phone must be 11 digits.");
            return;
        }

        Patient p = hospital.patients.register(name, age, phone, specialBox.isSelected());
        Theme.ok(status, "Registered - file number " + p.fileNo);
        nameField.setText("");
        ageField.setText("");
        phoneField.setText("");
        specialBox.setSelected(false);
        searchField.setText("");
        fillTable();
    }

    // Fill the table from an ARRAY: all the patients, or only the search result
    void fillTable() {
        String text = searchField.getText().trim();
        Patient[] list = text.isEmpty() ? hospital.patients.toArray() : hospital.patients.searchByName(text);

        model.setRowCount(0);
        for (int i = 0; i < list.length; i++) {
            Patient p = list[i];
            model.addRow(new Object[] {p.fileNo, p.name, p.age, p.category()});
        }
        countPill.setText(hospital.patients.count() + " patients");
    }

    @Override
    public void refresh() {
        fillTable();
    }
}
