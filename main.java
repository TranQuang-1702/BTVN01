/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package linkedList;

/**
 *
 * @author ASUS
 */
public class main {
    public static void main(String[] args) {
        SinglyLinkedList linkedList1=new SinglyLinkedList();
        linkedList1.addLast(3);
        linkedList1.addLast(5);
        System.out.println("head cua linkedList la: "+linkedList1.head.value);
        System.out.println("tail cua linkedList la: "+linkedList1.tail.value);
        System.out.println("size: "+linkedList1.size);
    }
    
}
