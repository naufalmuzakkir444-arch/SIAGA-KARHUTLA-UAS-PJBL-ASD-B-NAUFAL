/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

import java.util.ArrayList;
import java.util.PriorityQueue;

/**
 *
 * @author USER MSI
 */
class Edge {

    int tujuan;
    int bobot; // representasi jarak atau waktu tempuh

    public Edge(int tujuan, int bobot) {
        this.tujuan = tujuan;
        this.bobot = bobot;
    }
}

class Simpul implements Comparable<Simpul> {

    int id;
    int jarak;

    public Simpul(int id, int jarak) {
        this.id = id;
        this.jarak = jarak;
    }

    @Override
    public int compareTo(Simpul s) {
        return Integer.compare(this.jarak, s.jarak);
    }
}

public class GrafLokasi {

    private int jumlahSimpul;
    private ArrayList<ArrayList<Edge>> adjList;

    public GrafLokasi(int jumlahSimpul) {
        this.jumlahSimpul = jumlahSimpul;
        adjList = new ArrayList<>(jumlahSimpul);
        for (int i = 0; i < jumlahSimpul; i++) {
            adjList.add(new ArrayList<>());
        }
    }

    public void tambahJalan(int asal, int tujuan, int bobot) {
        // Graf tak berarah (bisa bolak-balik)
        adjList.get(asal).add(new Edge(tujuan, bobot));
        adjList.get(tujuan).add(new Edge(asal, bobot));
    }

    public void bfs(int startNode) {
        boolean[] visited = new boolean[jumlahSimpul];
        int[] queue = new int[jumlahSimpul];
        int front = 0, rear = 0;

        visited[startNode] = true;
        queue[rear++] = startNode;

        System.out.print("Jangkauan BFS dari lokasi " + startNode + ": ");
        while (front < rear) {
            int u = queue[front++];
            System.out.print(u + " ");

            for (Edge edge : adjList.get(u)) {
                if (!visited[edge.tujuan]) {
                    visited[edge.tujuan] = true;
                    queue[rear++] = edge.tujuan;
                }
            }
        }
        System.out.println();
    }

    // Algoritma Dijkstra (P15)
    public void cariRuteTercepat(int startNode, int targetNode) {
        int[] jarak = new int[jumlahSimpul];
        for (int i = 0; i < jumlahSimpul; i++) {
            jarak[i] = Integer.MAX_VALUE;
        }
        jarak[startNode] = 0;

        PriorityQueue<Simpul> pq = new PriorityQueue<>();
        pq.add(new Simpul(startNode, 0));

        while (!pq.isEmpty()) {
            Simpul current = pq.poll();
            int u = current.id;

            if (current.jarak > jarak[u]) {
                continue;
            }

            for (Edge edge : adjList.get(u)) {
                int v = edge.tujuan;
                int weight = edge.bobot;

                if (jarak[u] + weight < jarak[v]) {
                    jarak[v] = jarak[u] + weight;
                    pq.add(new Simpul(v, jarak[v]));
                }
            }
        }

        if (jarak[targetNode] == Integer.MAX_VALUE) {
            System.out.println("Jalan terputus. Tidak ada rute ke lokasi tujuan.");
        } else {
            System.out.println("Rute tercepat dari lokasi " + startNode + " ke " + targetNode + " memakan waktu/jarak: " + jarak[targetNode]);
        }
    }

    // === POSISI YANG BENAR (DI DALAM KURUNG KURAWAL CLASS GrafLokasi) ===
    public int getJarakTerpendek(int startNode, int targetNode) {
        int[] jarak = new int[jumlahSimpul];
        for (int i = 0; i < jumlahSimpul; i++) {
            jarak[i] = Integer.MAX_VALUE;
        }
        jarak[startNode] = 0;

        PriorityQueue<Simpul> pq = new PriorityQueue<>();
        pq.add(new Simpul(startNode, 0));

        while (!pq.isEmpty()) {
            Simpul current = pq.poll();
            int u = current.id;
            if (current.jarak > jarak[u]) {
                continue;
            }

            for (Edge edge : adjList.get(u)) {
                int v = edge.tujuan;
                if (jarak[u] + edge.bobot < jarak[v]) {
                    jarak[v] = jarak[u] + edge.bobot;
                    pq.add(new Simpul(v, jarak[v]));
                }
            }
        }
        return jarak[targetNode];
    }

    public void cariRuteDanSumberAir(int posRegu, int lokasiApi, int[] sumberAir, String[] namaSimpul) {
        System.out.println("\n--- Rute Penanganan ---");
        System.out.print("1. Pos Regu (" + namaSimpul[posRegu] + ") -> Titik Api (" + namaSimpul[lokasiApi] + "): ");
        cariRuteTercepat(posRegu, lokasiApi);

        int airTerdekat = -1;
        int jarakMin = Integer.MAX_VALUE;
        for (int simpulAir : sumberAir) {
            int d = getJarakTerpendek(lokasiApi, simpulAir);
            if (d < jarakMin) {
                jarakMin = d;
                airTerdekat = simpulAir;
            }
        }

        if (airTerdekat != -1 && jarakMin != Integer.MAX_VALUE) {
            System.out.print("2. Titik Api (" + namaSimpul[lokasiApi] + ") -> Sumber Air Terdekat (" + namaSimpul[airTerdekat] + "): ");
            cariRuteTercepat(lokasiApi, airTerdekat);
        } else {
            System.out.println("2. Tidak ada sumber air yang terhubung.");
        }
    }
}