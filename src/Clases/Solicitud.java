/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

/**
 *
 * @author Andre
 */
public class Solicitud {

    //atributos
    private int folio;
    private String nombre;
    private String departamento;
    private String descripcion;
    private String tipo;
    //hardware, software, red, otro
    private String prioridad;
    //alta, media, baja
    private String fecha;
    //pendiente, en atencion, resuelta
    private String estado;
    private String solucion;
    //es para no insertar dos veces en la cola
    private boolean enCola;

    //constructores
    //default
    public Solicitud() {
        this.folio = 0;
        this.nombre = "";
        this.departamento = "";
        this.descripcion = "";
        this.tipo = "";
        this.prioridad = "";
        this.fecha = "";
        this.estado = "Pendiente";
        this.solucion = "";
        this.enCola = false;
    }

    //parametrizado el estado siempre inicia en pendiente
    public Solicitud(int folio, String nombre, String departamento,
            String descripcion, String tipo, String prioridad, String fecha) {
        this.folio = folio;
        this.nombre = nombre;
        this.departamento = departamento;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.prioridad = prioridad;
        this.fecha = fecha;
        this.estado = "Pendiente";
        this.solucion = "";
        this.enCola = false;
    }

    //getters y setters
    public int getFolio() {
        return folio;
    }

    public void setFolio(int folio) {
        this.folio = folio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(String prioridad) {
        this.prioridad = prioridad;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getSolucion() {
        return solucion;
    }

    public void setSolucion(String solucion) {
        this.solucion = solucion;
    }

    public boolean isEnCola() {
        return enCola;
    }

    public void setEnCola(boolean enCola) {
        this.enCola = enCola;
    }

    @Override
    public String toString() {
        return "Folio: " + this.folio
                + " \nNombre: " + this.nombre
                + " \nDepartamento: " + this.departamento
                + " \nDescripcion: " + this.descripcion
                + " \nTipo: " + this.tipo
                + " \nPrioridad: " + this.prioridad
                + " \nFecha: " + this.fecha
                + " \nEstado: " + this.estado;
    }
}
