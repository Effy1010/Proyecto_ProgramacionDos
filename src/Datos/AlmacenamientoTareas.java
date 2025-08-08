/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import java.util.ArrayList;
import logica.TareasDeProyecto;

/**
 *
 * @author amate
 */
public class AlmacenamientoTareas {

    private ArrayList<TareasDeProyecto> listaTareas;

    public AlmacenamientoTareas() {
        this.listaTareas = new ArrayList();
    }

    public ArrayList<TareasDeProyecto> getListaTareas() {
        return listaTareas;
    }

    public void setListaTareas(ArrayList<TareasDeProyecto> listaTareas) {
        this.listaTareas = listaTareas;
    }

    //Métodos del CRUD
    public void insertarPuesto(TareasDeProyecto tarea) {
        if (this.listaTareas != null) {
            this.listaTareas.add(tarea);
        }
    }

    public void editarPuesto(int index, TareasDeProyecto newTarea) {
        this.listaTareas.set(index, newTarea);

    }

    public boolean eliminarPuesto(TareasDeProyecto colab) {
        if (this.listaTareas.contains(colab)) {
            this.listaTareas.remove(colab);
            return true;
        }
        return false; //El puesto no existe en el ArrayList
    }

    public TareasDeProyecto buscaId(int id) {
        for (TareasDeProyecto i : listaTareas) {
            if (i.getIdTarea() == id) {
                return i;
            }
        }
        return null;
    }

    public boolean idUnico(int id) {
        for (TareasDeProyecto i : listaTareas) {
            if (i.getIdTarea() == id) {
                return false;
            }
        }
        return true;
    }
}
