package Appmain;

import Consola.Consola;
import Dato.Curso;
import Estructura.*;

public class Principal {

    Lseo lista;

    public Principal() {
        lista = new Lseo();
    }

    public boolean verificarListaCargada() {
        if (lista.inicio() == null) {
            System.out.println("No hay cursos cargados");
            return false;
        } else {
            return true;
        }
    }

    public void generarCurso() {
        int op = 1;
        while (op != 0) {
            Curso dato = new Curso();
            dato.ingresarDato();
            lista.insertar(dato);
            System.out.println("Ingrese 0 para salir(caso contrario 1):");
            op = Consola.leerEntero();
        }
    }

    public void mostrarCurso() {
        if (verificarListaCargada()) {
            Nodo p = lista.inicio();
            while (p != null) {
                p.mostrarCurso();
                p = p.getPs();
            }
        }
    }

    public void eliminarCurso() {
        if (verificarListaCargada()) {
            System.out.println("Eliminacion de Cursos");
            int op = -1;
            while (op != 0) {
                Curso cursojava = new Curso();
                cursojava.ingresarDato(0);
                lista.eliminar(cursojava);
                System.out.println("Ingrese un numero (0/para terminar): ");
                op = Consola.leerEntero();
            }
        }
    }

    public void mostrarOpciones() {
        System.out.println("1- Generar Curso");
        System.out.println("2- Mostrar Curso");
        System.out.println("3- Eliminar Curso");
        System.out.println("4- Salir");
        System.out.print("---->");
    }

    public void menu() {
        int i = 1;
        int numero = 0;
        while (i != 0) {
            mostrarOpciones();
            numero = Consola.leerEntero();
            switch (numero) {
                case 1:
                    generarCurso();
                    break;
                case 2:
                    mostrarCurso();
                    break;
                case 3:
                    eliminarCurso();
                    break;
                case 4:
                    i = 0;
                    break;
                default:
                    System.out.println("numero erroneo");
                    i = 0;
                    break;
            }
        }
    }

    public static void main(String args[]) {
        Principal objeto = new Principal();
        objeto.menu();
    }
}
