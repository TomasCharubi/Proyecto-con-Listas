package Dato;

import Consola.Consola;

public class Curso {

    private int codigo;
    private String titulo;
    private int costo;
    private int cant_mes;
    private Hora hora;
    private Fecha fecha;

    public Curso() {
        codigo = 0;
        titulo = "";
        costo = 0;
        cant_mes = 0;
        hora = new Hora();
        fecha = new Fecha();
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getCosto() {
        return costo;
    }

    public void setCosto(int costo) {
        this.costo = costo;
    }

    public int getCant_mes() {
        return cant_mes;
    }

    public void setCant_mes(int cant_mes) {
        this.cant_mes = cant_mes;
    }

    public Hora getHora() {
        return hora;
    }

    public void setHora(Hora hora) {
        this.hora = hora;
    }

    public Fecha getFecha() {
        return fecha;
    }

    public void setFecha(Fecha fecha) {
        this.fecha = fecha;
    }

    private boolean validarTexto(String elem) {
        while ("".equals(elem)) {
            System.out.println("Error texto nulo, ingrese nuevamente:");
            return false;
        }
        return true;
    }

    private boolean validarEntero(int elem) {
        while (elem < 0) {
            System.out.println("Codigo erroneo.");
            return false;
        }
        return true;
    }

    private void ingresarCodigo() {
        boolean verificar = false;
        int num = 0;
        while (!verificar) {
            System.out.println("Ingrese el codigo:");
            num = Consola.leerEntero();
            verificar = validarEntero(num);
        }
        setCodigo(num);
    }

    private void ingresarCosto() {
        boolean verificar = false;
        int num = 0;
        while (!verificar) {
            System.out.println("Ingrese el costo:");
            num = Consola.leerEntero();
            verificar = validarEntero(num);
        }
        setCosto(num);
    }

    private void ingresarCantmes() {
        boolean verificar = false;
        int num = 0;
        while (!verificar) {
            System.out.println("Ingrese la cantidad de meses:");
            num = Consola.leerEntero();
            verificar = validarEntero(num);
        }
        setCant_mes(num);
    }

    private void ingresarTitulo() {
        boolean verificar = false;
        String n = "";
        while (!verificar) {
            System.out.println("Ingrese el titulo:");
            n = Consola.leerString();
            verificar = validarTexto(n);
        }
        setTitulo(n);
    }

    public void ingresarDato() {
        ingresarTitulo();
        ingresarCodigo();
        ingresarCosto();
        ingresarCantmes();
        hora.ingresarHora();
        fecha.ingresarFecha();
    }

    public void ingresarDato(int elem) {
        ingresarCodigo();
    }

    @Override
    public String toString() {
        return String.format(
                "----------------------------\n"
                + "| %-10s | %-10s |\n"
                + "----------------------------\n"
                + "| Código    | %-10s |\n"
                + "| Título    | %-10s |\n"
                + "| Costo     | %-10s |\n"
                + "| Cant. Mes | %-10s |\n"
                + "| Hora      | %-10s |\n"
                + "| Fecha     | %-10s |\n"
                + "----------------------------",
                "ATRIBUTO", "VALOR",
                codigo, titulo, costo, cant_mes, hora.toString(), fecha.toString()
        );
    }

    public void mostrarDato() {
        System.out.println("Curso:" + toString());
    }

    public boolean esMayoroIgualQue(Curso ele) {
        if (codigo >= ele.codigo) {
            return true;
        } else {
            return false;
        }
    }

    public boolean esIgualQue(Curso ele) {
        return codigo == ele.codigo;
    }
}
