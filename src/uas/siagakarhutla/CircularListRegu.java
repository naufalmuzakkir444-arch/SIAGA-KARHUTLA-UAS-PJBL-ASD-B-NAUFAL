/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author USER MSI
 */
public class CircularListRegu {

    private NodeRegu tail;
    private NodeRegu currentTurn;

    public CircularListRegu() {
        this.tail = null;
        this.currentTurn = null;
    }

    public void insert(Regu data) {
        NodeRegu newNode = new NodeRegu(data);
        if (tail == null) {
            tail = newNode;
            tail.next = tail;
            currentTurn = tail;
        } else {
            newNode.next = tail.next;
            tail.next = newNode;
            tail = newNode;
        }
    }

    // === LETAKKAN METHOD hapus DI SINI ===
    public boolean hapus(String idRegu) {
        if (tail == null) {
            return false;
        }
        NodeRegu curr = tail.next;
        NodeRegu prev = tail;

        do {
            if (curr.data.toString().contains("[" + idRegu + "]")) {
                if (curr == tail && curr.next == tail) { // Hanya 1 node
                    tail = null;
                    currentTurn = null;
                } else {
                    prev.next = curr.next;
                    if (curr == tail) {
                        tail = prev;
                    }
                    if (curr == currentTurn) {
                        currentTurn = curr.next;
                    }
                }
                return true;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != tail.next);

        return false;
    }

    public Regu getGiliranBerikutnya() {
        if (currentTurn == null) {
            return null;
        }
        Regu reguBertugas = currentTurn.data;
        putarGiliran();
        return reguBertugas;
    }

    private void putarGiliran() {
        if (currentTurn != null) {
            currentTurn = currentTurn.next;
        }
    }

    public void tampilkanSemua() {
        if (tail == null) {
            System.out.println("Daftar regu kosong.");
            return;
        }
        NodeRegu curr = tail.next;
        do {
            String penanda = (curr == currentTurn) ? " <-- Giliran berikutnya" : "";
            System.out.println(curr.data.toString() + penanda);
            curr = curr.next;
        } while (curr != tail.next);
    }
}