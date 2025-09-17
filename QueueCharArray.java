/*
 * QueueCharArray.java
 * Fall 2025
 * Prof. Lehman
 * 
 * Thiago Fernandes
 * 
 * Description:
 * This class implements a queue using an array for storing characters.
 * The queue follows the FIFO (First-In-First-Out) principle.
 * It includes both default and alternate constructors.
 * It uses circular indexing to efficiently manage the queue.
 */

public class QueueCharArray {

    // data fields
    private char[] data;   // array to hold queue elements
    private int front;     // index of the front element
    private int back;      // index where next element will be inserted
    private int size;      // current number of elements in the queue
    private int MAX;       // max capacity of the queue

    // default constructor (default size 5)
    public QueueCharArray() {
        this(5);
    }

    // alternate constructor with user-specified max size
    public QueueCharArray(int max) {
        MAX = max;
        data = new char[MAX];
        front = 0;
        back = 0;
        size = 0;
    }

    // delete all items in queue
    public void clear() {
        front = 0;
        back = 0;
        size = 0;
    }

    // add to back of queue
    public void add(char v) {
        if (!full()) {
            data[back] = v;
            back = (back + 1) % MAX;  // wrap-around using modulo
            size++;
        }
        // silently ignore if full, per instructions
    }

    // check if queue is empty
    public boolean empty() {
        return size == 0;
    }

    // check if queue is full
    public boolean full() {
        return size == MAX;
    }

    // return element from front of queue (without removing)
    public char front() {
        if (empty()) {
            return '?';  // return '?' if empty queue as per instructions
        }
        return data[front];
    }

    // remove element from front of queue
    public boolean remove() {
        if (empty()) {
            return false;
        }
        front = (front + 1) % MAX;  // wrap-around
        size--;
        return true;
    }

    // return current number of elements in queue
    public int size() {
        return size;
    }

    /**
     * use with println to display queue
     * returns elements in order from front to back separated by spaces
     * @return String representing queue contents
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("QUEUE: ");
        for (int i = 0; i < size; i++) {
            sb.append(data[(front + i) % MAX]).append(" ");
        }
        return sb.toString().trim();
    }

} // end class
