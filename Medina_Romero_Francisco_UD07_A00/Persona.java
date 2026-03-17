/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD07_A00;

/**
 *
 * @author ALUMNO
 */
    public class Persona{
        private int edad;
        public String nombre;
        private double estatura;
        private String nacionalidad;
            public Persona(String nombre, int edad, double estatura, String nacionalidad){
                this.nombre = nombre;
                this.edad = edad;
                this.estatura = estatura;
                this.nacionalidad = nacionalidad;
            }
        
            
        public void mostrarDatos(){
            System.out.println(nombre);
            System.out.println("Edad: " + getEdad());
            System.out.println("Nacionalidad: " + getNacion());
            System.out.println("Estatura: " + getEstatura());
        }
        
            public int getEdad(){
               return edad;
           }
            public double getEstatura(){
               return estatura;
           }
            public String getNacion(){
               return nacionalidad;
           }

           public void setEdad(int edad){
               this.edad = edad;
           }

           public void setEstatura(double estatura){
               this.estatura = estatura;
           }

           public void setNacionalidad(String nacionalidad){
               this.nacionalidad = nacionalidad;
           }
    }
    
