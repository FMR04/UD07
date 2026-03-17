/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD07_A03;

/**
 *
 * @author ALUMNO
 */
public class Hora {

    protected int hora;
    protected int minuto;

    public Hora(int hora, int minuto) {
        if (hora >= 0 && hora <= 23) {
            this.hora = hora;
        } else {
            this.hora = 0;
        }

        if (minuto >= 0 && minuto <= 59) {
            this.minuto = minuto;
        } else {
            this.minuto = 0;
        }
    }

    public void inc() {
        minuto++;

        if (minuto == 60) {
            minuto = 0;
            hora++;

            if (hora == 24) {
                hora = 0;
            }
        }
    }

    public boolean setMinutos(int valor) {
        if (valor >= 0 && valor <= 59) {
            minuto = valor;
            return true;
        }
        return false;
    }

    public boolean setHora(int valor) {
        if (valor >= 0 && valor <= 23) {
            hora = valor;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        String cad;
        cad = hora + ":" + minuto;
        return cad;
    }
}

