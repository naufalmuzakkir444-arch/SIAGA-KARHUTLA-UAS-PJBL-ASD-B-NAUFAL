/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author USER MSI
 */
public class RiwayatAksi {

    TitikApi titikApi;
    String statusSebelumnya;
    RiwayatAksi next;

    public RiwayatAksi(TitikApi titikApi, String statusSebelumnya) {
        this.titikApi = titikApi;
        this.statusSebelumnya = statusSebelumnya;
        this.next = null;
    }
}
