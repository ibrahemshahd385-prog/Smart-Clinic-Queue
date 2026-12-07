/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 4 : Doctor's Room + Recent Calls (Linked List + Stack)           Owner: Person 4
 * File   : Visit.java
 *
 * One visit to the doctor = one NODE in a visits linked list.
 *
 * Every visit is saved in TWO lists:
 *   - the patient's history  (Patient.history)  -> the patient sees all his/her visits
 *   - the clinic's visits    (Clinic.visits)    -> the doctor sees all the patients of the clinic
 * A node has only one 'next', so it can be in one list only:
 * the clinic's list gets a copy of the node (copy()).
 */
public class Visit {

    String date;       // e.g. 2026-12-01
    String time;       // e.g. 10:45
    String clinic;
    String doctor;
    String note;       // what the doctor wrote (diagnosis / medicine), can be empty
    String patientName;
    int fileNo;

    Visit next;

    public Visit(String date, String time, String clinic, String doctor, String note,
                 String patientName, int fileNo) {
        this.date = date;
        this.time = time;
        this.clinic = clinic;
        this.doctor = doctor;
        this.note = note;
        this.patientName = patientName;
        this.fileNo = fileNo;
        this.next = null;
    }

    // A new node with the same data (for the second list)
    public Visit copy() {
        return new Visit(date, time, clinic, doctor, note, patientName, fileNo);
    }
}
