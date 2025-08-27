package Dato;

import Consola.Consola;

public class Fecha {

    private int dia;
    private int mes;
    private int año;

    public Fecha() {
        dia = 0;
        mes = 0;
        año = 0;
    }

    public int getMes() {
        return mes;
    }

    public void setMes(int mes) {
        this.mes = mes;
    }

    public int getAño() {
        return año;
    }

    public int getDia() {
        return dia;
    }

    public void setDia(int dia) {
        this.dia = dia;
    }

    public void setAño(int año) {
        this.año = año;
    }

    public void ingresarFecha() {
        ingresarDia();
        ingresarMes();
        ingresarAño();
    }

    private void ingresarMes() {
        boolean verificar = false;
        int num = 0;
        while (!verificar) {
            System.out.println("Ingrese el numero de mes:");
            num = Consola.leerEntero();
            verificar = validarMes(num);
        }
        setMes(num);
    }

    private void ingresarAño() {
        boolean verificar = false;
        int num = 0;
        while (!verificar) {
            System.out.println("Ingrese el numero de año:");
            num = Consola.leerEntero();
            verificar = validarAño(num);
        }
        setAño(num);
    }

    private void ingresarDia() {
        boolean verificar = false;
        int num = 0;
        while (!verificar) {
            System.out.println("Ingrese el numero de dia:");
            num=Consola.leerEntero();
            verificar = validarDia(num);
        }
        setDia(num);
    }

    private boolean validarMes(int elem) {
        while (elem > 12 || elem < 1) {
            System.out.println("Mes erroneo!, ingrese nuevamente:");
            return false;
        }
        return true;
    }

    private boolean validarAño(int elem) {
        while (elem < 1) {
            System.out.println("Año erroneo!, ingrese nuevamente:");
            return false;
        }
        return true;
    }

    private boolean validarDia(int elem) {
        while (elem < 1 || elem > 31) {
            System.out.println("Dia erroneo!, ingrese nuevamente:");
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return (dia + "-" + mes + "-" + año);
    }

    public void mostrarfecha() {
        System.out.println("Dia-Mes-Año" + toString());
    }
}
