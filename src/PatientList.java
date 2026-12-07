/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 1 : Patients + Reception (Linked List + Array)                   Owner: Person 1
 * File   : PatientList.java
 *
 * All the patients of the hospital in one singly linked list.
 * A patient is registered ONCE and keeps the same file number,
 * so next time he/she comes, we find the file and the old visits.
 *
 * Linked List : register (insert at end), search, count
 * Array       : toArray() and searchByName() return a Patient[] array,
 *               so the screen can show the patients in a table.
 */
public class PatientList {

    Patient head;
    int nextFileNo = 1;     // file numbers are given automatically: 1, 2, 3, ...

    public boolean isEmpty() {
        return head == null;
    }

    // Insert at END  -  Time O(n)
    // 1) make the node   2) empty list -> it becomes the head
    // 3) else walk to the last node and link it
    public Patient register(String name, int age, String phone, boolean special) {
        Patient newPatient = new Patient(nextFileNo, name, age, phone, special);
        nextFileNo++;

        if (head == null) {
            head = newPatient;
            return newPatient;
        }

        Patient current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newPatient;
        return newPatient;
    }

    // Linear search by file number  -  Time O(n)
    // returns the patient, or null if not found
    public Patient search(int fileNo) {
        Patient current = head;
        while (current != null) {
            if (current.fileNo == fileNo) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    // Count the nodes  -  Time O(n)
    public int count() {
        int count = 0;
        Patient current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Copy the linked list into an ARRAY  -  Time O(n)
    public Patient[] toArray() {
        Patient[] result = new Patient[count()];   // the array size = number of nodes
        int i = 0;
        Patient current = head;
        while (current != null) {
            result[i] = current;
            i++;
            current = current.next;
        }
        return result;
    }

    // All the patients whose name contains the text, in an ARRAY  -  Time O(n)
    // 1st traverse: count the matches (to know the array size)
    // 2nd traverse: put the matches in the array
    public Patient[] searchByName(String text) {
        String key = text.toLowerCase();

        int found = 0;
        Patient current = head;
        while (current != null) {
            if (current.name.toLowerCase().contains(key)) {
                found++;
            }
            current = current.next;
        }

        Patient[] result = new Patient[found];
        int i = 0;
        current = head;
        while (current != null) {
            if (current.name.toLowerCase().contains(key)) {
                result[i] = current;
                i++;
            }
            current = current.next;
        }
        return result;
    }
}
