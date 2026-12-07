/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 1 : Patients + Reception (Linked List + Array)                   Owner: Person 1
 * File   : Patient.java
 *
 * Patient is one NODE in the patients linked list.
 *
 *     head
 *      |
 *   [Patient 1 | next] -> [Patient 2 | next] -> [Patient 3 | null]
 */
public class Patient {

    // ----- data -----
    int fileNo;            // hospital file number (given automatically)
    String name;
    int age;
    String phone;
    boolean special;       // pregnant or a person with a disability

    VisitHistory history;  // PART 4: linked list of this patient's visits

    // ----- pointer -----
    Patient next;

    public Patient(int fileNo, String name, int age, String phone, boolean special) {
        this.fileNo = fileNo;
        this.name = name;
        this.age = age;
        this.phone = phone;
        this.special = special;
        this.history = new VisitHistory();
        this.next = null;
    }

    // Elderly (65+), pregnant women and people with disabilities go first
    public boolean isPriority() {
        return age >= 65 || special;
    }

    // A patient logs in with the file number + the LAST 4 DIGITS of the phone
    public boolean checkPassword(String password) {
        return password.length() == 4 && phone.endsWith(password);
    }

    public String category() {
        if (age >= 65) {
            return "Elderly 65+";
        }
        if (special) {
            return "Pregnant / Disabled";
        }
        return "Normal";
    }
}
