public class SinglyLinkedList{

    public class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }

    public Node head=null;
    public Node tail=null;

    public void addNode(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            tail=newnode;
        }
        else{
            tail.next=newnode;
            tail=newnode;
        }
    }

    public void display(){
        if(head==null){
            System.out.print("Empty");
            return;
        }
        Node cur=head;
        while(cur!=null){
            System.out.print(cur.data + " ");
            cur=cur.next;
        }
    }

    public Node insertBeginning(int data){
        Node newnode=new Node(data);
        newnode.next=head;
        head=newnode;
        return head;
    }

    public void insertEnd(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            return;
        }
        Node temp=head;
        while(temp.next!=null)
            temp=temp.next;
        temp.next=newnode;
    }

    public void insertAfter(int n,int data){
        int size=calcSize(head);

        if(n<1 || n>size){
            System.out.print("cant insert");
            return;
        }

        Node newnode=new Node(data);
        Node temp=head;

        while(--n>0){
            temp=temp.next;
        }

        newnode.next=temp.next;
        temp.next=newnode;
    }

    public int calcSize(Node cur){
        int a=0;
        Node temp=cur;
        while(temp!=null){
            a++;
            temp=temp.next;
        }
        return a;
    }
    public void deleteBeginning(){
        if(head==null){
            System.out.print("Cant delete");
            return;
        }
        head=head.next;
    }
    public void deleteEnd(){
        if(head==null){
            System.out.print("Cant delete");
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;

    }
public void deleteAt(int pos){

    if(head == null){
        System.out.println("List is empty");
        return;
    }
    if(pos == 1){
        head = head.next;

        if(head == null){
            tail = null;
        }
        return;
    }

    Node temp = head;

    for(int i = 1; i < pos - 1; i++){
        if(temp == null || temp.next == null){
            System.out.println("Invalid position");
            return;
        }
        temp = temp.next;
    }

    if(temp.next == null){
        System.out.println("Invalid position");
        return;
    }

    if(temp.next == tail){
        tail = temp;
    }

    temp.next = temp.next.next;
}
public void deleteBefore(int pos){

    if(head == null){
        System.out.println("List is empty");
        return;
    }

    if(pos <= 1){
        System.out.println("No node exists before position " + pos);
        return;
    }

    // If deleting node before position 2
    if(pos == 2){
        head = head.next;

        if(head == null){
            tail = null;
        }
        return;
    }

    Node temp = head;

    for(int i = 1; i < pos - 2; i++){
        if(temp.next == null){
            System.out.println("Invalid position");
            return;
        }
        temp = temp.next;
    }
    if(temp.next == null || temp.next.next == null){
        System.out.println("Invalid position");
        return;
    }
    if(temp.next == tail){
        tail = temp;
    }

    temp.next = temp.next.next;
}
public void deleteAfter(int pos){
    if(head == null){
        System.out.println("List is empty");
        return;
    }

    Node temp = head;

    for(int i = 1; i < pos; i++){
        if(temp == null){
            System.out.println("Invalid position");
            return;
        }
        temp = temp.next;
    }

    if(temp == null || temp.next == null){
        System.out.println("Invalid position");
        return;
    }

    if(temp.next == tail){
        tail = temp;
    }

    temp.next = temp.next.next;
}
    public static void main(String[] args){
        SinglyLinkedList sl=new SinglyLinkedList();
        sl.addNode(1);
        sl.addNode(2);
        sl.addNode(3);
        sl.addNode(4);
        sl.addNode(5);
        sl.insertEnd(8);
        sl.insertAfter(2,9);
        sl.deleteBeginning();
        sl.deleteAt(3);
        sl.display();
    }
}