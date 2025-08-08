/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import java.util.ArrayList;
import logica.Colaborador;

/**
 *
 * @author amate
 */
public class AlmacenamientoColaboradores {

    private ArrayList<Colaborador> listaColab;

    public AlmacenamientoColaboradores() {
        this.listaColab = new ArrayList();
    }

    public ArrayList<Colaborador> getListaColab() {
        return listaColab;
    }

    public void setListaColab(ArrayList<Colaborador> listaColab) {
        this.listaColab = listaColab;
    }

    //Métodos del CRUD
    public void insertarColaborador(Colaborador colab) {
        if (this.listaColab != null) {
            this.listaColab.add(colab);
        }
    }

    public void editarColaborador(int index, Colaborador newColab) {
        this.listaColab.set(index, newColab);

    }

    public boolean eliminarColaborador(Colaborador colab) {
        if (this.listaColab.contains(colab)) {
            this.listaColab.remove(colab);
            return true;
        }
        return false; //El puesto no existe en el ArrayList
    }

    public Colaborador buscaId(int id) {
        for (Colaborador i : listaColab) {
            if (i.getIdColaborador() == id) {
                return i;
            }
        }
        return null;
    }

    public boolean idUnico(int id) {
        for (Colaborador i : listaColab) {
            if (i.getIdColaborador() == id) {
                return false;
            }
        }
        return true;
    }
}
