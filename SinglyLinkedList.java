/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package linkedList;

/**
 *
 * @author ASUS
 */
public class SinglyLinkedList {
    ListNode head;
    ListNode tail;
    int size;

    public SinglyLinkedList() {
        head=tail=null;
        size=0;
    }
    
    public void addLast(int data){
        ListNode newNode=new ListNode(data);
        //TH1 LL=NULL
        if(tail==null)
        {
            head=tail=newNode;
        }
        else //TH2 LL #NULL
        {
            newNode.next=tail;
            tail=newNode;
        }
        size++;
    }
    
}
