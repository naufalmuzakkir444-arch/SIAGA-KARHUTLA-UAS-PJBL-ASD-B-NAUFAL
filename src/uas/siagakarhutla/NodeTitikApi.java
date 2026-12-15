/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package uas.siagakarhutla;

/**
 *
 * @author USER MSI
 */
public class NodeTitikApi {

    TitikApi data;
    NodeTitikApi next;

    public NodeTitikApi(TitikApi data) {
        this.data = data;
        this.next = null;
    }
}
