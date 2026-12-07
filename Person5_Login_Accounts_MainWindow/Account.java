/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Login + Accounts + Main Window (Linked List + Array)         Owner: Person 5
 * File   : Account.java
 *
 * One staff account (reception or doctor) = one NODE in the accounts linked list.
 * (Patients do not need an account: they log in with their file number.)
 */
public class Account {

    int id;               // staff ID, e.g. 100 or 201
    String password;
    String name;          // shown in the side menu after login
    String role;          // "Reception" or "Doctor"
    int clinicId;         // for a doctor: his/her clinic. 0 for reception

    Account next;

    public Account(int id, String password, String name, String role, int clinicId) {
        this.id = id;
        this.password = password;
        this.name = name;
        this.role = role;
        this.clinicId = clinicId;
        this.next = null;
    }
}
