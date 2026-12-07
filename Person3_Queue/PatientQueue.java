/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 3 : The Clinic Queue (Queue)                                     Owner: Person 3
 * File   : PatientQueue.java
 *
 * A Queue built with linked nodes.  FIFO = First In, First Out.
 *
 *    front                                  rear
 *      |                                      |
 *   [#1001 Mahmoud] -> [#1002 Hoda] -> [#1003 Fatma] -> null
 *
 *   enqueue = add at the REAR       O(1)
 *   dequeue = remove from the FRONT O(1)
 *
 * Every clinic has TWO of these queues (see Clinic.java):
 *   one for priority patients and one for normal patients.
 */
public class PatientQueue {

    QueueNode front;    // served first
    QueueNode rear;     // the last one who joined
    int size;

    public boolean isEmpty() {
        return front == null;
    }

    public int size() {
        return size;
    }

    // Add at the rear  -  O(1)
    public QueueNode enqueue(Patient patient, int ticketNo) {
        QueueNode newNode = new QueueNode(ticketNo, patient);

        if (rear == null) {          // empty queue: front and rear are the same node
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;     // link the old rear to the new node
            rear = newNode;          // the new node is now the rear
        }
        size++;
        return newNode;
    }

    // Remove from the front  -  O(1)
    // returns the node, or null if the queue is empty
    public QueueNode dequeue() {
        if (isEmpty()) {
            return null;
        }

        QueueNode first = front;
        front = front.next;

        if (front == null) {         // the queue became empty
            rear = null;
        }
        first.next = null;
        size--;
        return first;
    }

    // Who is first, without removing  -  O(1)
    public QueueNode peek() {
        return front;
    }

    // Position of a ticket (1 = first)  -  O(n)
    // returns -1 if the ticket is not in this queue
    public int positionOf(int ticketNo) {
        int position = 1;
        QueueNode current = front;
        while (current != null) {
            if (current.ticketNo == ticketNo) {
                return position;
            }
            position++;
            current = current.next;
        }
        return -1;
    }

    // Is this patient (file number) waiting in this queue?  -  O(n)
    public QueueNode findByFile(int fileNo) {
        QueueNode current = front;
        while (current != null) {
            if (current.patient.fileNo == fileNo) {
                return current;
            }
            current = current.next;
        }
        return null;
    }

    // A patient leaves the queue = delete by key  -  O(n)
    // returns the removed node, or null if the ticket is not here
    public QueueNode remove(int ticketNo) {
        if (isEmpty()) {
            return null;
        }

        QueueNode removed;

        if (front.ticketNo == ticketNo) {                 // case 1: it is the front
            removed = front;
            front = front.next;
            if (front == null) {
                rear = null;
            }
        } else {                                          // case 2: stop at the node before it
            QueueNode current = front;
            while (current.next != null && current.next.ticketNo != ticketNo) {
                current = current.next;
            }
            if (current.next == null) {
                return null;                              // not found
            }
            removed = current.next;
            current.next = removed.next;
            if (removed == rear) {                        // we removed the last node
                rear = current;
            }
        }

        removed.next = null;
        size--;
        return removed;
    }

    // Put a node back AFTER 'places' people (or at the rear if fewer)  -  O(places)
    // Used for the second chance: a patient who did not come when called
    // goes back 3 places instead of losing the turn.
    public void insertAfter(QueueNode node, int places) {
        node.next = null;

        if (isEmpty()) {
            front = node;
            rear = node;
            size++;
            return;
        }

        QueueNode current = front;
        int count = 1;
        while (count < places && current.next != null) {
            current = current.next;
            count++;
        }

        node.next = current.next;
        current.next = node;
        if (current == rear) {
            rear = node;
        }
        size++;
    }

    // Copy the queue (front to rear) into an ARRAY, for the screens  -  O(n)
    public QueueNode[] toArray() {
        QueueNode[] result = new QueueNode[size];
        int i = 0;
        QueueNode current = front;
        while (current != null) {
            result[i] = current;
            i++;
            current = current.next;
        }
        return result;
    }
}
