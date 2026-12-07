/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 5 : Login + Accounts + Main Window (Linked List + Array)         Owner: Person 5
 * File   : AccountList.java
 *
 * All the staff accounts in one singly linked list.
 * Operations: add (insert at end), login (linear search), count.
 */
public class AccountList {

    Account head;

    // Insert at END  -  O(n)
    public void add(int id, String password, String name, String role, int clinicId) {
        Account newAccount = new Account(id, password, name, role, clinicId);

        if (head == null) {
            head = newAccount;
            return;
        }
        Account current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newAccount;
    }

    // Login = linear search for the same id + password + role  -  O(n)
    // returns the account, or null if the login is wrong
    public Account login(int id, String password, String role) {
        Account current = head;
        while (current != null) {
            if (current.id == id && current.password.equals(password) && current.role.equals(role)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    public int count() {
        int count = 0;
        Account current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }
}
