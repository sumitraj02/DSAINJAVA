// Ava is managing a sorted data set stored in a singly linked list and needs to remove all nodes with duplicate values, leaving only distinct numbers. She wants to update the list to contain only unique elements from the original data. 



// Help Ava write a program that removes duplicates and returns the modified singly linked list.



// Example 1



// Input:

// 7

// 1 2 3 3 4 4 5

// Output: 

// 1 2 5 



// Example 2



// Input:

// 5

// 1 1 1 2 3

// Output:

// 2 3 

// You are using Java
import java.util.*;

class duplicatlinkedlist {
    static class Node{
        int data;
        Node next;
        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static Node delete(Node head){
        Node dummy = new Node(0);
        dummy.next=head;
        Node prev=dummy;
        while(head!=null){
            boolean dup=false;
            while(head.next!=null&&head.data==head.next.data){
                dup=true;
                head=head.next;
            }
            if(dup){
                prev.next=head.next;
            }else{
                prev=prev.next;
            }
            head=head.next;
        }
        return dummy.next;
    }
    public static void printlist(Node head){
        Node curr=head;
        while(curr!=null){
            System.out.println(curr.data);
            if(curr.next!=null){
                System.out.println(" ");
            }
            curr=curr.next;
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n= sc.nextInt();
        Node head=null,tail=null;
        for(int i=0;i<n;i++){
            int val=sc.nextInt();
            Node newNode = new Node(val);
            if(head==null){
                head=newNode;
                tail=head;
            }else{
                tail.next=newNode;
                tail=tail.next;
            }
        }
        head=delete(head);
        printlist(head);
    }    
}
