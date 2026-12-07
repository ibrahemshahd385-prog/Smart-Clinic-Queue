/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 4 : Doctor's Room + Recent Calls (Linked List + Stack)           Owner: Person 4
 * File   : VisitHistory.java
 *
 * Every patient has a linked list of his/her visits.
 * A new visit is added at the BEGINNING, so the newest visit is always the head.
 *
 *    head
 *     |
 *   [today] -> [last month] -> [3 months ago] -> null
 */
public class VisitHistory {

    Visit head;

    public boolean isEmpty() {
        return head == null;
    }

    // Insert at BEGINNING  -  O(1)
    // 1) newVisit.next = head    2) head = newVisit
    public void addVisit(Visit newVisit) {
        newVisit.next = head;
        head = newVisit;
    }

    // The newest visit  -  O(1)
    public Visit last() {
        return head;
    }

    public int count() {
        int count = 0;
        Visit current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Copy into an ARRAY (newest first) for the history table  -  O(n)
    public Visit[] toArray() {
        Visit[] result = new Visit[count()];
        int i = 0;
        Visit current = head;
        while (current != null) {
            result[i] = current;
            i++;
            current = current.next;
        }
        return result;
    }
}
