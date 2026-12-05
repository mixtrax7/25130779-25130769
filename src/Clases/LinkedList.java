/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import javax.swing.JOptionPane;

/**
 *
 * @author aa716
 */
public class LinkedList<T> {

    //atributos
    private NodeLinkedList head;
    private NodeLinkedList tail;

    //constructors
    public LinkedList() {
        this.head = null;
        this.tail = null;
    }

    //methods get and set
    public NodeLinkedList getHead() {
        return head;
    }

    public void setHead(NodeLinkedList head) {
        this.head = head;
    }

    public NodeLinkedList getTail() {
        return tail;
    }

    public void setTail(NodeLinkedList tail) {
        this.tail = tail;
    }

    //methods
    //when is empty
    public boolean isEmpty() {

        if (this.head == null && this.tail == null) {
            return true;
        } else {
            return false;
        }
    }

    public void leftInsert(T data) {

        if (isEmpty()) {
            NodeLinkedList oNew = new NodeLinkedList(data);
            this.tail = oNew;
            this.head = oNew;

        } else {
            NodeLinkedList oNew = new NodeLinkedList(data);
            //link
            oNew.setLink(this.head);
            this.head = oNew;
        }
    }

    public void rightInsert(T data) {

        if (isEmpty()) {
            NodeLinkedList oNew = new NodeLinkedList(data);
            this.tail = oNew;
            this.head = oNew;

        } else {
            NodeLinkedList oNew = new NodeLinkedList(data);
            this.tail.setLink(oNew);
            this.tail = oNew;

        }
    }

    public T leftDelete() {
        T ret = null;

        if (!isEmpty()) {

            if (this.head == this.tail) {
                ret = (T) head.getData();
                this.head = null;
                this.tail = null;
            } else {
                ret = (T) head.getData();
                this.head = this.head.getLink();
            }

        } else {
            System.out.println("Linked List is empty, you dumbFxck");
        }
        return ret;
    }

    // para re4correr una lista se usa: aux = aux.getLink();
    //se va recorriendo y cambia de posción
    public T rightDelete() {
        T ret = null;

        if (!isEmpty()) {

            if (this.head == this.tail) {
                ret = (T) head.getData();
                this.head = null;
                this.tail = null;
            } else {
                NodeLinkedList aux = this.head;

                //ciclo para rcorrer la lista yq ueda un nodo antes del nodo tail
                while (aux.getLink() != this.tail) {
                    aux = aux.getLink();
                }
                //guardamos el dato
                ret = (T) this.tail.getData();

                //nodo tail se mueve a aux
                tail = aux;

                //nodo tail en su elace se la asigna un null
                tail.setLink(null);
            }

        } else {
            System.out.println("Linked List is empty, you dumbFxck");
        }
        return ret;
    }

    public int countNodes() {

        int cont = 0;

        if (!isEmpty()) {
            NodeLinkedList aux = this.head;
            cont = 0;

            while (aux != null) {
                aux = aux.getLink();
                cont++;
            }

        } else {
            JOptionPane.showMessageDialog(null, "Linked list is empty");

        }

        return cont;
    }
}