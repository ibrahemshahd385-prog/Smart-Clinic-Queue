/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 3 : The Clinic Queue (Queue)                                     Owner: Person 3
 * File   : QueueNode.java
 *
 * One ticket waiting in a queue = one NODE in the queue.
 */
public class QueueNode {

    int ticketNo;
    Patient patient;      // the SAME patient object from the patients list (a reference, not a copy)
    boolean priority;     // elderly / pregnant / disabled
    int missed;           // how many times he/she was called and did not come

    QueueNode next;

    public QueueNode(int ticketNo, Patient patient) {
        this.ticketNo = ticketNo;
        this.patient = patient;
        this.priority = patient.isPriority();
        this.missed = 0;
        this.next = null;
    }
}
