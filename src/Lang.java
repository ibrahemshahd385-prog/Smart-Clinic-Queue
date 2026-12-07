/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * EXTRA  : Design + Arabic / English (not one of the 5 data-structure parts)
 * File   : Lang.java
 *
 * The program speaks two languages: English and Arabic.
 *
 * All the sentences are kept in ONE 2D ARRAY:
 *     WORDS[i][0] = the English sentence
 *     WORDS[i][1] = the same sentence in Arabic
 * tr("Login") does a LINEAR SEARCH for "Login" in column 0 and returns
 * column 1 of the same row when the program is in Arabic.
 * If a sentence is not in the array (a patient's name, for example)
 * it is shown as it is.
 *
 * The Arabic letters are written as unicode codes (backslash, u, 4 digits), so this file is plain
 * English characters and compiles on every computer.
 */
import java.awt.ComponentOrientation;

public class Lang {

    static boolean arabic = false;      // false = English, true = Arabic

    // {English, Arabic}
    static final String[][] WORDS = {
        {"Smart Clinic Queue",
         "\u0637\u0627\u0628\u0648\u0631 \u0627\u0644\u0639\u064a\u0627\u062f\u0627\u062a \u0627\u0644\u0630\u0643\u064a"},
        {"Smart Clinic",
         "\u0627\u0644\u0639\u064a\u0627\u062f\u0629 \u0627\u0644\u0630\u0643\u064a\u0629"},
        {"Queue system",
         "\u0646\u0638\u0627\u0645 \u0625\u062f\u0627\u0631\u0629 \u0627\u0644\u062f\u0648\u0631"},
        {"Reception",
         "\u0627\u0644\u0627\u0633\u062a\u0642\u0628\u0627\u0644"},
        {"Take a ticket",
         "\u062d\u062c\u0632 \u062a\u0630\u0643\u0631\u0629"},
        {"Doctor's room",
         "\u063a\u0631\u0641\u0629 \u0627\u0644\u0643\u0634\u0641"},
        {"My turn",
         "\u062f\u0648\u0631\u064a"},
        {"Waiting hall",
         "\u0635\u0627\u0644\u0629 \u0627\u0644\u0627\u0646\u062a\u0638\u0627\u0631"},
        {"Log out",
         "\u062a\u0633\u062c\u064a\u0644 \u0627\u0644\u062e\u0631\u0648\u062c"},
        {"Dark",
         "\u062f\u0627\u0643\u0646"},
        {"Light",
         "\u0641\u0627\u062a\u062d"},
        {"Finish with the patient in the room first.",
         "\u0623\u0646\u0647\u0650 \u0627\u0644\u0643\u0634\u0641 \u0645\u0639 \u0627\u0644\u0645\u0631\u064a\u0636 \u0627\u0644\u0645\u0648\u062c\u0648\u062f \u0641\u064a \u0627\u0644\u063a\u0631\u0641\u0629 \u0623\u0648\u0644\u0627\u064b."},
        {"Doctor",
         "\u0637\u0628\u064a\u0628"},
        {"Patient",
         "\u0645\u0631\u064a\u0636"},
        {"Patient  -  File {0}",
         "\u0645\u0631\u064a\u0636  -  \u0645\u0644\u0641 {0}"},
        {"Reception desk",
         "\u0645\u0643\u062a\u0628 \u0627\u0644\u0627\u0633\u062a\u0642\u0628\u0627\u0644"},
        {"Welcome",
         "\u0623\u0647\u0644\u0627\u064b \u0628\u0643"},
        {"Sign in to continue",
         "\u0633\u062c\u0651\u0644 \u0627\u0644\u062f\u062e\u0648\u0644 \u0644\u0644\u0645\u062a\u0627\u0628\u0639\u0629"},
        {"I am a",
         "\u0627\u0644\u062f\u062e\u0648\u0644 \u0643\u0640"},
        {"File number",
         "\u0631\u0642\u0645 \u0627\u0644\u0645\u0644\u0641"},
        {"Staff ID",
         "\u0631\u0642\u0645 \u0627\u0644\u0645\u0648\u0638\u0641"},
        {"Password",
         "\u0643\u0644\u0645\u0629 \u0627\u0644\u0645\u0631\u0648\u0631"},
        {"Last 4 digits of your phone",
         "\u0622\u062e\u0631 4 \u0623\u0631\u0642\u0627\u0645 \u0645\u0646 \u0631\u0642\u0645 \u0647\u0627\u062a\u0641\u0643"},
        {"Forgot your password?",
         "\u0646\u0633\u064a\u062a \u0643\u0644\u0645\u0629 \u0627\u0644\u0645\u0631\u0648\u0631\u061f"},
        {"Login",
         "\u062a\u0633\u062c\u064a\u0644 \u0627\u0644\u062f\u062e\u0648\u0644"},
        {"Your password is the last 4 digits of your phone.",
         "\u0643\u0644\u0645\u0629 \u0627\u0644\u0645\u0631\u0648\u0631 \u0647\u064a \u0622\u062e\u0631 4 \u0623\u0631\u0642\u0627\u0645 \u0645\u0646 \u0631\u0642\u0645 \u0647\u0627\u062a\u0641\u0643."},
        {"Please ask the hospital IT office.",
         "\u0628\u0631\u062c\u0627\u0621 \u0627\u0644\u0631\u062c\u0648\u0639 \u0644\u0642\u0633\u0645 \u062a\u0643\u0646\u0648\u0644\u0648\u062c\u064a\u0627 \u0627\u0644\u0645\u0639\u0644\u0648\u0645\u0627\u062a \u0628\u0627\u0644\u0645\u0633\u062a\u0634\u0641\u0649."},
        {"Write your ID and password.",
         "\u0627\u0643\u062a\u0628 \u0627\u0644\u0631\u0642\u0645 \u0648\u0643\u0644\u0645\u0629 \u0627\u0644\u0645\u0631\u0648\u0631."},
        {"Wrong file number or password.",
         "\u0631\u0642\u0645 \u0627\u0644\u0645\u0644\u0641 \u0623\u0648 \u0643\u0644\u0645\u0629 \u0627\u0644\u0645\u0631\u0648\u0631 \u063a\u064a\u0631 \u0635\u062d\u064a\u062d."},
        {"Wrong ID or password.",
         "\u0627\u0644\u0631\u0642\u0645 \u0623\u0648 \u0643\u0644\u0645\u0629 \u0627\u0644\u0645\u0631\u0648\u0631 \u063a\u064a\u0631 \u0635\u062d\u064a\u062d."},
        {"Register a patient once. The same file number is used on every visit.",
         "\u0633\u062c\u0651\u0644 \u0627\u0644\u0645\u0631\u064a\u0636 \u0645\u0631\u0629 \u0648\u0627\u062d\u062f\u0629\u060c \u0648\u0646\u0641\u0633 \u0631\u0642\u0645 \u0627\u0644\u0645\u0644\u0641 \u064a\u064f\u0633\u062a\u062e\u062f\u0645 \u0641\u064a \u0643\u0644 \u0632\u064a\u0627\u0631\u0629."},
        {"New patient",
         "\u0645\u0631\u064a\u0636 \u062c\u062f\u064a\u062f"},
        {"Full name",
         "\u0627\u0644\u0627\u0633\u0645 \u0628\u0627\u0644\u0643\u0627\u0645\u0644"},
        {"Age",
         "\u0627\u0644\u0633\u0646"},
        {"Phone",
         "\u0631\u0642\u0645 \u0627\u0644\u0647\u0627\u062a\u0641"},
        {"e.g. Reda Gamal",
         "\u0645\u062b\u0627\u0644: \u0631\u0636\u0627 \u062c\u0645\u0627\u0644"},
        {"e.g. 45",
         "\u0645\u062b\u0627\u0644: 45"},
        {"11 digits",
         "11 \u0631\u0642\u0645\u064b\u0627"},
        {"Pregnant or a person with a disability",
         "\u062d\u0627\u0645\u0644 \u0623\u0648 \u0645\u0646 \u0630\u0648\u064a \u0627\u0644\u0625\u0639\u0627\u0642\u0629"},
        {"Register patient",
         "\u062a\u0633\u062c\u064a\u0644 \u0627\u0644\u0645\u0631\u064a\u0636"},
        {"Patients",
         "\u0627\u0644\u0645\u0631\u0636\u0649"},
        {"{0} patients",
         "{0} \u0645\u0631\u064a\u0636"},
        {"Search by name...",
         "\u0627\u0628\u062d\u062b \u0628\u0627\u0644\u0627\u0633\u0645..."},
        {"File #",
         "\u0627\u0644\u0645\u0644\u0641"},
        {"Name",
         "\u0627\u0644\u0627\u0633\u0645"},
        {"Category",
         "\u0627\u0644\u0641\u0626\u0629"},
        {"Please write the patient's name.",
         "\u0627\u0643\u062a\u0628 \u0627\u0633\u0645 \u0627\u0644\u0645\u0631\u064a\u0636."},
        {"Age must be a number from 0 to 120.",
         "\u0627\u0644\u0633\u0646 \u064a\u062c\u0628 \u0623\u0646 \u064a\u0643\u0648\u0646 \u0631\u0642\u0645\u064b\u0627 \u0645\u0646 0 \u0625\u0644\u0649 120."},
        {"Phone must be 11 digits.",
         "\u0631\u0642\u0645 \u0627\u0644\u0647\u0627\u062a\u0641 \u064a\u062c\u0628 \u0623\u0646 \u064a\u0643\u0648\u0646 11 \u0631\u0642\u0645\u064b\u0627."},
        {"Registered - file number <b>{0}</b><br>Login password: <b>{1}</b> (last 4 digits of the phone)",
         "\u062a\u0645 \u0627\u0644\u062a\u0633\u062c\u064a\u0644 - \u0631\u0642\u0645 \u0627\u0644\u0645\u0644\u0641 <b>{0}</b><br>\u0643\u0644\u0645\u0629 \u0645\u0631\u0648\u0631 \u0627\u0644\u062f\u062e\u0648\u0644: <b>{1}</b> (\u0622\u062e\u0631 4 \u0623\u0631\u0642\u0627\u0645 \u0645\u0646 \u0627\u0644\u0647\u0627\u062a\u0641)"},
        {"Elderly 65+",
         "\u0643\u0628\u0627\u0631 \u0627\u0644\u0633\u0646"},
        {"Pregnant / Disabled",
         "\u062d\u0627\u0645\u0644 / \u0630\u0648\u064a \u0625\u0639\u0627\u0642\u0629"},
        {"Normal",
         "\u0639\u0627\u062f\u064a"},
        {"Priority",
         "\u0623\u0648\u0644\u0648\u064a\u0629"},
        {"Priority (2nd chance)",
         "\u0623\u0648\u0644\u0648\u064a\u0629 (\u0641\u0631\u0635\u0629 \u062b\u0627\u0646\u064a\u0629)"},
        {"Normal (2nd chance)",
         "\u0639\u0627\u062f\u064a (\u0641\u0631\u0635\u0629 \u062b\u0627\u0646\u064a\u0629)"},
        {"Priority patients (65+, pregnant, disabled) go first. Then first come, first served.",
         "\u0627\u0644\u0623\u0648\u0644\u0648\u064a\u0629 \u0644\u0643\u0628\u0627\u0631 \u0627\u0644\u0633\u0646 (65 \u0633\u0646\u0629 \u0641\u0623\u0643\u062b\u0631) \u0648\u0627\u0644\u062d\u0648\u0627\u0645\u0644 \u0648\u0630\u0648\u064a \u0627\u0644\u0625\u0639\u0627\u0642\u0629\u060c \u062b\u0645 \u0628\u0627\u0644\u062a\u0631\u062a\u064a\u0628 \u062d\u0633\u0628 \u0627\u0644\u062d\u0636\u0648\u0631."},
        {"New ticket",
         "\u062a\u0630\u0643\u0631\u0629 \u062c\u062f\u064a\u062f\u0629"},
        {"Clinic",
         "\u0627\u0644\u0639\u064a\u0627\u062f\u0629"},
        {"e.g. 9",
         "\u0645\u062b\u0627\u0644: 9"},
        {"Get ticket",
         "\u0625\u0635\u062f\u0627\u0631 \u0627\u0644\u062a\u0630\u0643\u0631\u0629"},
        {"Queue",
         "\u0627\u0644\u0637\u0627\u0628\u0648\u0631"},
        {"Ticket",
         "\u0627\u0644\u062a\u0630\u0643\u0631\u0629"},
        {"Where is my turn?",
         "\u0623\u064a\u0646 \u062f\u0648\u0631\u064a\u061f"},
        {"Ticket #",
         "\u0631\u0642\u0645 \u0627\u0644\u062a\u0630\u0643\u0631\u0629"},
        {"Check",
         "\u0627\u0633\u062a\u0639\u0644\u0627\u0645"},
        {"Leave queue",
         "\u0627\u0644\u062e\u0631\u0648\u062c \u0645\u0646 \u0627\u0644\u0637\u0627\u0628\u0648\u0631"},
        {"No patient with this file number.",
         "\u0644\u0627 \u064a\u0648\u062c\u062f \u0645\u0631\u064a\u0636 \u0628\u0647\u0630\u0627 \u0627\u0644\u0631\u0642\u0645."},
        {"Choose a clinic.",
         "\u0627\u062e\u062a\u0631 \u0627\u0644\u0639\u064a\u0627\u062f\u0629."},
        {"{0} already has ticket #{1} here.",
         "\u0644\u062f\u0649 {0} \u062a\u0630\u0643\u0631\u0629 \u0641\u064a \u0647\u0630\u0647 \u0627\u0644\u0639\u064a\u0627\u062f\u0629 \u0628\u0627\u0644\u0641\u0639\u0644: #{1}"},
        {"You are next",
         "\u0623\u0646\u062a \u0627\u0644\u062a\u0627\u0644\u064a"},
        {"~{0} min",
         "~{0} \u062f\u0642\u064a\u0642\u0629"},
        {"Ticket #{0} is ready.",
         "\u0627\u0644\u062a\u0630\u0643\u0631\u0629 #{0} \u062c\u0627\u0647\u0632\u0629."},
        {"Your number is being called NOW.",
         "\u064a\u062a\u0645 \u0627\u0644\u0646\u062f\u0627\u0621 \u0639\u0644\u0649 \u0631\u0642\u0645\u0643 \u0627\u0644\u0622\u0646."},
        {"This ticket is not waiting.",
         "\u0647\u0630\u0647 \u0627\u0644\u062a\u0630\u0643\u0631\u0629 \u0644\u064a\u0633\u062a \u0641\u064a \u0627\u0644\u0627\u0646\u062a\u0638\u0627\u0631."},
        {"You are next in {0}.",
         "\u0623\u0646\u062a \u0627\u0644\u062a\u0627\u0644\u064a \u0641\u064a \u0639\u064a\u0627\u062f\u0629 {0}."},
        {"{0} before you - about {1} min.",
         "\u0642\u0628\u0644\u0643 {0} - \u062d\u0648\u0627\u0644\u064a {1} \u062f\u0642\u064a\u0642\u0629."},
        {"{0} left the queue.",
         "\u062e\u0631\u062c {0} \u0645\u0646 \u0627\u0644\u0637\u0627\u0628\u0648\u0631."},
        {"YOUR TICKET",
         "\u062a\u0630\u0643\u0631\u062a\u0643"},
        {"No ticket yet",
         "\u0644\u0627 \u062a\u0648\u062c\u062f \u062a\u0630\u0643\u0631\u0629 \u0628\u0639\u062f"},
        {"POSITION",
         "\u0627\u0644\u062a\u0631\u062a\u064a\u0628"},
        {"EXPECTED WAIT",
         "\u0627\u0644\u0627\u0646\u062a\u0638\u0627\u0631 \u0627\u0644\u0645\u062a\u0648\u0642\u0639"},
        {"Call the next patient, see the last visit, save today's visit.",
         "\u0646\u0627\u062f\u0650 \u0639\u0644\u0649 \u0627\u0644\u0645\u0631\u064a\u0636 \u0627\u0644\u062a\u0627\u0644\u064a\u060c \u0631\u0627\u062c\u0639 \u0622\u062e\u0631 \u0632\u064a\u0627\u0631\u0629\u060c \u0648\u0627\u062d\u0641\u0638 \u0632\u064a\u0627\u0631\u0629 \u0627\u0644\u064a\u0648\u0645."},
        {"{0} waiting",
         "\u0641\u064a \u0627\u0644\u0627\u0646\u062a\u0638\u0627\u0631: {0}"},
        {"Call next patient",
         "\u0646\u062f\u0627\u0621 \u0627\u0644\u0645\u0631\u064a\u0636 \u0627\u0644\u062a\u0627\u0644\u064a"},
        {"Nobody in the room",
         "\u0644\u0627 \u064a\u0648\u062c\u062f \u0645\u0631\u064a\u0636 \u0641\u064a \u0627\u0644\u063a\u0631\u0641\u0629"},
        {"Press \"Call next patient\" to start.",
         "\u0627\u0636\u063a\u0637 \"\u0646\u062f\u0627\u0621 \u0627\u0644\u0645\u0631\u064a\u0636 \u0627\u0644\u062a\u0627\u0644\u064a\" \u0644\u0644\u0628\u062f\u0621."},
        {"LAST VISIT",
         "\u0622\u062e\u0631 \u0632\u064a\u0627\u0631\u0629"},
        {"Doctor's note (optional)",
         "\u0645\u0644\u0627\u062d\u0638\u0629 \u0627\u0644\u0637\u0628\u064a\u0628 (\u0627\u062e\u062a\u064a\u0627\u0631\u064a)"},
        {"Came - save visit",
         "\u062d\u0636\u0631 - \u062d\u0641\u0638 \u0627\u0644\u0632\u064a\u0627\u0631\u0629"},
        {"Didn't come",
         "\u0644\u0645 \u064a\u062d\u0636\u0631"},
        {"Visit history",
         "\u0633\u062c\u0644 \u0627\u0644\u0632\u064a\u0627\u0631\u0627\u062a"},
        {"Date",
         "\u0627\u0644\u062a\u0627\u0631\u064a\u062e"},
        {"Note",
         "\u0627\u0644\u0645\u0644\u0627\u062d\u0638\u0629"},
        {"Nobody is waiting.",
         "\u0644\u0627 \u064a\u0648\u062c\u062f \u0623\u062d\u062f \u0641\u064a \u0627\u0644\u0627\u0646\u062a\u0638\u0627\u0631."},
        {"Age {0}",
         "\u0627\u0644\u0633\u0646 {0}"},
        {"File {0}",
         "\u0645\u0644\u0641 {0}"},
        {"First visit - no history yet.",
         "\u0623\u0648\u0644 \u0632\u064a\u0627\u0631\u0629 - \u0644\u0627 \u064a\u0648\u062c\u062f \u0633\u062c\u0644 \u0633\u0627\u0628\u0642."},
        {"Visit saved.",
         "\u062a\u0645 \u062d\u0641\u0638 \u0627\u0644\u0632\u064a\u0627\u0631\u0629."},
        {"{0} goes back 3 places (2nd chance).",
         "\u0631\u062c\u0639 {0} 3 \u0623\u0645\u0627\u0643\u0646 \u0644\u0644\u062e\u0644\u0641 (\u0641\u0631\u0635\u0629 \u062b\u0627\u0646\u064a\u0629)."},
        {"{0} missed twice: removed.",
         "\u062a\u0645 \u062d\u0630\u0641 {0} \u0644\u0623\u0646\u0647 \u0644\u0645 \u064a\u062d\u0636\u0631 \u0645\u0631\u062a\u064a\u0646."},
        {"{0}  -  {1} visit(s)",
         "\u0639\u064a\u0627\u062f\u0629 {0}  -  \u0639\u062f\u062f \u0627\u0644\u0632\u064a\u0627\u0631\u0627\u062a: {1}"},
        {"Time",
         "\u0627\u0644\u0648\u0642\u062a"},
        {"No notes",
         "\u0628\u062f\u0648\u0646 \u0645\u0644\u0627\u062d\u0638\u0627\u062a"},
        {"Hello, {0}",
         "\u0623\u0647\u0644\u0627\u064b\u060c {0}"},
        {"File number {0}  -  {1}",
         "\u0631\u0642\u0645 \u0627\u0644\u0645\u0644\u0641 {0}  -  {1}"},
        {"My tickets",
         "\u062a\u0630\u0627\u0643\u0631\u064a"},
        {"Position",
         "\u0627\u0644\u062a\u0631\u062a\u064a\u0628"},
        {"Expected wait",
         "\u0627\u0644\u0627\u0646\u062a\u0638\u0627\u0631 \u0627\u0644\u0645\u062a\u0648\u0642\u0639"},
        {"Leave selected queue",
         "\u0627\u0644\u062e\u0631\u0648\u062c \u0645\u0646 \u0627\u0644\u0637\u0627\u0628\u0648\u0631 \u0627\u0644\u0645\u062d\u062f\u062f"},
        {"My visits",
         "\u0632\u064a\u0627\u0631\u0627\u062a\u064a"},
        {"Called now",
         "\u064a\u064f\u0646\u0627\u062f\u0649 \u0639\u0644\u064a\u0643 \u0627\u0644\u0622\u0646"},
        {"Go in now",
         "\u0627\u062f\u062e\u0644 \u0627\u0644\u0622\u0646"},
        {"Next",
         "\u0627\u0644\u062a\u0627\u0644\u064a"},
        {"You have no tickets now. Ask the reception for a ticket.",
         "\u0644\u064a\u0633 \u0644\u062f\u064a\u0643 \u062a\u0630\u0627\u0643\u0631 \u0627\u0644\u0622\u0646. \u0627\u0637\u0644\u0628 \u062a\u0630\u0643\u0631\u0629 \u0645\u0646 \u0627\u0644\u0627\u0633\u062a\u0642\u0628\u0627\u0644."},
        {"Select a ticket first.",
         "\u0627\u062e\u062a\u0631 \u062a\u0630\u0643\u0631\u0629 \u0623\u0648\u0644\u0627\u064b."},
        {"This ticket is not waiting anymore.",
         "\u0647\u0630\u0647 \u0627\u0644\u062a\u0630\u0643\u0631\u0629 \u0644\u0645 \u062a\u0639\u062f \u0641\u064a \u0627\u0644\u0627\u0646\u062a\u0638\u0627\u0631."},
        {"You left the queue (ticket #{0}).",
         "\u062e\u0631\u062c\u062a \u0645\u0646 \u0627\u0644\u0637\u0627\u0628\u0648\u0631 (\u062a\u0630\u0643\u0631\u0629 #{0})."},
        {"Please watch your ticket number",
         "\u0645\u0646 \u0641\u0636\u0644\u0643 \u062a\u0627\u0628\u0639 \u0631\u0642\u0645 \u062a\u0630\u0643\u0631\u062a\u0643 \u0639\u0644\u0649 \u0627\u0644\u0634\u0627\u0634\u0629"},
        {"NOW",
         "\u0627\u0644\u0622\u0646"},
        {"NEXT",
         "\u0627\u0644\u062a\u0627\u0644\u064a"},
        {"nobody waiting",
         "\u0644\u0627 \u0623\u062d\u062f \u0641\u064a \u0627\u0644\u0627\u0646\u062a\u0638\u0627\u0631"},
        {"Recently called",
         "\u0622\u062e\u0631 \u0627\u0644\u0646\u062f\u0627\u0621\u0627\u062a"},
        {"No calls yet",
         "\u0644\u0627 \u062a\u0648\u062c\u062f \u0646\u062f\u0627\u0621\u0627\u062a \u0628\u0639\u062f"},
        {"Internal Medicine",
         "\u0627\u0644\u0628\u0627\u0637\u0646\u0629"},
        {"Pediatrics",
         "\u0627\u0644\u0623\u0637\u0641\u0627\u0644"},
        {"Orthopedics",
         "\u0627\u0644\u0639\u0638\u0627\u0645"},
        {"Dr. Ahmed Samir",
         "\u062f. \u0623\u062d\u0645\u062f \u0633\u0645\u064a\u0631"},
        {"Dr. Mona Adel",
         "\u062f. \u0645\u0646\u0649 \u0639\u0627\u062f\u0644"},
        {"Dr. Karim Fathy",
         "\u062f. \u0643\u0631\u064a\u0645 \u0641\u062a\u062d\u064a"},
        {"High blood pressure - follow up after 1 month",
         "\u0636\u063a\u0637 \u062f\u0645 \u0645\u0631\u062a\u0641\u0639 - \u0645\u062a\u0627\u0628\u0639\u0629 \u0628\u0639\u062f \u0634\u0647\u0631"},
        {"Knee pain - physiotherapy for 2 weeks",
         "\u0623\u0644\u0645 \u0641\u064a \u0627\u0644\u0631\u0643\u0628\u0629 - \u0639\u0644\u0627\u062c \u0637\u0628\u064a\u0639\u064a \u0644\u0645\u062f\u0629 \u0623\u0633\u0628\u0648\u0639\u064a\u0646"},
    };

    // Translate one sentence (linear search in the array)  -  O(n)
    static String tr(String english) {
        if (!arabic || english == null) {
            return english;
        }
        for (int i = 0; i < WORDS.length; i++) {
            if (WORDS[i][0].equals(english)) {
                return WORDS[i][1];
            }
        }
        if (System.getProperty("lang.debug") != null && english.matches(".*[A-Za-z].*")) {
            System.out.println("NOT TRANSLATED: " + english);
        }
        return english;
    }

    // Translate a sentence with blanks: f("Age {0}", 35)  ->  "Age 35"
    static String f(String english, Object... values) {
        String s = tr(english);
        for (int i = 0; i < values.length; i++) {
            s = s.replace("{" + i + "}", String.valueOf(values[i]));
        }
        return s;
    }

    // HTML text (bold, new lines). In Arabic the lines start from the right.
    static String html(String body) {
        return arabic ? "<html><div align=right>" + body + "</div></html>" : "<html>" + body + "</html>";
    }

    // The doctor's note, or "No notes" when the doctor did not write one
    static String note(String note) {
        return (note == null || note.trim().isEmpty()) ? tr("No notes") : tr(note);
    }

    // The name of the OTHER language, for the language button
    static String otherLanguage() {
        return arabic ? "English" : "\u0627\u0644\u0639\u0631\u0628\u064a\u0629";
    }

    // Arabic is written from right to left
    static ComponentOrientation orientation() {
        return arabic ? ComponentOrientation.RIGHT_TO_LEFT : ComponentOrientation.LEFT_TO_RIGHT;
    }
}
