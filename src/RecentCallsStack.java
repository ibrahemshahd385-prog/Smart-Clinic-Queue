/*
 * Smart Clinic Queue - Data Structures Project
 * --------------------------------------------
 * PART 4 : Doctor's Room + Recent Calls (Linked List + Stack)           Owner: Person 4
 * File   : RecentCallsStack.java
 *
 * A STACK built with linked nodes.  LIFO = Last In, First Out.
 * Every time a doctor calls a patient (Hospital.callNext), the call is PUSHED on top.
 * The waiting hall screen shows the top of the stack = the newest calls first,
 * so a patient who missed the sound can look and see if his number was called.
 *
 *    top
 *     |
 *   [#2001 10:32] -> [#1005 10:30] -> [#1004 10:21] -> null
 *
 *   push = add at the top    O(1)
 *   pop  = remove the top    O(1)
 */
public class RecentCallsStack {

    CallRecord top;
    int size;

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }

    // push  -  O(1)
    // 1) newRecord.next = top    2) top = newRecord
    public void push(int ticketNo, String patient, String clinic, String time) {
        CallRecord newRecord = new CallRecord(ticketNo, patient, clinic, time);
        newRecord.next = top;
        top = newRecord;
        size++;
    }

    // pop  -  O(1)
    public CallRecord pop() {
        if (isEmpty()) {
            return null;
        }
        CallRecord removed = top;
        top = top.next;
        removed.next = null;
        size--;
        return removed;
    }

    // peek  -  O(1)
    public CallRecord peek() {
        return top;
    }

    // The newest 'count' calls in an ARRAY (top first)  -  O(count)
    public CallRecord[] topCalls(int count) {
        int n = Math.min(count, size);
        CallRecord[] result = new CallRecord[n];
        CallRecord current = top;
        for (int i = 0; i < n; i++) {
            result[i] = current;
            current = current.next;
        }
        return result;
    }
}
