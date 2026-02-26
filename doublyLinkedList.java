class NodeD{
    int data;
    NodeD next;
    NodeD prev;
    NodeD(int data){
        this.data = data;
        next = null;
        prev = null;
    }
}

public class doublyLinkedList{
    // ===================== Forward Print List using Loop =======================
    static void printListLoop(NodeD head){
        NodeD curr = head;
        while(curr!= null){
            System.out.print(curr.data + " ");
            curr = curr.next;
            }
        }

        // ======================== Forward Print List using Recursion ====================
    static void printListUsingRecursion(NodeD head){
        if(head == null){
            return;
        }
        NodeD curr = head;
        System.out.println(head.data + " ");
        curr = head.next;
        printListUsingRecursion(curr);
    }
    //  ============================= Backward Print List using Loops ==========================
    static void printListBackwardLoop(NodeD tail){
        NodeD curr = tail;
        while ( curr != null){
            System.out.println(curr.data + " ");
            curr = curr.prev;
        }
    }
    //  ============================= Backward Print List using Recursion ===========================
    static void printListBackwardRecursion(NodeD tail){
        if(tail == null){
            return;
        }
        NodeD curr = tail;
        System.out.println(curr.data + " ");
        curr = curr.prev;
        printListBackwardRecursion(curr);
    }

    // ================================== Insert At First ==========================================
    static NodeD insertAtFirst(NodeD head , int value){
        NodeD new_Node = new NodeD(value);
        new_Node.next = head;
        if(head != null){
            head.prev = new_Node;
        }
        return new_Node;
    }

    // ================================== Insert At End ==========================================
    static void insertAtEnd(NodeD head , int value){
        NodeD new_Node = new NodeD(value);
        if(head == null){
            head = new_Node;
        }
        else{ 
            NodeD curr = head;
            while(curr.next != null){
                curr = curr.next;
            }
            curr.next = new_Node;
            new_Node.prev = curr;
    }
        
    }

    //  ====================================== Insert At Specific Position ===================================
    static void insertAtPosition(NodeD head , int pos , int value){
        NodeD new_Node = new NodeD(value);
        if(pos == 1){
            insertAtFirst(head , pos);
        }
        else if(head == null){
            head = new_Node;
        }
        else{ 
             NodeD curr = head;
             for(int i = 1 ; i < pos -1 && curr != null; i++){
                 curr = curr.next;
             }
             if(curr == null){
                return;
             }
             new_Node.next = curr.next;
             new_Node.prev = curr;
             curr.next = new_Node;
             if( new_Node.next != null){
                curr.next.prev = new_Node;
             }
    }

}

//  ================================= Delete from start =====================================
static NodeD deleteFromStart(NodeD head){
    if(head == null){
        return head;
    }
    head = head.next;
    head.prev = null;
    return head;
}
//  ================================= Delete from end =====================================
static NodeD deleteFromEnd(NodeD head){
    if(head == null){
        return head;
    }
    if(head.next == null){
        return null;
    }
    NodeD curr = head;
    while(curr.next != null){
        curr = curr.next;
}
   if(curr.prev != null){
    curr.prev.next = null;
   }
   return head;
}
//  ================================= Delete from Specific position =====================================
static NodeD deleteFromPosition(NodeD head , int pos){
    if(head == null){
        return head;
    }
    NodeD curr= head;
    for(int i = 1 ; i < pos - 1 && curr != null ; i++){
        curr = curr.next;
    }
    if(curr == null){
        return head;
    }
    if (curr.prev != null)
            curr.prev.next = curr.next;

        if (curr.next != null)
            curr.next.prev = curr.prev;

    
        if (head == curr)
            head = curr.next;
        
        curr = null; 
        return head;

}
public static void main(String[] args) {
        NodeD head = new NodeD(40);
        NodeD second = new NodeD(50);
        NodeD third = new NodeD(60);
        head.next = second;
        second.prev = head;
        second.next = third;
        third.prev = second;
        System.out.println("Real List:- ");
        printListLoop(head);
        System.out.println();
        System.out.println("After adding two values at start:- ");
        head = insertAtFirst(head , 20);
        head = insertAtFirst(head, 10);
        printListLoop(head);
        System.out.println();
        System.out.println("After adding two values at end:- ");
        insertAtEnd(head, 70);
        insertAtEnd((head), 80);
        printListLoop(head);
        System.out.println();
        System.out.println("Enter 30 at position 3: ");
        insertAtPosition(head , 3 , 30);
        printListLoop(head);
        System.out.println();
        System.out.println("Delete from start");
        head = deleteFromStart(head);
        printListLoop(head);
        System.out.println();
        System.out.println("Delete from end");
        head = deleteFromEnd(head);
        printListLoop(head);
        System.out.println();
        System.out.println("Delete from Position");
        head = deleteFromPosition(head , 5);
        printListLoop(head);
    }
}