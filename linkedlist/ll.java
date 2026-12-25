package linkedlist;

public class ll {

    private Node head;
    private Node tail;
    private int size;
    public ll() {
        this.size = 0;
    }
    
    public void insertfirst(int data){
        Node node = new Node(data,head);
        node.next = head;
        head = node;

        if(tail==null){
            tail = head;
        }
        size++;
    }

    public void insertlast(int data){//time complexity is o(1) because we are using tail pointer
        if(tail==null){
            insertfirst(data);
            return;
        }
        Node node = new Node(data,null);
        tail.next = node;
        tail = node;
        size++;
    }

    //if we want to insert at a specific index then we have to traverse the linked list to that index and then insert the node at that index. So time complexity is o(n)

    public void insert(int data,int index){
        if(index==0){
            insertfirst(data);
            return;
        }

        if(index==size){
            insertlast(data);
            return;
        }
        Node temp = head;
        for(int i=1;i<index;i++){
            temp = temp.next;
        }
        Node node = new Node(data,temp.next);
        temp.next = node;
        size++;
    }
public void display() {
    Node temp = head;

    while (temp != null) {
        System.out.print(temp.data + " -> ");
        temp = temp.next;
    }

    System.out.println("END");
}

    private class Node {
        private int data;
        private Node next;

          public Node(int data, Node next) {
       this.data = data;
         this.next = next;

    }

    }
}
