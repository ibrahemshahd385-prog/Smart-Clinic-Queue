/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 2 : Clinics + Hall Screen (Linked List + Queue + Array)          Owner: Person 2
 * File   : ClinicList.java
 *
 * All the outpatient clinics in one singly linked list.
 * (The clinics are fixed: they are added once when the program starts.)
 * Linked List : add (insert at end), search, count
 * Array       : toArray() for the screens (drop-down lists and the hall screen)
 */
public class ClinicList {

    Clinic head;
    int nextId = 1;

    public boolean isEmpty() {
        return head == null;
    }

    // Insert at END  -  O(n)
    public Clinic addClinic(String name, String doctor, int avgMinutes) {
        Clinic newClinic = new Clinic(nextId, name, doctor, avgMinutes);
        nextId++;

        if (head == null) {
            head = newClinic;
            return newClinic;
        }

        Clinic current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newClinic;
        return newClinic;
    }

    // Linear search by id  -  O(n)
    public Clinic search(int id) {
        Clinic current = head;
        while (current != null) {
            if (current.id == id) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public int count() {
        int count = 0;
        Clinic current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Copy the linked list into an ARRAY  -  O(n)
    public Clinic[] toArray() {
        Clinic[] result = new Clinic[count()];
        int i = 0;
        Clinic current = head;
        while (current != null) {
            result[i] = current;
            i++;
            current = current.next;
        }
        return result;
    }
}
