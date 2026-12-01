/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 4 : Doctor's Room (Linked List)              Owner: Person 4
 * File   : DoctorDesk.java
 *
 * What happens in the doctor's room:
 *   1) callNext : take the next patient (priority queue first)  -> dequeue
 *   2a) attend  : the patient came -> save the visit in his/her history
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
        }
        return node;
    }

    // The patient came in: write the visit in his/her history  -  O(1)
    public static Visit attend(Clinic clinic, QueueNode node, String note) {
        Visit visit = new Visit(LocalDate.now().toString(), nowTime(), clinic.name, clinic.doctor, note);
        node.patient.history.addVisit(visit);       // insert at beginning
        return visit;
    }

    // The patient did not come when called
    // returns true  -> second chance (back 3 places)
    //         false -> removed (missed twice)
    public static boolean noShow(Clinic clinic, QueueNode node) {
        clinic.nowCalling = 0;
        if (node.missed == 0) {
            node.missed = 1;
            clinic.giveSecondChance(node, CHANCE_PLACES);
            return true;
        }
        return false;
    }
}
