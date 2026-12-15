package uas.siagakarhutla;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author USER MSI
 */
public class StackUndo {

    private RiwayatAksi top;
    private int size;
    private final int MAX_SIZE = 50;

    public StackUndo() {
        this.top = null;
        this.size = 0;
    }

    public void push(TitikApi titikApi, String statusSebelumnya) {
        if (isFull()) {
            return;
        }
        RiwayatAksi nodeBaru = new RiwayatAksi(titikApi, statusSebelumnya);
        nodeBaru.next = top;
        top = nodeBaru;
        size++;
    }

    public RiwayatAksi pop() {
        if (isEmpty()) {
            return null;
        }
        RiwayatAksi nodePop = top;
        top = top.next;
        size--;
        return nodePop;
    }

    public RiwayatAksi peek() {
        return top;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public boolean isFull() {
        return size >= MAX_SIZE;
    }

    public void clear() {
        top = null;
        size = 0;
    }
}
