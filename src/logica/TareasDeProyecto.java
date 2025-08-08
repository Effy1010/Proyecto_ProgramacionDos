package logica;

import java.time.LocalDate;

/**
 *
 * @author amate
 */
public class TareasDeProyecto {

    private int idTarea;
    private int idProyecto;
    private String nomTarea;
    private int idColaborador;
    private LocalDate fechInicio;
    private LocalDate fechFin;
    private int duracion;
    private String estado;
    private int porcAvance;

    public TareasDeProyecto(int idTarea, int idProyecto, String nomTarea, int idColaborador, LocalDate fechInicio, LocalDate fechFin, int duracion, String estado, int porcAvance) {
        this.idTarea = idTarea;
        this.idProyecto = idProyecto;
        this.nomTarea = nomTarea;
        this.idColaborador = idColaborador;
        this.fechInicio = fechInicio;
        this.fechFin = fechFin;
        this.duracion = duracion;
        this.estado = estado;
        this.porcAvance = porcAvance;
    }

    public TareasDeProyecto() {
        this.idTarea = 0;
        this.idProyecto = 0;
        this.nomTarea = "";
        this.idColaborador = 0;
        this.fechInicio = null;
        this.fechFin = null;
        this.duracion = 0;
        this.estado = "";
        this.porcAvance = 0;
    }

    public int getIdTarea() {
        return idTarea;
    }

    public void setIdTarea(int idTarea) {
        this.idTarea = idTarea;
    }

    public int getIdProyecto() {
        return idProyecto;
    }

    public void setIdProyecto(int idProyecto) {
        this.idProyecto = idProyecto;
    }

    public String getNomTarea() {
        return nomTarea;
    }

    public void setNomTarea(String nomTarea) {
        this.nomTarea = nomTarea;
    }

    public int getIdColaborador() {
        return idColaborador;
    }

    public void setIdColaborador(int idColaborador) {
        this.idColaborador = idColaborador;
    }

    public LocalDate getFechInicio() {
        return fechInicio;
    }

    public void setFechInicio(LocalDate fechInicio) {
        this.fechInicio = fechInicio;
    }

    public LocalDate getFechFin() {
        return fechFin;
    }

    public void setFechFin(LocalDate fechFin) {
        this.fechFin = fechFin;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public int getPorcAvance() {
        return porcAvance;
    }

    public void setPorcAvance(int porcAvance) {
        this.porcAvance = porcAvance;
    }

    public void calcPorcTarea() {
        switch (this.estado) {
            case "Iniciada" ->
                this.porcAvance = 25;
            case "En ejecucion" ->
                this.porcAvance = 50;
            case "Revision" ->
                this.porcAvance = 75;
            case "Finalizada" ->
                this.porcAvance = 100;
            default ->
                this.porcAvance = 0;

        }
    }

}
