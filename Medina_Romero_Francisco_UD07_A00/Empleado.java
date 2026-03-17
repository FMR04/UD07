/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD07_A00;

/**
 *
 * @author ALUMNO
 */
public class Empleado extends Persona {

    private double salario;

    public Empleado(String nombre, int edad, double estatura, String nacionalidad, double salario){
        super(nombre, edad, estatura, nacionalidad);
        this.salario = salario;
    }

    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("Salario: " + salario);
    }

    public void subirSalario(double aumento){
        salario += aumento;
        System.out.println("Nuevo salario: " + salario);
    }
}
