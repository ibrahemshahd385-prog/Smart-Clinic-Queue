# Smart Clinic Queue

Data Structures course project — Java with a Swing desktop interface.

![Take a ticket screen](screenshots/2_queue.png)

## The problem

In the outpatient clinics of public hospitals:

- Patients wait for hours at the clinic door without knowing their turn or how long they will wait.
- Elderly people, pregnant women and people with disabilities stand in the same line as everyone, or the line turns into pushing and arguing.
- A patient who steps away (pharmacy, lab, X-ray) when his number is called loses his turn completely.
- The doctor does not see what happened in the patient's last visit.

## The solution

| Problem | What the program does | Data structure |
|---|---|---|
| Nobody knows their turn | A ticket with the position and the expected wait, "Where is my turn?", and a waiting hall screen | Queue + Array |
| No fair priority | Every clinic has two queues: a priority queue (65+, pregnant, disabled) and a normal queue. The doctor takes from the priority queue first | Queue |
| A missed turn is lost | First no-show: back 3 places (second chance). Second no-show: removed | Linked List (insert after) |
| The doctor has no history | Every patient has a list of visits; the last visit is shown when he is called | Linked List (insert at beginning) |
| A patient missed the call | "Recently called" on the hall screen, newest first | Stack |

Only the structures of the course are used: **Array, Linked List, Stack, Queue**.
All of them are written by hand (our own node classes); we do not use `java.util.LinkedList`, `java.util.Stack` or `java.util.Queue`.

## Team

| Part | Owner | Files | Structures | Screen |
|---|---|---|---|---|
| 1. Reception | Person 1: ________ | `Patient`, `PatientList`, `ReceptionPanel` | Linked List + Array | Reception |
| 2. Clinics | Person 2: ________ | `Clinic`, `ClinicList`, `HallScreenPanel` | Linked List + Array | Waiting hall |
| 3. Clinic queue | Person 3: ________ | `QueueNode`, `PatientQueue`, `QueuePanel` | Queue | Take a ticket |
| 4. Doctor's room | Person 4: ________ | `Visit`, `VisitHistory`, `DoctorDesk`, `DoctorPanel` | Linked List | Doctor's room |
| 5. Recent calls + main window | Person 5: ________ | `CallRecord`, `RecentCallsStack`, `Hospital`, `Theme`, `Icons`, `Refreshable`, `MainWindow` | Stack | Main window |

## How to run

You need a JDK (Java 8 or newer). No extra libraries.

**VS Code / Antigravity:** install "Extension Pack for Java", open `src/MainWindow.java`, press **Run**.

**Terminal:**

```
cd src
javac *.java
java MainWindow
```

The program starts with 3 fixed clinics, 8 sample patients and people already waiting.
In Internal Medicine, 3 normal patients came first and then 2 priority patients, so you can see the priority order right away.

## Screens

| Reception | Doctor's room | Waiting hall |
|---|---|---|
| ![](screenshots/1_reception.png) | ![](screenshots/3_doctor.png) | ![](screenshots/4_hall.png) |
