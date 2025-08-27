package Estructura;

import Dato.Curso;

public class Lseo extends Lista {

    public Lseo() {
        super();
    }

    public void inserMed(Nodo p, Nodo ant, Nodo x) {
        x.setPs(p);
        ant.setPs(x);
    }

    public void inserFin(Nodo ant, Nodo p, Nodo x) {
        if (p == null) {
            x.setPs(null);
            ant.setPs(x);
        }
    }

    public void insertar(Curso ele) {
        Nodo p = inicio();
        Nodo ant = null;
        int b = 0;
        while (p != null && b == 0) {
            Curso elem = p.getDato();
            if (elem.esMayoroIgualQue(ele)) {
                if (elem.esIgualQue(ele)) {
                    System.out.println("Curso Existente");
                    b = 2;
                } else {
                    b = 1;
                }
            } else {
                ant = p;
                p = p.getPs();
            }
        }
        if (b != 2) {
            Nodo x = new Nodo(ele);
            if (b == 1) {
                if (p == list) {
                    inserPri(ele);
                } else {
                    inserMed(p, ant, x);
                }
            } else {
                if (ant == null) {
                    list = x;
                } else {
                    inserFin(ant, p, x);
                }
            }
        }

    }

    public void eliminar(Curso ele) {
        int b = 0;
        Nodo x = null;
        Nodo ant = null;
        Nodo p = inicio();
        while (p != null && b == 0) {
            Curso dato = p.getDato();
            if (dato.esMayoroIgualQue(ele)) {
                if (dato.esIgualQue(ele)) {
                    b = 1;
                    x = quitar(p, ant);
                } else {
                    p = null;
                }
            } else {
                ant = p;
                p = p.getPs();
            }
        }
        if (b == 1) {
            System.out.println("Elemento eliminado!");
        } else {
            System.out.println("Elemento no existente!");
        }
    }
}
