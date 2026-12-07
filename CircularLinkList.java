class CircularList{
    Node head ;
    Node tail;
    class Node{
        int data;
        Node next;
        Node(int data){
            this.data = data;
            this.next = null;
        }
    }

    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            head.next = head;
            return;
        }
        newNode.next = head;
        head = newNode;
        tail.next = head;   
    }

    public void addLast(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            head.next = head;
            return;
        }
        tail.next = newNode;
        tail = newNode;
        tail.next = head;
    }

    public void deleteFirst(){
        if(head == null){
            System.out.println("list is empty ..!");
            return;
        }
        if(head == tail){
            head = tail = null;
            return;
        }
        head = head.next;
        tail.next = head;
    }

    public void deleteLast(){
        if(head == null){
            System.out.println("list is empty ..!");
            return;
        }
        if(head == tail){
            head = tail = null;
            return;
        }
        Node currNode = head;
        while(currNode.next != tail){
            currNode = currNode.next;
        }
        tail = currNode;
        tail.next = head;
    }

    public void printList(){
        if(head == null){
            System.out.println("null");
            return;
        }
        Node currNode = head;
        do{
                System.out.print(currNode.data + " --> ");
                currNode = currNode.next;
        }while(currNode != head);
        System.out.println(currNode.data);
    }
}

public class CircularLinkList {
    public static void main(String []args){

        CircularList list = new CircularList();
        list.addFirst(3);
        list.addFirst(2);
        list.addFirst(1);
        list.addLast(4);
        list.addLast(5);
        list.printList();
        list.deleteFirst();
        list.deleteFirst();
        list.deleteFirst();
        list.deleteLast();
        list.deleteLast();
        list.printList();
    }
}
