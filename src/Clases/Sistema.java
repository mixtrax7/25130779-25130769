/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Andre
 */
public class Sistema {

    //atributos
    //modulo 1: arreglo estatico y contador
    private Solicitud[] arreglo;
    private int cont;

    //modulo 2: una cola por prioridad
    private Queue<Solicitud> colaAlta;
    private Queue<Solicitud> colaMedia;
    private Queue<Solicitud> colaBaja;

    //modulo 3: historial de resueltas
    private LinkedList<Solicitud> listaResueltas;

    //modulo 4: historial de operaciones
    private Stack<String> pilaOperaciones;

    //modulo 6: indice por folio
    private Tree<Integer> arbol;

    //constructor
    public Sistema() {
        arreglo = new Solicitud[15];
        cont = 0;

        colaAlta = new Queue(15);
        colaMedia = new Queue(15);
        colaBaja = new Queue(15);

        listaResueltas = new LinkedList();
        pilaOperaciones = new Stack(50);
        arbol = new Tree();

        this.cargarDatosPrueba();
    }

    //getters y setters
    public Solicitud[] getArreglo() {
        return arreglo;
    }

    public void setArreglo(Solicitud[] arreglo) {
        this.arreglo = arreglo;
    }

    public int getCont() {
        return cont;
    }

    public void setCont(int cont) {
        this.cont = cont;
    }

    public Queue<Solicitud> getColaAlta() {
        return colaAlta;
    }

    public void setColaAlta(Queue<Solicitud> colaAlta) {
        this.colaAlta = colaAlta;
    }

    public Queue<Solicitud> getColaMedia() {
        return colaMedia;
    }

    public void setColaMedia(Queue<Solicitud> colaMedia) {
        this.colaMedia = colaMedia;
    }

    public Queue<Solicitud> getColaBaja() {
        return colaBaja;
    }

    public void setColaBaja(Queue<Solicitud> colaBaja) {
        this.colaBaja = colaBaja;
    }

    public LinkedList<Solicitud> getListaResueltas() {
        return listaResueltas;
    }

    public void setListaResueltas(LinkedList<Solicitud> listaResueltas) {
        this.listaResueltas = listaResueltas;
    }

    public Stack getPilaOperaciones() {
        return pilaOperaciones;
    }

    public void setPilaOperaciones(Stack pilaOperaciones) {
        this.pilaOperaciones = pilaOperaciones;
    }

    public Tree<Integer> getArbol() {
        return arbol;
    }

    public void setArbol(Tree<Integer> arbol) {
        this.arbol = arbol;
    }

    //METODOS
    //regresa la posicion del folio en el arreglo o -1 si no existe
    public int buscarPosFolio(int folio) {
        for (int i = 0; i < cont; i++) {
            if (arreglo[i].getFolio() == folio) {
                return i;
            }
        }
        return -1;
    }

    //regresa la solicitud con ese folio o null si no existe
    public Solicitud obtenerSolicitud(int folio) {
        int pos = buscarPosFolio(folio);
        if (pos == -1) {
            return null;
        }
        return arreglo[pos];
    }

    public boolean registrar(Solicitud oSol) {
        if (cont == arreglo.length) {
            JOptionPane.showMessageDialog(null, "El arreglo esta lleno, no caben mas solicitudes");
            return false;
        }
        if (buscarPosFolio(oSol.getFolio()) != -1) {
            JOptionPane.showMessageDialog(null, "Ya existe una solicitud con ese folio");
            return false;
        }

        arreglo[cont] = oSol;
        cont++;

        //se inserta el folio en el indice arbol
        arbol.add(oSol.getFolio());

        //se guarda la operacion en el historial
        this.apilarOperacion("Registro - Folio " + oSol.getFolio());
        return true;
    }

    //guarda una operacion en la pila sin imprimir en consola si esta llena
    public void apilarOperacion(String operacion) {
        if (!pilaOperaciones.isFull()) {
            pilaOperaciones.push(operacion);
        }
    }

    //cuenta las solicitudes con determinado estado para estadisticas
    public int contarPorEstado(String estado) {
        int total = 0;
        for (int i = 0; i < cont; i++) {
            if (arreglo[i].getEstado().equals(estado)) {
                total++;
            }
        }
        return total;
    }

    //llena la tabla con las solicitudes del arreglo
    public void mostrarTabla(JTable tabla) {
        DefaultTableModel oModelo = (DefaultTableModel) tabla.getModel();
        oModelo.setRowCount(cont);

        for (int i = 0; i < cont; i++) {
            oModelo.setValueAt(arreglo[i].getFolio(), i, 0);
            oModelo.setValueAt(arreglo[i].getNombre(), i, 1);
            oModelo.setValueAt(arreglo[i].getDescripcion(), i, 2);
            oModelo.setValueAt(arreglo[i].getTipo(), i, 3);
            oModelo.setValueAt(arreglo[i].getPrioridad(), i, 4);
            oModelo.setValueAt(arreglo[i].getDepartamento(), i, 5);
            oModelo.setValueAt(arreglo[i].getFecha(), i, 6);
            oModelo.setValueAt(arreglo[i].getEstado(), i, 7);
        }
    }

    //datos de prueba (folios desordenados a proposito para probar los ordenamientos)
    private void cargarDatosPrueba() {
        this.registrar(new Solicitud(105, "Ana Lopez", "Contabilidad", "No enciende la computadora", "Hardware", "Alta", "01/12/2026"));
        this.registrar(new Solicitud(102, "Luis Garcia", "Sistemas", "Error al abrir el sistema de nomina", "Software", "Media", "01/12/2026"));
        this.registrar(new Solicitud(108, "Maria Ruiz", "Recursos Humanos", "Sin conexion a internet", "Red", "Alta", "02/12/2026"));
        this.registrar(new Solicitud(101, "Carlos Perez", "Direccion", "Impresora no imprime", "Hardware", "Baja", "02/12/2026"));
        this.registrar(new Solicitud(107, "Sofia Torres", "Ventas", "Instalar paquete de oficina", "Software", "Baja", "03/12/2026"));
        this.registrar(new Solicitud(103, "Jorge Salas", "Sistemas", "Servidor muy lento", "Red", "Media", "03/12/2026"));
        this.registrar(new Solicitud(106, "Elena Vega", "Contabilidad", "Pantalla parpadea", "Hardware", "Media", "04/12/2026"));
        this.registrar(new Solicitud(104, "Pedro Mora", "Ventas", "Solicitud de nuevo correo", "Otro", "Alta", "04/12/2026"));
    }

}
