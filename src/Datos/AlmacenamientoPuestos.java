/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import java.util.ArrayList;
import logica.Proyectos;
import logica.Puestos;

/**
 *
 * @author amate
 */
public class AlmacenamientoPuestos {

    private ArrayList<Puestos> listaPuestos;

    public AlmacenamientoPuestos() {
        this.listaPuestos = new ArrayList();
    }

    public ArrayList<Puestos> getListaPuestos() {
        return listaPuestos;
    }

    public void setListaPuestos(ArrayList<Puestos> listaPuestos) {
        this.listaPuestos = listaPuestos;
    }

    //Métodos del CRUD
    public void insertarPuesto(Puestos puesto) {
        if (this.listaPuestos != null) {
            this.listaPuestos.add(puesto);
        }
    }

    public void editarPuesto(int index, Puestos newPuesto) {
        this.listaPuestos.set(index, newPuesto);

    }

    public boolean eliminarPuesto(Puestos puesto) {
        if (this.listaPuestos.contains(puesto)) {
            this.listaPuestos.remove(puesto);
            return true;
        }
        return false; //El puesto no existe en el ArrayList
    }

    public Puestos buscaId(int id) {
        for (Puestos i : listaPuestos) {
            if (i.getIdPuesto() == id) {
                return i;
            }
        }
        return null;
    }

    public boolean idUnico(int id) {
        for (Puestos i : listaPuestos) {
            if (i.getIdPuesto() == id) {
                return false;
            }
        }
        return true;
    }
}
