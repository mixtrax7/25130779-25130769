/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

public class Node <T>{
    
    //atributosz
    private T data;
    private Node link;
    
    //constructors
    public Node (T _data){
        this.data = _data;
        this.link = null;
    }
    
    //methods getters y setters

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Node getLink() {
        return link;
    }

    public void setLink(Node link) {
        this.link = link;
    }
    
    
    
}