/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Recent Calls (Stack) + Main Window      Owner: Person 5
 * File   : CallRecord.java
 *
 * One call ("ticket #1004, please enter Internal Medicine")
 * = one NODE in the recent-calls stack.
 */
public class CallRecord {

    int ticketNo;
    String patient;
    String clinic;
    String time;

    CallRecord next;   // the call made BEFORE this one

    public CallRecord(int ticketNo, String patient, String clinic, String time) {
        this.ticketNo = ticketNo;
        this.patient = patient;
        this.clinic = clinic;
        this.time = time;
        this.next = null;
    }
}
