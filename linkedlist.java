class linkedlist {
   Node head;
   int size=0;
  
     class Node{
        int data;
         Node next;

       Node(int data){
        this.data=data;
        this.next=null;
       }
    }
    // to adding in first

     public void addFirst(int data){
        Node newNode = new Node(data);
        if(head==null){
            head = newNode;
            return;

        }
        newNode.next=head;
        head=newNode;
        size++;

     }

     // for print list

     public  void PrintList(){
        Node temp=head;
        if(temp==null){
            System.out.println("list is empty");
        }
        while(temp!=null){
            System.out.print(temp.data+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
     }

    // to adding last

     public void addLast(int data){
        Node newNode = new Node(data);
        Node currNode=head;
        if(head==null){
            head=newNode;
            return;
        }
        while(currNode.next!=null){
            currNode = currNode.next;
        }
        currNode.next=newNode;
        size++;

     }
        // for deleting first node

     public void deleteFirst(){
        if(head==null){
            System.out.println("list is empty");
            return;
        }
      
        head=head.next;
        size--;
     }
    public void deleteLast(){
        Node SecondLast = head;
        Node Last = head.next;
        if(head==null){
            System.out.println("List is empty");
        }
        while(Last.next!=null){
            Last=Last.next;
            SecondLast=SecondLast.next;

        }
        SecondLast.next=null;
    }
    
    // for print the size of list

    public int PrintSize(){
     return size;
    }

    public static void main(String args[]){
        linkedlist list = new linkedlist();
        list.addFirst(1);
        list.addFirst(3);
        list.PrintList();
        list.addLast(2);
        list.addLast(0);
        list.PrintList();
        System.out.println("size of the list : "+list.PrintSize());
        list.deleteFirst();
        list.PrintList();
        list.deleteLast();
        list.PrintList();
      System.out.println("size of the list : "+list.PrintSize());
    }
}