/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Karla
 * @param <T>
 */
public class Tree<T> {

    //Atributes
    private NodeTree root;

    //Constructors
    public Tree() {
        this.root = null;
    }

    public NodeTree getRoot() {

        return root;
    }

    //Getters and setters
    public void setRoot(NodeTree root) {
        this.root = root;
    }

    //Add nodes
    public void add(T data) {
        NodeTree oNew = null;

        if (this.root == null) {
            oNew = new NodeTree(data);
            root = oNew;

        } else {

            NodeTree aux = root;
            NodeTree pre = null;
            oNew = new NodeTree(data);

            //Ciclo para dejar el nodo previous en el nodo que se va a enlazar con oNew
            while (aux != null) {
                pre = aux;

                if ((int) oNew.getData() > (int) aux.getData()) {
                    aux = aux.getRight();
                } else {
                    aux = aux.getLeft();
                }
            }//fin del while

            //enlazar oNew al nodo previous
            if ((int) oNew.getData() > (int) pre.getData()) {
                pre.setRight(oNew);
            } else {
                pre.setLeft(oNew);
            }

        }//fin del else
    } //fin del método

    //Show tree
    //preorder
    public void preorder(DefaultTableModel oModel, NodeTree root) {
        if (root == null) {
        } else {
            root.showNode(oModel);
            preorder(oModel, root.getLeft());
            preorder(oModel, root.getRight());
        }
    }

    //inorder
    public void inorder(DefaultTableModel oModel, NodeTree root) {
        if (root == null) {
        } else {
            inorder(oModel, root.getLeft());
            root.showNode(oModel);
            inorder(oModel, root.getRight());
        }
    }

    //posorder
    public void posorder(DefaultTableModel oModel, NodeTree root) {
        if (root == null) {
        } else {
            posorder(oModel, root.getLeft());
            posorder(oModel, root.getRight());
            root.showNode(oModel);
        }
    }

    public boolean isEmpty() {
        if (root == null) {
            return true;
        } else {
            return false;
        }
    }

    //150
    public NodeTree BinarySearch(int target) {

        if (!isEmpty()) {

            NodeTree aux = root;

            while (aux != null) {

                if (target == (int) aux.getData()) {
                    return aux;
                }

                if (target > (int) aux.getData()) {
                    aux = aux.getRight();
                } else {
                    aux = aux.getLeft();
                }
            }

        } else {
            JOptionPane.showMessageDialog(null, "Tree is empty.");
        }

        return null;
    }

    public int countNodes(NodeTree root, int cont) {

        if (root == null) {
            return cont;
        } else {
            cont++; //Raiz
            cont = countNodes(root.getLeft(), cont); //Sub arbol izquierdo
            cont = countNodes(root.getRight(), cont); //sub arbol derecho
            return cont;
        }
    }

    public void DeleteNode(NodeTree foundNode) {
        if (!isEmpty()) {

            NodeTree aux = this.root;
            NodeTree pre = null;

            //Ciclo
            while (aux != foundNode) {
                pre = aux;
                if ((int) foundNode.getData() > (int) aux.getData()) {
                    aux = aux.getRight();
                } else {
                    aux = aux.getLeft();
                }
            }
            //Verificar que sea un nodo hoja
            if (aux.getLeft() == null && aux.getRight() == null) {
                if (pre == null) {
                    this.root = null;
                } else if ((int) foundNode.getData() > (int) pre.getData()) {
                    pre.setRight(null);
                } else {
                    pre.setLeft(null);
                }
                //Tiene dos hijos
            } else if (aux.getRight() != null && aux.getLeft() != null) {
                NodeTree pre2 = foundNode;
                NodeTree temp = foundNode.getRight();

                while (temp.getLeft() != null) {
                    pre2 = temp;
                    temp = temp.getLeft();
                }
                //Reemplazo de datos
                aux.setData(temp.getData());
                if (pre2.getRight() == temp) {
                    pre2.setRight(temp.getRight());
                } else {
                    pre2.setLeft(temp.getRight());
                }
                //nodo con un hijo derecho
            } else if (aux.getRight() != null && aux.getLeft() == null) {
                if (pre == null) {//el nodo a eliminar es la raiz
                    root = root.getRight();
                } else if (pre.getRight() == foundNode) {
                    pre.setRight(aux.getRight());
                } else {
                    pre.setLeft(aux.getRight());
                }

                //nodo con un hijo izquierdo
            } else if (aux.getLeft() != null && aux.getRight() == null) {
                if (pre == null) {
                    root = root.getLeft();
                } else if (pre.getLeft() == foundNode) {
                    pre.setLeft(aux.getLeft());
                } else {
                    pre.setRight(aux.getLeft());
                }
            }
        } else {
            JOptionPane.showMessageDialog(null, "Tree is empty.");
        }
    }

}//fin de la clase
