/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Medina_Romero_Francisco_UD07_A03;

/**
 *
 * @author ALUMNO
 */
public class HoraExacta extends Hora {

    private int segundo;

    public HoraExacta(int hora, int minuto, int segundo) {
        super(hora, minuto);
        if (segundo >= 0 && segundo <= 59) {
            this.segundo = segundo;
        } else {
            this.segundo = 0;
        }
    }

    public boolean setSegundos(int valor) {
        if (valor >= 0 && valor <= 59) {
            segundo = valor;
            return true;
        }
        return false;
    }

    @Override
    public void inc() {
        segundo++;
        if (segundo == 60) {
            segundo = 0;
            super.inc();
        }
    }

    @Override
    public String toString() {
        String cad;
        cad = hora + ":" + minuto;
        return cad;
    }
    
     public boolean Comparacion(HoraExacta otra) {
        return this.hora == otra.hora
        && this.minuto == otra.minuto
        && this.segundo == otra.segundo;
    }
}

