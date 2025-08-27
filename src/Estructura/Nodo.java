
package Estructura;

import Dato.Curso;

public class Nodo {
    
    private Curso dato;
    private Nodo ps;
    
    public Nodo(Curso elem){
        dato=elem;
        ps=null;
    }

    public Curso getDato() {
        return dato;
    }

    public void setDato(Curso dato) {
        this.dato = dato;
    }

    public Nodo getPs() {
        return ps;
    }

    public void setPs(Nodo ps) {
        this.ps = ps;
    }
    
    public void mostrarCurso(){
        dato.mostrarDato();
    }
    
}
