/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 4 : Doctor's Room (Linked List)              Owner: Person 4
 * File   : Visit.java
 *
 * One visit to the doctor = one NODE in the patient's history list.
 */
public class Visit {

    String date;       // e.g. 2026-12-01
    String time;       // e.g. 10:45
    String clinic;
    String doctor;
    String note;       // what the doctor wrote (diagnosis / medicine)

    Visit next;

    public Visit(String date, String time, String clinic, String doctor, String note) {
        this.date = date;
        this.time = time;
        this.clinic = clinic;
        this.doctor = doctor;
        this.note = note;
        this.next = null;
    }
}
