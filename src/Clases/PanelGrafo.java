/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

/**
 *
 * @author Andre
 */
public class PanelGrafo extends javax.swing.JPanel {

    private Graph oGrafo;
    //orden de visita del ultimo DFS/BFS
    private int[] recorrido;

    public PanelGrafo(Graph oGrafo) {
        this.oGrafo = oGrafo;
        this.recorrido = null;
    }

    public void setRecorrido(int[] recorrido) {
        this.recorrido = recorrido;
        this.repaint();
    }

    //regresa en que lugar fue visitado el vertice -1 si no fue visitado
    private int posicionVisita(int v) {
        if (recorrido != null) {
            for (int i = 0; i < recorrido.length; i++) {
                if (recorrido[i] == v) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override
    //dibuja las aristas y los vertices los visitados cambian de color
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        int n = oGrafo.getCount();

        if (n == 0) {
            g2.drawString("Grafo vacio", 20, 20);
            return;
        }

        int cx = this.getWidth() / 2;
        int cy = this.getHeight() / 2;
        int radio = Math.min(cx, cy) - 45;
        int[] x = new int[n];
        int[] y = new int[n];

        //posicion de cada vertice sobre un circulo
        for (int i = 0; i < n; i++) {
            double ang = 2 * Math.PI * i / n - Math.PI / 2;
            x[i] = cx + (int) (radio * Math.cos(ang));
            y[i] = cy + (int) (radio * Math.sin(ang));
        }

        //aristas
        g2.setColor(Color.GRAY);
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (oGrafo.hasEdge(i, j)) {
                    g2.drawLine(x[i], y[i], x[j], y[j]);
                }
            }
        }

        //vertices
        for (int i = 0; i < n; i++) {
            int pos = posicionVisita(i);

            if (pos == 0) {
                //origen del recorrido
                g2.setColor(Color.ORANGE);
            } else if (pos > 0) {
                //visitado
                g2.setColor(new Color(144, 238, 144));
            } else {
                //sin visitar
                g2.setColor(new Color(173, 216, 230));
            }
            g2.fillOval(x[i] - 20, y[i] - 20, 40, 40);

            g2.setColor(Color.BLACK);
            g2.drawOval(x[i] - 20, y[i] - 20, 40, 40);
            g2.drawString(oGrafo.getName(i), x[i] - 25, y[i] + 35);

            if (pos >= 0) {
                //numero de orden de visita
                g2.drawString((pos + 1) + "", x[i] - 4, y[i] + 5);
            }
        }
    }
}
