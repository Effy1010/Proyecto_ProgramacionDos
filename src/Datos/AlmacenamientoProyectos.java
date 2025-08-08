/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import java.util.ArrayList;
import logica.Proyectos;

/**
 *
 * @author amate
 */
public class AlmacenamientoProyectos {

    private ArrayList<Proyectos> listaProyectos;

    public AlmacenamientoProyectos() {
        this.listaProyectos = new ArrayList();
    }

    public ArrayList<Proyectos> getListaProyectos() {
        return listaProyectos;
    }

    public void setListaProyectos(ArrayList<Proyectos> listaProyectos) {
        this.listaProyectos = listaProyectos;
    }

    //Métodos del CRUD
    public void insertarProyecto(Proyectos proyect) {
        if (this.listaProyectos != null) {
            this.listaProyectos.add(proyect);
        }
    }

    public void editarProyecto(int index, Proyectos newProyect) {
        this.listaProyectos.set(index, newProyect);

    }

    public boolean eliminarProyecto(Proyectos proyect) {
        if (this.listaProyectos.contains(proyect)) {
            this.listaProyectos.remove(proyect);
            return true;
        }
        return false; //El puesto no existe en el ArrayList
    }

    public Proyectos buscaId(int id) {
        for (Proyectos i : listaProyectos) {
            if (i.getIdProyecto() == id) {
                return i;
            }
        }
        return null;
    }

    public boolean idUnico(int id) {
        for (Proyectos i : listaProyectos) {
            if (i.getIdProyecto() == id) {
                return false;
            }
        }
        return true;
    }
}
