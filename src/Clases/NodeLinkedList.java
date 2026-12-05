/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

public class NodeLinkedList <T>{
    
    //atributosz
    private T data;
    private NodeLinkedList link;
    
    //constructors
    public NodeLinkedList (T _data){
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

    public NodeLinkedList getLink() {
        return link;
    }

    public void setLink(NodeLinkedList link) {
        this.link = link;
    }
    
    
    
}