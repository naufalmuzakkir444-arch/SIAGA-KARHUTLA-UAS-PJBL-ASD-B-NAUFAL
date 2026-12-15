/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author USER MSI
 */
public class LinkedListTitikApi {

    private NodeTitikApi head;

    public LinkedListTitikApi() {
        this.head = null;
    }

    public void insertDepan(TitikApi data) {
        NodeTitikApi newNode = new NodeTitikApi(data);
        newNode.next = head;
        head = newNode;
    }

    public void insertBelakang(TitikApi data) {
        NodeTitikApi newNode = new NodeTitikApi(data);
        if (head == null) {
            head = newNode;
            return;
        }
        NodeTitikApi current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    public void hapus(String id) {
        if (head == null) {
            return;
        }
        if (head.data.getId().equals(id)) {
            head = head.next;
            return;
        }
        NodeTitikApi current = head;
        while (current.next != null && !current.next.data.getId().equals(id)) {
            current = current.next;
        }
        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    public TitikApi cari(String id) {
        NodeTitikApi current = head;
        while (current != null) {
            if (current.data.getId().equals(id)) {
                return current.data;
            }
            current = current.next;
        }
        return null;
    }

    public void tampilkanSemua() {
        NodeTitikApi current = head;
        while (current != null) {
            System.out.println(current.data.toString());
            current = current.next;
        }
    }

    // === POSISI YANG BENAR (DI DALAM KURUNG KURAWAL CLASS) ===
    public NodeTitikApi getHead() {
        return head;
    }
}