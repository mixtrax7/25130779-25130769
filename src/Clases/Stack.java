/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import javax.swing.JOptionPane;

/**
 *
 * @author Alejandra Betancourt Jimenez 25130769
 */
public class Stack<T> {

    //atributes
    private T[] array;
    private int top;

    //constructors
    public Stack(int size) {
        array = (T[]) new Object[size];
        top = -1;
    }

    //getters and setters
    public T[] getArray() {
        return array;
    }

    public void setArray(T[] array) {
        this.array = array;
    }

    public int getTop() {
        return top;
    }

    public void setTop(int top) {
        this.top = top;
    }

    //methods
    public boolean isFull() {

        if (top == array.length - 1) {
            return true;
        }
        return false;
    }

    public boolean isEmpty() {

        if (top == -1) {
            return true;
        }
        return false;
    }

    public void push(T object) {

        if (!isFull()) {

            array[++top] = object;

        } else {
            System.out.println("Stack's full");
        }
    }

    public T pop() {

        T ret = null;

        if (!isEmpty()) {
            //primero guardo y luego decremento
            ret = array[top--];

        } else {
            System.out.println("Stack's empty");
        }
        return ret;
    }

    public T showTop() {
        T elem = null;
        if (!isEmpty()) {
            elem = pop();
            push(elem);
        } else {
            JOptionPane.showMessageDialog(null, "Stack's empty");
        }
        return elem;
    }

}
