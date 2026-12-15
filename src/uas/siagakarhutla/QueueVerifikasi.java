/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author USER MSI
 */
public class QueueVerifikasi {

    private NodeTitikApi front, rear;
    private int size;
    private final int MAX_SIZE = 100;

    public QueueVerifikasi() {
        this.front = this.rear = null;
        this.size = 0;
    }

    public void enqueue(TitikApi data) {
        if (isFull()) {
            return;
        }
        NodeTitikApi nodeBaru = new NodeTitikApi(data);
        if (rear == null) {
            front = rear = nodeBaru;
        } else {
            rear.next = nodeBaru;
            rear = nodeBaru;
        }
        size++;
    }

    public TitikApi dequeue() {
        if (isEmpty()) {
            return null;
        }
        NodeTitikApi temp = front;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        size--;
        return temp.data;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public boolean isFull() {
        return size >= MAX_SIZE;
    }

    public void clear() {
        front = rear = null;
        size = 0;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Antrean verifikasi kosong.");
            return;
        }
        NodeTitikApi current = front;
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
    }
}
