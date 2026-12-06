/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;

/**
 *
 * @author Andre
 */
public class Graph {

    //atributos
    private final int MAX = 10;
    private String[] names;
    private int[][] matrix;
    private int count;

    //constructor
    public Graph() {
        names = new String[MAX];
        matrix = new int[MAX][MAX];
        count = 0;
    }

    //getters
    public int getCount() {
        return count;
    }

    public String getName(int pos) {
        return names[pos];
    }
    
    //dice si hay arista entre dos vertices
    public boolean hasEdge(int a, int b) {
        return matrix[a][b] == 1;
    }

    //metodos
    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == MAX;
    }
    
    //regresa la posicion del vertice con ese nombre o -1 si no existe
    public int indexOf(String name) {
        for (int i = 0; i < count; i++) {
            if (names[i].equals(name)) {
                return i;
            }
        }
        return -1;
    }
    
    //valida nombre espacio y que no se repita y agrega el vertice
    public boolean addVertex(String name) {
        if (name == null || name.equals("")) {
            JOptionPane.showMessageDialog(null, "Escribe el nombre del equipo o departamento");
            return false;
        }
        if (isFull()) {
            JOptionPane.showMessageDialog(null, "El grafo esta lleno (maximo 10 vertices)");
            return false;
        }
        if (indexOf(name) != -1) {
            JOptionPane.showMessageDialog(null, "Ya existe un vertice con ese nombre");
            return false;
        }
        names[count++] = name;
        return true;
    }
    
    //valida los vertices y crea la arista en ambos sentidos
    public boolean connect(int a, int b) {
        if (a < 0 || b < 0 || a >= count || b >= count) {
            JOptionPane.showMessageDialog(null, "Selecciona dos vertices validos");
            return false;
        }
        if (a == b) {
            JOptionPane.showMessageDialog(null, "No se puede conectar un vertice consigo mismo");
            return false;
        }
        if (matrix[a][b] == 1) {
            JOptionPane.showMessageDialog(null, "Esa conexion ya existe");
            return false;
        }
        //grafo no dirigido: se llena en ambos sentidos
        matrix[a][b] = 1;
        matrix[b][a] = 1;
        return true;
    }

    //DFS con pila: regresa el orden de visita
    public int[] dfs(int start) {
        int[] order = new int[count];
        boolean[] visited = new boolean[count];
        int n = 0;
        int next;
        int v;

        Stack<Integer> oStack = new Stack(count);

        visited[start] = true;
        order[n++] = start;
        oStack.push(start);

        while (!oStack.isEmpty()) {
            v = oStack.showTop();
            next = -1;

            //buscamos el primer vecino no visitado
            for (int j = 0; j < count && next == -1; j++) {
                if (matrix[v][j] == 1 && !visited[j]) {
                    next = j;
                }
            }

            if (next == -1) {
                oStack.pop(); //no hay mas vecinos, retrocedemos
            } else {
                visited[next] = true;
                order[n++] = next;
                oStack.push(next);
            }
        }
        return cut(order, n);
    }

    //BFS con cola: regresa el orden de visita
    public int[] bfs(int start) {
        int[] order = new int[count];
        boolean[] visited = new boolean[count];
        int n = 0;
        int v;

        Queue<Integer> oQueue = new Queue(count);

        visited[start] = true;
        order[n++] = start;
        oQueue.insert(start);

        while (!oQueue.isEmpty()) {
            v = oQueue.delete();

            for (int j = 0; j < count; j++) {
                if (matrix[v][j] == 1 && !visited[j]) {
                    visited[j] = true;
                    order[n++] = j;
                    oQueue.insert(j);
                }
            }
        }
        return cut(order, n);
    }

    //existe conexion (camino) entre dos equipos
    public boolean existsConnection(int a, int b) {
        int[] order = bfs(a);
        for (int i = 0; i < order.length; i++) {
            if (order[i] == b) {
                return true;
            }
        }
        return false;
    }

    //deja el arreglo del tamaño exacto de los visitados
    private int[] cut(int[] order, int n) {
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = order[i];
        }
        return res;
    }
    
    //llena el combo con los nombres de los vertices 
    public void fillCombo(JComboBox oJCB) {
        DefaultComboBoxModel oModelo = (DefaultComboBoxModel) oJCB.getModel();

        while (oModelo.getSize() > 1) {
            oModelo.removeElementAt(1);
        }
        for (int i = 0; i < count; i++) {
            oModelo.addElement(names[i]);
        }
    }

    //datos de prueba (hay 2 componentes desconectadas para demostrar "no hay conexion")
    public void loadTestData() {
        addVertex("Servidor");     //0
        addVertex("Switch");       //1
        addVertex("Sistemas");     //2
        addVertex("Contabilidad"); //3
        addVertex("PC-01");        //4
        addVertex("PC-02");        //5
        addVertex("Laboratorio");  //6
        addVertex("PC-Lab");       //7

        connect(0, 1);
        connect(1, 2);
        connect(1, 3);
        connect(2, 4);
        connect(3, 5);
        connect(4, 5);
        connect(6, 7);
    }

}
