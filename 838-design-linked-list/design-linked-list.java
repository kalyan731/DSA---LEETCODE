class MyLinkedList {
    class Node {
        int val;                       
        Node next;
        Node(int val) { this.val = val; }
    }

    Node head;


    public MyLinkedList() {
        
    }
    
    public int get(int index) {
        if(index < 0 || head == null) return -1;
        Node temp = head;
        int count = 0;
        while(temp != null){
            if(count == index){
                return temp.val;
            }
            temp = temp.next;
            count++;
        }
        return -1;
        
    }
    
    public void addAtHead(int val) {
        Node newNode = new Node(val);
        newNode.next = head;
        head = newNode;
    }
    
    public void addAtTail(int val) {
        Node newNode = new Node(val);
        if(head == null){
            head = newNode;
            return;

        }
        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = newNode;
        
    }
    
    public void addAtIndex(int index, int val) {
        Node newNode = new Node(val);
        if(index == 0){
            newNode.next = head;
            head = newNode;
            return;
        }
        Node temp = head;
        int count = 0;
        while(temp != null){
            if(count == index-1){
                newNode.next = temp.next;
                temp.next = newNode;
                return;
            }
            temp= temp.next;
            count++;
        }
        
    }
    
    public void deleteAtIndex(int index) {
        if(head == null) return;
        if(index == 0){
            head = head.next;
            return;
        }
        Node temp = head;
        int count = 0;
        while(temp != null){
            if(count == index - 1){               
                if(temp.next != null){
                    temp.next = temp.next.next;
                }
                return;
            }
            temp= temp.next;
            count++;
        }
        
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */