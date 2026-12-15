/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author USER MSI
 */
public class Regu {

    private String idRegu;
    private String namaRegu;

    public Regu(String idRegu, String namaRegu) {
        this.idRegu = idRegu;
        this.namaRegu = namaRegu;
    }

    public String getNamaRegu() {
        return namaRegu;
    }

    @Override
    public String toString() {
        return "[" + idRegu + "] " + namaRegu;
    }
}
