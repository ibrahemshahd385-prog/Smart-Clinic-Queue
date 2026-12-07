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
| The doctor has no history | Every patient has a list of visits; the last visit is shown when he is called. Every clinic also keeps its own list of visits, so the doctor sees all the patients he saw, newest first | Linked List (insert at beginning) |
| A patient missed the call | "Recently called" on the hall screen, newest first | Stack |
| Everyone sees only what is theirs | A login screen: patient, reception or doctor, each with their own screens | Linked List (search) |
| Arabic and English users | Every screen in Arabic (right to left) or English, light or dark | 2D Array (search) |

Only the structures of the course are used: **Array, Linked List, Stack, Queue**.
All of them are written by hand (our own node classes); we do not use `java.util.LinkedList`, `java.util.Stack` or `java.util.Queue`.

## Team

| Folder | Owner | Files | Structures | Screen |
|---|---|---|---|---|
| `Person1_Patients_Reception` | Person 1: ________ | `Patient`, `PatientList`, `ReceptionPanel` | Linked List + Array | Reception |
| `Person2_Clinics_Hall` | Person 2: ________ | `Clinic`, `ClinicList`, `HallScreenPanel` | Linked List + 2 Queues + Array | Waiting hall |
| `Person3_Queue` | Person 3: ________ | `QueueNode`, `PatientQueue`, `QueuePanel`, `PatientPanel` | Queue | Take a ticket, My turn |
| `Person4_Doctor_RecentCalls` | Person 4: ________ | `Visit`, `VisitHistory`, `DoctorDesk`, `DoctorPanel`, `CallRecord`, `RecentCallsStack` | Linked List + Stack | Doctor's room, Recently called |
| `Person5_Login_Accounts_MainWindow` | Person 5: ________ | `Account`, `AccountList`, `LoginPanel`, `Hospital`, `MainWindow`, `Refreshable` | Linked List + Array | Login, side menu |
| `Extra_Design_Languages` | not one of the 5 parts | `Lang`, `Theme`, `Icons` | 2D Array | Arabic / English, Dark / Light |

All the classes are in the default package, so the 6 folders are compiled together as one program.

## How to run

You need a JDK (Java 8 or newer). No extra libraries.

**Windows:** double-click `run.bat` (it compiles the 6 folders together and starts the program).

**VS Code / Antigravity:** install "Extension Pack for Java", open the **whole project folder** (the one with `run.bat`), open `Person5_Login_Accounts_MainWindow/MainWindow.java`, press **Run**. The file `.vscode/settings.json` tells VS Code that the 6 folders are source folders.

**Terminal (any system):**

```
javac -d out Person1_Patients_Reception/*.java Person2_Clinics_Hall/*.java Person3_Queue/*.java Person4_Doctor_RecentCalls/*.java Person5_Login_Accounts_MainWindow/*.java Extra_Design_Languages/*.java
java -cp out MainWindow
```

The program starts with the login screen, 3 fixed clinics, 8 sample patients and people already waiting.

- **Dark / Light** and **العربية / English**: the two buttons at the top of the login screen, or at the bottom of the side menu after login. Switching keeps the data and the logged-in user (and the patient in the doctor's room).
- The doctor's note is **optional**: "Came - save visit" works with an empty note (the history shows "No notes").
- After registering a patient, the reception sees the file number **and** the login password (last 4 digits of the phone).

## Demo accounts

| Role | ID | Password | Screens |
|---|---|---|---|
| Patient | file number `1` to `8` | last 4 digits of the phone: `0001` to `0008` (file 1 = `0001`, file 2 = `0002` ...) | My turn, Waiting hall (only the clinics of his/her tickets) |
| Reception | `100` | `1234` | Reception, Take a ticket, Waiting hall |
| Doctor | `201` Internal Medicine / `202` Pediatrics / `203` Orthopedics | `1234` | Doctor's room (own clinic only) |

In Internal Medicine, 3 normal patients came first and then 2 priority patients, so you can see the priority order right away.

## Screens

| Login | Doctor's room |
|---|---|
| ![](screenshots/0_login.png) | ![](screenshots/3_doctor.png) |

| My turn (patient) | Waiting hall |
|---|---|
| ![](screenshots/5_my_turn.png) | ![](screenshots/4_hall.png) |

| Arabic + dark | Arabic |
|---|---|
| ![](screenshots/6_login_arabic_dark.png) | ![](screenshots/7_reception_arabic.png) |
