/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 4 : Doctor's Room + Recent Calls (Linked List + Stack)           Owner: Person 4
 * File   : DoctorDesk.java
 *
 * What happens in the doctor's room:
 *   1) callNext : take the next patient (priority queue first)  -> dequeue
 *   2a) attend  : the patient came -> save the visit in his/her history
 *                 AND in the clinic's visits (the doctor's table)
 *   2b) noShow  : the patient did not come
 *        - first time : back 3 places in the queue (second chance)
 *        - second time: removed from the queue
 */
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class DoctorDesk {

    static final int CHANCE_PLACES = 3;   // a missed patient goes back 3 places

    static String nowTime() {
        return LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm"));
    }

    // Call the next patient  -  O(1)
    public static QueueNode callNext(Clinic clinic) {
        QueueNode node = clinic.takeNext();
        if (node != null) {
            clinic.nowCalling = node.ticketNo;      // shown on the hall screen
            clinic.nowPatient = node.patient;
        }
        return node;
    }

    // The patient came in: save the visit (the note can be empty)  -  O(1)
    public static Visit attend(Clinic clinic, QueueNode node, String note) {
        Patient p = node.patient;
        Visit visit = new Visit(LocalDate.now().toString(), nowTime(), clinic.name, clinic.doctor, note,
                p.name, p.fileNo);
        p.history.addVisit(visit);                  // insert at beginning of the patient's history
        clinic.visits.addVisit(visit.copy());       // insert at beginning of the clinic's visits
        clinic.nowCalling = 0;                      // nobody is being called now
        clinic.nowPatient = null;                   // the visit is finished
        return visit;
    }

    // The patient did not come when called
    // returns true  -> second chance (back 3 places)
    //         false -> removed (missed twice)
    public static boolean noShow(Clinic clinic, QueueNode node) {
        clinic.nowCalling = 0;
        clinic.nowPatient = null;
        if (node.missed == 0) {
            node.missed = 1;
            clinic.giveSecondChance(node, CHANCE_PLACES);
            return true;
        }
        return false;
    }
}
