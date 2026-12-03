/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import javax.swing.JOptionPane;

/**
 *
 * @author aa715
 */
public class Queue<T> {

    //attributes
    public int front;
    public int rear;
    public T array[];

    //constructores
    public Queue(int size) {

        if (size > 0) {
            front = -1;
            rear = -1;
            array = (T[]) new Object[size];

        } else {
            System.out.println("EHH, ESTA MAAL (QUEUE NEEDS AT LEAST 2 OBJECTS)");
        }

    }

    //METHODS
    public boolean isEmpty() {
        if (front == -1) {
            return true;
        } else {
            return false;
        }

    }

    public boolean isFull() {
        if (front == 0 && rear == array.length - 1) {
            return true;
        } else if (rear == front - 1) {
            return true;
        } else {
            return false;
        }

    }

    public void insert(T objT) {

        if (!isFull()) {

            if (isEmpty()) { //cuando es vacia y esz el primer objeto
                front = 0;
                rear = 0;
            } else if (rear == array.length - 1 && front > 0) { //cuando se hace circular
                rear = 0;
            } else { //cuando es cola simple 
                rear++;
            }
            array[rear] = objT;

        } else {
            System.out.println("Queue is full.");

        }

    }

    public T delete() {

        T objRet = null;

        if (!isEmpty()) {

            if (front == rear) {
                objRet = array[front];
                front = -1;
                rear = -1;
            } else if (front == array.length - 1) { //cuando la cola es circular
                objRet = array[front];
                front = 0;
            } else { //cola normal
                objRet = array[front];
                front++;
            }

        } else {
            System.out.println("Queue is empty.");
        }

        return objRet;
    }

    public int size() {
        if (isEmpty()) {
            return 0;
        } else if (front > rear) {
            return (array.length - (front - rear - 1));
        } else {
            return (rear - front) + 1;
        }
    }
}