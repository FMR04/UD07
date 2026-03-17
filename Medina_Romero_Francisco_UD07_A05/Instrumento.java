/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD07_A05;

/**
 *
 * @author ALUMNO
 */
public abstract class Instrumento {

    protected Nota[] sonido;
    protected int tama;       
        public enum Nota {
            DO,
            RE,
            MI,
            FA,
            SOL,
            LA,
            SI,
            DOM
        }
    public Instrumento(int capacidad) {
        sonido= new Nota[capacidad];
        tama = 0;
    }
    public void add(Nota nota) {
        if (tama < sonido.length) {
            sonido[tama] = nota;
            tama++;
        } else {
            System.out.println("Acorde lleno");
        }
    }
    public abstract void interpretar();
}
