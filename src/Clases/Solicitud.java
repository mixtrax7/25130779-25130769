/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import javax.swing.JTable;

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

    public int nivel() {
        if (this.prioridad.equalsIgnoreCase("Alta")) {
            return 1;
        } else if (this.prioridad.equalsIgnoreCase("Media")) {
            return 2;
        } else {
            return 3;
        }
    }

    //llena una fila de la tabla de solicitudes de 8 columnas
    public void mostrarFila(javax.swing.JTable tabla, int fila) {
        tabla.setValueAt(this.folio, fila, 0);
        tabla.setValueAt(this.nombre, fila, 1);
        tabla.setValueAt(this.descripcion, fila, 2);
        tabla.setValueAt(this.tipo, fila, 3);
        tabla.setValueAt(this.prioridad, fila, 4);
        tabla.setValueAt(this.departamento, fila, 5);
        tabla.setValueAt(this.fecha, fila, 6);
        tabla.setValueAt(this.estado, fila, 7);
    }

    //llena una columna de la representacion horizontal de la cola
    public void mostrarColumna(JTable tabla, int col, int pos) {
        tabla.setValueAt(pos, 0, col);
        tabla.setValueAt(this.folio, 1, col);
        tabla.setValueAt(this.prioridad, 2, col);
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
                + " \nEstado: " + this.estado
                + this.folio + " " + this.nombre + " (" + this.prioridad + ")";
    }
}
