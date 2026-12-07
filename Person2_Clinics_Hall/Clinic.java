/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 2 : Clinics + Hall Screen (Linked List + Queue + Array)          Owner: Person 2
 * File   : Clinic.java
 *
 * Clinic is one NODE in the clinics linked list.
 *
 * Every clinic has TWO queues (from PART 3):
 *    priorityQueue : elderly 65+, pregnant, disabled
 *    normalQueue   : everybody else
 * The doctor always takes from the priority queue first.
 * Inside each queue it is first come, first served (FIFO).
 *
 *   order of service:  [priority queue ...]  then  [normal queue ...]
 */
public class Clinic {

    // ----- data -----
    int id;
    String name;          // e.g. "Pediatrics"
    String doctor;        // e.g. "Dr. Mona Adel"
    int avgMinutes;       // average time of one check-up

    PatientQueue priorityQueue = new PatientQueue();
    PatientQueue normalQueue = new PatientQueue();

    int ticketCounter;    // clinic 1 tickets: 1001, 1002 ...  clinic 2: 2001, 2002 ...
    int nowCalling;       // the ticket called last (shown on the hall screen), 0 = nobody
    Patient nowPatient;   // the patient of that ticket (so the patient sees "called now")

    VisitHistory visits = new VisitHistory();   // PART 4: all the visits done in this clinic (newest first)

    // ----- pointer -----
    Clinic next;

    public Clinic(int id, String name, String doctor, int avgMinutes) {
        this.id = id;
        this.name = name;
        this.doctor = doctor;
        this.avgMinutes = avgMinutes;
        this.next = null;
    }

    // The next ticket number  -  O(1)
    public int newTicketNo() {
        ticketCounter++;
        if (ticketCounter < 1000) {
            return id * 1000 + ticketCounter;       // 1001, 1002 ... 1999  (as before)
        }
        return ticketCounter * 1000 + id;           // after 999 tickets: 1000001, 1001001 ... never another clinic's number
    }

    // The clinic number inside a ticket number  -  O(1)
    public static int clinicIdOf(int ticketNo) {
        if (ticketNo >= 1000000) {
            return ticketNo % 1000;
        }
        return ticketNo / 1000;
    }

    // Put the patient in the right queue  -  O(1)
    public QueueNode join(Patient patient) {
        int ticketNo = newTicketNo();
        if (patient.isPriority()) {
            return priorityQueue.enqueue(patient, ticketNo);
        }
        return normalQueue.enqueue(patient, ticketNo);
    }

    // The doctor takes the next patient: priority queue first  -  O(1)
    public QueueNode takeNext() {
        if (!priorityQueue.isEmpty()) {
            return priorityQueue.dequeue();
        }
        return normalQueue.dequeue();
    }

    // Position in the clinic (1 = next)  -  O(n)
    // A normal patient waits for ALL the priority patients + the normal ones before him
    public int positionOf(int ticketNo) {
        int p = priorityQueue.positionOf(ticketNo);
        if (p != -1) {
            return p;
        }
        int n = normalQueue.positionOf(ticketNo);
        if (n != -1) {
            return priorityQueue.size() + n;
        }
        return -1;
    }

    // Expected wait of a ticket in minutes  -  O(n)
    public int expectedWaitOf(int ticketNo) {
        int position = positionOf(ticketNo);
        if (position == -1) {
            return -1;
        }
        return (position - 1) * avgMinutes;
    }

    // Is this patient waiting here (in any of the two queues)?  -  O(n)
    public QueueNode findByFile(int fileNo) {
        QueueNode node = priorityQueue.findByFile(fileNo);
        if (node == null) {
            node = normalQueue.findByFile(fileNo);
        }
        return node;
    }

    // Remove a ticket from whichever queue it is in  -  O(n)
    public QueueNode remove(int ticketNo) {
        QueueNode node = priorityQueue.remove(ticketNo);
        if (node == null) {
            node = normalQueue.remove(ticketNo);
        }
        return node;
    }

    // Second chance: the patient goes back 'places' people in the order of service  -  O(places)
    //  - normal patient  : 'places' back in the normal queue
    //  - priority patient: 'places' back in the priority queue; but if fewer than 'places'
    //    priority patients are waiting, he/she goes after all of them and after the rest
    //    of the places in the normal queue (so the doctor does not call him/her again at once)
    public void giveSecondChance(QueueNode node, int places) {
        if (!node.priority) {
            normalQueue.insertAfter(node, places);
        } else if (priorityQueue.size() >= places) {
            priorityQueue.insertAfter(node, places);
        } else {
            int rest = places - priorityQueue.size();
            normalQueue.insertAfter(node, rest);
        }
    }

    public int waitingCount() {
        return priorityQueue.size() + normalQueue.size();
    }

    // How long a patient who joins NOW will wait (minutes)
    public int expectedWait() {
        return waitingCount() * avgMinutes;
    }

    // Everybody waiting, in the order of service, in ONE ARRAY  -  O(n)
    // (priority queue first, then the normal queue)
    public QueueNode[] waitingList() {
        QueueNode[] p = priorityQueue.toArray();
        QueueNode[] n = normalQueue.toArray();

        QueueNode[] all = new QueueNode[p.length + n.length];
        for (int i = 0; i < p.length; i++) {
            all[i] = p[i];
        }
        for (int i = 0; i < n.length; i++) {
            all[p.length + i] = n[i];
        }
        return all;
    }

    // The first 'count' ticket numbers, for the hall screen (ARRAY)  -  O(n)
    public int[] nextTickets(int count) {
        QueueNode[] all = waitingList();
        int size = Math.min(count, all.length);

        int[] tickets = new int[size];
        for (int i = 0; i < size; i++) {
            tickets[i] = all[i].ticketNo;
        }
        return tickets;
    }
}
