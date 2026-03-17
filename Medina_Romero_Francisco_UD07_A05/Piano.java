/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD07_A05;

/**
 *
 * @author ALUMNO
 */
public class Piano extends Instrumento {
    public Piano(int capacidad) {
        super(capacidad);
    }

    @Override
    public void interpretar() {
        System.out.print("Piano toca: ");
        for (int i = 0; i < tama; i++) {
            System.out.print(sonido[i] + " ");
        }
        System.out.println();
    }
}