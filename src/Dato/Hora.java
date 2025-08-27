package Dato;

import Consola.Consola;

public class Hora {

    private int minutos;
    private int hora;

    public Hora() {
        minutos = 0;
        hora = 0;
    }

    public int getMinutos() {
        return minutos;
    }

    public void setMinutos(int minutos) {
        this.minutos = minutos;
    }

    public int getHora() {
        return hora;
    }

    public void setHora(int hora) {
        this.hora = hora;
    }

    public void ingresarHora() {
        ingresarMinutos();
        ingresarHoraa();
    }

    private void ingresarMinutos() {
        boolean verificar = false;
        int num = 0;
        while (!verificar) {
            System.out.println("Ingrese los minutos:");
            num = Consola.leerEntero();
            verificar = validarMinutos(num);
        }
        setMinutos(num);
    }

    private void ingresarHoraa() {
        boolean verificar = false;
        int num = 0;
        while (!verificar) {
            System.out.println("Ingrese la hora:");
            num = Consola.leerEntero();
            verificar = validarHora(num);
        }
        setHora(num);
    }

    private boolean validarMinutos(int elem) {
        while (elem < 0 || elem > 59) {
            System.out.println("Minutos erroneos!,ingrese nuevamente");
            return false;
        }
        return true;
    }

    private boolean validarHora(int elem) {
        while (elem < 0 || elem > 23) {
            System.out.println("Hora erronea!,ingrese nuevamente");
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return (hora + "-" + minutos);
    }

    public void mostrarHora() {
        System.out.println("Hora y minutos:" + toString());
    }

}
