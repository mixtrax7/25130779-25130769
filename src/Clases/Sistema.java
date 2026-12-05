/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JTextArea;
import javax.swing.JTextField;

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
    private NodeLinkedList nodoRecorrido;
    private int posRecorrido;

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
        nodoRecorrido = null;
        posRecorrido = -1;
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
    //MODDULO 1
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

        if (oModelo.getColumnCount() < 8) {
            oModelo.setColumnCount(8);
        }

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

    //datos de prueba con folios desordenados para probar los ordenamientos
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

    //MODULO 2
    public Queue<Solicitud> oCola = new Queue(15);

    //llena el combo con las solicitudes pendientes que aun no estan en la cola
    public void cargarComboPendientes(JComboBox oJCB) {
        //deja solo el indice 0 
        while (oJCB.getItemCount() > 1) {
            oJCB.removeItemAt(1);
        }
        for (int i = 0; i < cont; i++) {
            if (!arreglo[i].isEnCola() && arreglo[i].getEstado().equals("Pendiente")) {
                oJCB.addItem(arreglo[i].toString());
            }
        }
    }

    //pos es el indice del combo 
    public Solicitud pendienteEnPos(int pos) {
        int k = 0;
        for (int i = 0; i < cont; i++) {
            if (!arreglo[i].isEnCola() && arreglo[i].getEstado().equals("Pendiente")) {
                k++;
                if (k == pos) {
                    return arreglo[i];
                }
            }
        }
        return null;
    }

    //inserta respetando prioridad; dentro del mismo nivel queda al final (orden de llegada)
    public boolean insertarCola(Solicitud oSol) {
        if (oCola.isFull()) {
            JOptionPane.showMessageDialog(null, "La cola esta llena");
            return false;
        }
        int count = oCola.size();
        boolean insertado = false;

        for (int i = 0; i < count; i++) {
            Solicitud oAux = oCola.delete();
            //la nueva se mete antes del primero que tenga menos prioridad
            if (!insertado && oAux.nivel() > oSol.nivel()) {
                oCola.insert(oSol);
                insertado = true;
            }
            oCola.insert(oAux);
        }
        //si no encontro a nadie con menos prioridad, va al final
        if (!insertado) {
            oCola.insert(oSol);
        }
        oSol.setEnCola(true);
        this.apilarOperacion("Cola insertar - Folio " + oSol.getFolio());
        return true;
    }

    public Solicitud atenderCola() {
        if (oCola.isEmpty()) {
            JOptionPane.showMessageDialog(null, "La cola esta vacia");
            return null;
        }
        Solicitud oSol = oCola.delete();
        oSol.setEnCola(false);
        oSol.setEstado("En atención");
        this.apilarOperacion("Inicio de atencion - Folio " + oSol.getFolio());
        return oSol;
    }

    //ve el frente sin sacarlo rotando la cola completa
    public Solicitud siguienteCola() {
        if (oCola.isEmpty()) {
            JOptionPane.showMessageDialog(null, "La cola esta vacia");
            return null;
        }
        Solicitud oFrente = null;
        int count = oCola.size();
        for (int i = 0; i < count; i++) {
            Solicitud oAux = oCola.delete();
            if (i == 0) {
                oFrente = oAux;
            }
            oCola.insert(oAux);
        }
        return oFrente;
    }

    //copia la cola a un arreglo frente en la posicion 0) sin perder el orden
    private Solicitud[] colaAArreglo() {
        int n = oCola.size();
        Solicitud[] arr = new Solicitud[n];
        for (int i = 0; i < n; i++) {
            Solicitud oSol = oCola.delete();
            arr[i] = oSol;
            oCola.insert(oSol);
        }
        return arr;
    }

    //representacion grafica horizontal: frente a la izquierda, final a la derecha
    public void mostrarCola(JTable tabla) {
        Solicitud[] arr = this.colaAArreglo();
        DefaultTableModel oModelo = (DefaultTableModel) tabla.getModel();
        oModelo.setRowCount(3);
        oModelo.setColumnCount(arr.length);

        for (int i = 0; i < arr.length; i++) {
            arr[i].mostrarColumna(tabla, i, i + 1);
        }
    }

    //tabla de solicitudes en espera (mismas 8 columnas que la tabla de registro)
    public void mostrarPendientes(JTable tabla) {
        Solicitud[] arr = this.colaAArreglo();
        DefaultTableModel oModelo = (DefaultTableModel) tabla.getModel();
        oModelo.setRowCount(arr.length);

        for (int i = 0; i < arr.length; i++) {
            arr[i].mostrarFila(tabla, i);
        }
    }

    //MODULO 3 ATENCION Y SEGUIMIENTO
    //regresa la solicitud que esta en la posicion pos del combo con ese estado
    //solo cuenta las que no estan en la cola
    private Solicitud solicitudDelCombo(String estado, int pos) {
        int n = 0;
        for (int i = 0; i < cont; i++) {
            if (arreglo[i].getEstado().equals(estado) && !arreglo[i].isEnCola()) {
                n++;
                if (n == pos) {
                    return arreglo[i];
                }
            }
        }
        return null;
    }

    //llena el combo con folio nombre de las solicitudes de ese estado
    public void llenarComboPorEstado(JComboBox oJCB, String estado) {
        DefaultComboBoxModel oModelo = new DefaultComboBoxModel();
        oModelo.addElement("Seleccione aquí");
        for (int i = 0; i < cont; i++) {
            if (arreglo[i].getEstado().equals(estado) && !arreglo[i].isEnCola()) {
                oModelo.addElement(arreglo[i].getFolio() + " - " + arreglo[i].getNombre());
            }
        }
        oJCB.setModel(oModelo);
    }

    //pos es el getSelectedIndex() del combo de pendientes
    public boolean iniciarAtencion(int pos) {
        Solicitud oSol = solicitudDelCombo("Pendiente", pos);

        if (oSol == null) {
            JOptionPane.showMessageDialog(null, "Selecciona una solicitud pendiente");
            return false;
        }
        oSol.setEstado("En atención");
        this.apilarOperacion("Inicio de atencion - Folio " + oSol.getFolio());
        JOptionPane.showMessageDialog(null, "Atencion iniciada para el folio " + oSol.getFolio());
        return true;
    }

    //pos es el getSelectedIndex() del combo de en atencion
    public boolean resolverSolicitud(int pos, String solucion) {
        Solicitud oSol = solicitudDelCombo("En atención", pos);

        if (oSol == null) {
            JOptionPane.showMessageDialog(null, "Selecciona una solicitud en atencion");
            return false;
        }
        if (solucion.equals("")) {
            JOptionPane.showMessageDialog(null, "Escribe la solucion o actividad realizada");
            return false;
        }
        oSol.setSolucion(solucion);
        oSol.setEstado("Resuelta");
        //se agrega al final de la lista enlazada
        listaResueltas.rightInsert(oSol);
        this.apilarOperacion("Resolucion - Folio " + oSol.getFolio());

        //la lista cambio, el recorrido empieza de nuevo
        nodoRecorrido = null;
        posRecorrido = -1;

        JOptionPane.showMessageDialog(null, "Solicitud resuelta y agregada al historial");
        return true;
    }

    //dibuja la lista: fila 0 primero/ultimo, fila 1 folio y enlace, fila 2 nodo actual del recorrido
    public void mostrarLista(JTable tabla) {
        DefaultTableModel oModelo = (DefaultTableModel) tabla.getModel();

        //countNodes muestra un mensaje si la lista esta vacia, por eso se revisa antes
        int total = 0;
        if (!listaResueltas.isEmpty()) {
            total = listaResueltas.countNodes();
        }
        oModelo.setColumnCount(total);
        oModelo.setRowCount(3);

        NodeLinkedList aux = listaResueltas.getHead();
        int i = 0;

        while (aux != null) {
            Solicitud oSol = (Solicitud) aux.getData();

            if (aux == listaResueltas.getHead() && aux == listaResueltas.getTail()) {
                oModelo.setValueAt("PRIMERO / ULTIMO", 0, i);
            } else if (aux == listaResueltas.getHead()) {
                oModelo.setValueAt("PRIMERO", 0, i);
            } else if (aux == listaResueltas.getTail()) {
                oModelo.setValueAt("ULTIMO", 0, i);
            } else {
                oModelo.setValueAt("", 0, i);
            }

            if (aux.getLink() == null) {
                oModelo.setValueAt(oSol.getFolio() + " -> null", 1, i);
            } else {
                oModelo.setValueAt(oSol.getFolio() + " ->", 1, i);
            }

            if (i == posRecorrido) {
                oModelo.setValueAt("ACTUAL", 2, i);
            } else {
                oModelo.setValueAt("", 2, i);
            }

            aux = aux.getLink();
            i++;
        }
    }

    //cada vez que se llama avanza un nodo al pasar el ultimo avisa y empieza de nuevo
    public void recorrerLista(JTable tabla, JTextArea area) {
        if (listaResueltas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "La lista esta vacia");
        } else {
            if (nodoRecorrido == null) {
                nodoRecorrido = listaResueltas.getHead();
                posRecorrido = 0;
            } else {
                nodoRecorrido = nodoRecorrido.getLink();
                posRecorrido++;
            }

            if (nodoRecorrido == null) {
                posRecorrido = -1;
                area.setText("");
                JOptionPane.showMessageDialog(null, "Llegaste al final de la lista");
            } else {
                Solicitud oSol = (Solicitud) nodoRecorrido.getData();
                area.setText("Nodo " + (posRecorrido + 1) + " de " + listaResueltas.countNodes()
                        + "\nFolio: " + oSol.getFolio()
                        + "\nNombre: " + oSol.getNombre()
                        + "\nSolucion: " + oSol.getSolucion());
            }
            this.mostrarLista(tabla);
        }
    }

    //llena la tabla de resueltas recorriendo la lista
    public void mostrarResueltas(JTable tabla) {
        DefaultTableModel oModelo = (DefaultTableModel) tabla.getModel();

        int total = 0;
        if (!listaResueltas.isEmpty()) {
            total = listaResueltas.countNodes();
        }
        oModelo.setRowCount(total);

        NodeLinkedList aux = listaResueltas.getHead();
        int i = 0;

        while (aux != null) {
            Solicitud oSol = (Solicitud) aux.getData();
            oModelo.setValueAt(oSol.getFolio(), i, 0);
            oModelo.setValueAt(oSol.getNombre(), i, 1);
            oModelo.setValueAt(oSol.getDepartamento(), i, 2);
            oModelo.setValueAt(oSol.getTipo(), i, 3);
            oModelo.setValueAt(oSol.getPrioridad(), i, 4);
            oModelo.setValueAt(oSol.getFecha(), i, 5);
            aux = aux.getLink();
            i++;
        }
    }

    //MODULO 4 HISTORIAL DE OPERACIONES
    //llena el combo con folio - nombre de todas las solicitudes del arreglo
    public void llenarComboFolios(JComboBox oJCB) {
        DefaultComboBoxModel oModelo = new DefaultComboBoxModel();

        oModelo.addElement("---------");
        for (int i = 0; i < cont; i++) {
            oModelo.addElement(arreglo[i].getFolio() + " - " + arreglo[i].getNombre());
        }
        oJCB.setModel(oModelo);
    }

    //tipo es el getSelectedIndex() del combo de operaciones 1 registro 2 inicio 3 resolucion
    //posFolio es el getSelectedIndex() del combo de folios
    public boolean apilarManual(int tipo, int posFolio) {
        if (tipo <= 0) {
            JOptionPane.showMessageDialog(null, "Selecciona el tipo de operacion");
            return false;
        }
        if (posFolio <= 0) {
            JOptionPane.showMessageDialog(null, "Selecciona una solicitud");
            return false;
        }
        if (pilaOperaciones.isFull()) {
            JOptionPane.showMessageDialog(null, "La pila esta llena, desapila una operacion primero");
            return false;
        }

        //el item 1 del combo es la posicion 0 del arreglo 
        Solicitud oSol = arreglo[posFolio - 1];
        String operacion;

        if (tipo == 1) {
            operacion = "Registro - Folio " + oSol.getFolio();
        } else if (tipo == 2) {
            operacion = "Inicio de atencion - Folio " + oSol.getFolio();
        } else {
            operacion = "Resolucion - Folio " + oSol.getFolio();
        }

        pilaOperaciones.push(operacion);
        JOptionPane.showMessageDialog(null, "Operacion apilada: " + operacion);
        return true;
    }

    //saca el tope de la pila, solo se quita del historial, los datos de las solicitudes no cambian
    public boolean desapilarOperacion() {
        if (pilaOperaciones.isEmpty()) {
            JOptionPane.showMessageDialog(null, "La pila esta vacia, no hay operaciones por recuperar");
            return false;
        }
        String operacion = pilaOperaciones.pop();
        JOptionPane.showMessageDialog(null, "Operacion recuperada: " + operacion
                + "\nSolo se quito del historial, los datos del sistema no cambian");
        return true;
    }

    //muestra el tope sin sacarlo
    public void consultarTope() {
        if (pilaOperaciones.isEmpty()) {
            JOptionPane.showMessageDialog(null, "La pila esta vacia");
        } else {
            String operacion = pilaOperaciones.showTop();
            JOptionPane.showMessageDialog(null, "Ultima operacion: " + operacion);
        }
    }

    //dibuja la pila en la tabla fila 0 = tope llena el area y el campo del tope
    //se saca todo a una pila auxiliar y despues se regresa asi la pila queda igual
    public void mostrarPila(JTable tabla, JTextArea area, JTextField tfTope) {
        DefaultTableModel oModelo = (DefaultTableModel) tabla.getModel();
        int total = pilaOperaciones.getTop() + 1;
        oModelo.setRowCount(total);
        area.setText("");
        tfTope.setText("Pila vacia");

        Stack<String> aux = new Stack(total);
        int i = 0;

        //pop saca primero el tope, o sea de la mas reciente a la mas antigua
        while (!pilaOperaciones.isEmpty()) {
            String operacion = pilaOperaciones.pop();

            if (i == 0) {
                oModelo.setValueAt("TOPE ->", i, 0);
                tfTope.setText(operacion);
            } else {
                oModelo.setValueAt("", i, 0);
            }
            oModelo.setValueAt(operacion, i, 1);
            area.append((i + 1) + ". " + operacion + "\n");

            aux.push(operacion);
            i++;
        }

        //la auxiliar tiene la mas antigua arriba, al regresarlas queda el mismo orden de antes
        while (!aux.isEmpty()) {
            pilaOperaciones.push(aux.pop());
        }
    }

    // MODULO 5: ORDENAMIENTO Y BUSQUEDA 
    //criterio: 0 = folio, 1 = nombre, 2 = prioridad
    private int comparar(Solicitud a, Solicitud b, int criterio) {
        if (criterio == 0) {
            return a.getFolio() - b.getFolio();
        } else if (criterio == 1) {
            return compararTexto(a.getNombre(), b.getNombre());
        } else {
            return valorPrioridad(a.getPrioridad()) - valorPrioridad(b.getPrioridad());
        }
    }

    //alta primero luego media y luego baja
    private int valorPrioridad(String prioridad) {
        if (prioridad.equals("Alta")) {
            return 1;
        } else if (prioridad.equals("Media")) {
            return 2;
        }
        return 3;
    }

    //compara texto caracter por caracter sin importar mayusculas
    private int compararTexto(String a, String b) {
        int n = a.length();
        if (b.length() < n) {
            n = b.length();
        }
        for (int i = 0; i < n; i++) {
            char c1 = minuscula(a.charAt(i));
            char c2 = minuscula(b.charAt(i));
            if (c1 != c2) {
                return c1 - c2;
            }
        }
        return a.length() - b.length();
    }

    private char minuscula(char c) {
        if (c >= 65 && c <= 90) {
            return (char) (c + 32);
        }
        return c;
    }

    private void intercambiar(int i, int j) {
        Solicitud aux = arreglo[i];
        arreglo[i] = arreglo[j];
        arreglo[j] = aux;
    }

    //SHELL SORT
    public void shellSort(int criterio) {
        for (int salto = cont / 2; salto > 0; salto /= 2) {
            for (int i = salto; i < cont; i++) {
                Solicitud aux = arreglo[i];
                int j = i;
                while (j >= salto && comparar(arreglo[j - salto], aux, criterio) > 0) {
                    arreglo[j] = arreglo[j - salto];
                    j -= salto;
                }
                arreglo[j] = aux;
            }
        }
    }

    //QUICK SORT NO RECURSIVO
    public void quickSort(int criterio) {
        if (cont < 2) {
            return;
        }
        Stack<Integer> pila = new Stack(cont * 2);
        pila.push(0);
        pila.push(cont - 1);

        while (!pila.isEmpty()) {
            //se saca en el orden inverso en que se metio
            int fin = pila.pop();
            int ini = pila.pop();

            int p = particion(ini, fin, criterio);

            //solo se apilan los subarreglos con 2 o mas elementos
            if (ini < p - 1) {
                pila.push(ini);
                pila.push(p - 1);
            }
            if (p + 1 < fin) {
                pila.push(p + 1);
                pila.push(fin);
            }
        }
    }

    //el pivote es el ultimo elemento regresa su posicion final
    private int particion(int ini, int fin, int criterio) {
        Solicitud pivote = arreglo[fin];
        int i = ini - 1;
        for (int j = ini; j < fin; j++) {
            if (comparar(arreglo[j], pivote, criterio) <= 0) {
                i++;
                intercambiar(i, j);
            }
        }
        intercambiar(i + 1, fin);
        return i + 1;
    }

    //BUSQUEDAS
    //secuencial por folio: regresa la posicion o -1
    public int buscarFolioSecuencial(int folio) {
        return buscarPosFolio(folio);
    }

    //el arreglo debe estar ordenado por folio
    public boolean ordenadoPorFolio() {
        for (int i = 0; i < cont - 1; i++) {
            if (arreglo[i].getFolio() > arreglo[i + 1].getFolio()) {
                return false;
            }
        }
        return true;
    }

    public int buscarFolioBinaria(int folio) {
        int ini = 0;
        int fin = cont - 1;
        while (ini <= fin) {
            int medio = (ini + fin) / 2;
            if (arreglo[medio].getFolio() == folio) {
                return medio;
            } else if (arreglo[medio].getFolio() < folio) {
                ini = medio + 1;
            } else {
                fin = medio - 1;
            }
        }
        return -1;
    }

    //secuencial por nombre criterio 1 o tipo de problema criterio 2
    //regresa un arreglo del tamaño exacto de coincidencias puede ser de tamaño 0
    public Solicitud[] buscarTextoSecuencial(int criterio, String dato) {
        int total = 0;
        for (int i = 0; i < cont; i++) {
            if (coincide(arreglo[i], criterio, dato)) {
                total++;
            }
        }
        Solicitud[] res = new Solicitud[total];
        int k = 0;
        for (int i = 0; i < cont; i++) {
            if (coincide(arreglo[i], criterio, dato)) {
                res[k++] = arreglo[i];
            }
        }
        return res;
    }

    private boolean coincide(Solicitud oSol, int criterio, String dato) {
        if (criterio == 1) {
            return compararTexto(oSol.getNombre(), dato) == 0;
        }
        return compararTexto(oSol.getTipo(), dato) == 0;
    }

    //muestra en la JTable un arreglo de solicitudes para resultados de busqueda
    public void mostrarTablaResultados(JTable tabla, Solicitud[] res) {
        DefaultTableModel oModelo = (DefaultTableModel) tabla.getModel();
        oModelo.setRowCount(res.length);

        for (int i = 0; i < res.length; i++) {
            oModelo.setValueAt(res[i].getFolio(), i, 0);
            oModelo.setValueAt(res[i].getNombre(), i, 1);
            oModelo.setValueAt(res[i].getDescripcion(), i, 2);
            oModelo.setValueAt(res[i].getTipo(), i, 3);
            oModelo.setValueAt(res[i].getPrioridad(), i, 4);
            oModelo.setValueAt(res[i].getDepartamento(), i, 5);
            oModelo.setValueAt(res[i].getFecha(), i, 6);
            oModelo.setValueAt(res[i].getEstado(), i, 7);
        }
    }

    //MODULO 6
    public Solicitud buscarPorFolio(int folio) {
        for (int i = 0; i < cont; i++) {
            if (arreglo[i].getFolio() == folio) {
                return arreglo[i];
            }
        }
        return null;
    }

    //Recursivos sobre el arreglo
    public int contarEstado(String estado, int i) {
        if (i == cont) {
            return 0;
        }
        if (arreglo[i].getEstado().equalsIgnoreCase(estado)) {
            return 1 + contarEstado(estado, i + 1);
        }
        return contarEstado(estado, i + 1);
    }

    public int contarTipo(String tipo, int i) {
        if (i == cont) {
            return 0;
        }
        if (arreglo[i].getTipo().equalsIgnoreCase(tipo)) {
            return 1 + contarTipo(tipo, i + 1);
        }
        return contarTipo(tipo, i + 1);
    }

    public String estadisticas() {
        return "-ESTADISTICAS-"
                + "\nTotal registradas: " + this.cont
                + "\nPendientes: " + contarEstado("Pendiente", 0)
                + "\nEn atencion: " + contarEstado("En atención", 0)
                + "\nResueltas: " + contarEstado("Resuelta", 0)
                + "\n\nPor tipo de problema"
                + "\nHardware: " + contarTipo("Hardware", 0)
                + "\nSoftware: " + contarTipo("Software", 0)
                + "\nRed: " + contarTipo("Red", 0)
                + "\nOtro: " + contarTipo("Otro", 0)
                + "\n\nNodos en el arbol: " + arbol.countNodes(arbol.getRoot(), 0)
                + "\nAltura del arbol: " + arbol.altura(arbol.getRoot())
                + "\nNodos hoja: " + arbol.contarHojas(arbol.getRoot());
    }

}
