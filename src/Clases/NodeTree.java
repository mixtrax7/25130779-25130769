/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Karla
 * @param <T>
 */
public class NodeTree <T> {
    //Atributes
    private T data;
    private NodeTree left;
    private NodeTree right;
    
    //Constructors
    public NodeTree(T data){        
        this.data = data;
        this.left = null;
        this.right = null;                
    }
    
    //Getters and setters
    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public NodeTree getLeft() {
        return left;
    }

    public void setLeft(NodeTree left) {
        this.left = left;
    }

    public NodeTree getRight() {
        return right;
    }

    public void setRight(NodeTree right) {
        this.right = right;
    }
    
    public void showNode(DefaultTableModel oModel){        
        oModel.addColumn(" ");
        int col = oModel.getColumnCount()-1;
        oModel.setValueAt(data, 0, col);
    }
}
