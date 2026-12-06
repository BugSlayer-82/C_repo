class DoublyLink{
    Node head ;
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
            head = newNode;
            return;
        }
        newNode.next = head;
        head = newNode;
    }

    /* Method to addLast */
    public void addLast(int data){
        Node newNode = new Node (data);
        if(head == null){
            head = newNode;
            return; 
        }
        Node currNode = head;
        while(currNode.next != null){
            currNode = currNode.next;
        }
        currNode.next= newNode;
        newNode.prev = currNode;
    }

    /* Method to deleteFirst */
    public void deleteFirst(){
        if(head == null){
            System.out.println("null");
            return;
        }
        if(head.next == null){

            return;
        }
    }

    /* Method to printList */
    public void printList(){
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
}


public class DoublyLinkList{
    
    public static void main(String[] args){
            DoublyLink list = new DoublyLink();
            list.addFirst(3);
            list.addFirst(2);
            list.addFirst(1);
            list.addLast(4);
            list.addLast(5);
            list.printList();
        }
}