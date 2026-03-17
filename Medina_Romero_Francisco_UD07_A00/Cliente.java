/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD07_A00;

/**
 *
 * @author ALUMNO
 */
public class Cliente extends Persona {

    private double presupuesto;

    public Cliente(String nombre, int edad, double estatura, String nacionalidad, double presupuesto){
        super(nombre, edad, estatura, nacionalidad);
        this.presupuesto = presupuesto;
    }

    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("Presupuesto: " + presupuesto);
    }

    // Método propio
    public void comprar(double precio){
        presupuesto -= precio;
        System.out.println("Presupuesto restante: " + presupuesto);
    }
}
