/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author USER MSI
 */
public class PetaLahan {

    private int[][] grid; // 0 = aman, 1 = terbakar, 2 = sudah dihitung
    private int baris, kolom;
    private final double LUAS_PER_SEL_HEKTARE = 0.25;

    public PetaLahan(int baris, int kolom) {
        this.baris = baris;
        this.kolom = kolom;
        this.grid = new int[baris][kolom];
    }

    public void setTitikApi(int x, int y) {
        if (x >= 0 && x < baris && y >= 0 && y < kolom) {
            grid[x][y] = 1;
        }
    }

    // Method rekursif ke-1 untuk flood fill (P09)
    private int floodFill(int x, int y) {
        // Base case: di luar batas atau bukan area terbakar yang belum dihitung
        if (x < 0 || x >= baris || y < 0 || y >= kolom || grid[x][y] != 1) {
            return 0;
        }

        grid[x][y] = 2; // Tandai sudah dihitung
        int count = 1;

        count += floodFill(x + 1, y);
        count += floodFill(x - 1, y);
        count += floodFill(x, y + 1);
        count += floodFill(x, y - 1);

        return count;
    }

    public double hitungLuasTerbakar(int startX, int startY) {
        int totalSel = floodFill(startX, startY);
        return totalSel * LUAS_PER_SEL_HEKTARE;
    }

    // === LETAKKAN METHOD REKURSIF KE-2 DI SINI ===
    public int hitungTotalSelTerbakar() {
        return hitungSelRekursif(0, 0);
    }

    private int hitungSelRekursif(int r, int c) {
        // Base case: sudah melewati baris terakhir
        if (r >= baris) {
            return 0;
        }
        // Pindah ke baris berikutnya jika kolom sudah di ujung kanan
        if (c >= kolom) {
            return hitungSelRekursif(r + 1, 0);
        }
        int nilai = (grid[r][c] == 1 || grid[r][c] == 2) ? 1 : 0;
        return nilai + hitungSelRekursif(r, c + 1);
    }
}