class DoublyLink{
    Node head ;
    Node tail;
    class Node {
        int data;
        Node next;
        Node prev;
        Node(int data){
            this.data = data;
            this.next = null;
            this .prev = null;
        }
    }

    /* Method to add First */
    public void addFirst(int data){
        Node newNode = new Node(data);
        if(head == null){
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    /* Method to addLast */
    public void addLast(int data){
        Node newNode = new Node (data);
        if(head == null){
            head = tail = newNode;
            return; 
        }
        newNode.prev = tail; // point the prev of newNode to tail
        tail.next = newNode;  // point the next of currTail to newNode 
        tail = newNode;

    }

    /* Method to deleteFirst */
    public void deleteFirst(){
        if(head == null){
            System.out.println("null");
            return;
        }
        if(head == tail){ // only one node in the list
            head = tail = null;
            return;
        }
        head = head.next; // move the head of currNode to next of head
        head.prev = null; // point the prev of currNode to null
    }

    /* Method to deleteLast */
    public void deleteLast(){
        if(head == null){
            System.out.println("null");
            return;
        }
        if(head == tail){
            head = tail = null;
            return;
        }
        tail = tail.prev;
        tail.next = null;
    }

    /* Method to printList from front */
    public void printForward(){
        if(head == null){
            System.out.println("List is empty ...!");
            return;
        }
        Node currNode = head;
        while(currNode != null){
            if(currNode.next != null){
                System.out.print(currNode.data + " <--> ");
            }else{
                System.out.print(currNode.data+ " --> ");
            }
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    /* Method to printList form Rear */
     public void printBackward(){
        if(tail == null){
            System.out.println("List is empty ...!");
            return;
        }
        Node currNode = tail;
        while(currNode != null){
            if(currNode.prev != null){
                System.out.print(currNode.data + " <--> ");
            }else{
                System.out.print(currNode.data+ " --> ");
            }
            currNode = currNode.prev;
        }
        System.out.println("null");
    }
}


public class DoublyLinkList{
    public static void main(String[] args){
            DoublyLink list = new DoublyLink();
            list.addFirst(3);
            list.addFirst(2);
            list.addFirst(1);
            list.addLast(4);
            list.addLast(5);
            list.printForward();
            list.printBackward();
            list.deleteFirst();
            list.deleteFirst();
            list.printForward();
            list.printBackward();
            list.deleteLast();
            list.deleteLast();
            list.printForward();
            list.printBackward();

        }
}