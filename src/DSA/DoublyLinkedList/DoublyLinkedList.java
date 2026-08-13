package DSA.DoublyLinkedList;

import DSA.LinkedList;

public class DoublyLinkedList {
    private Node head;
    private Node tail;
    private int length;

    class Node {
        int value;
        Node next;
        Node prev;

        Node(int value) {
            this.value = value;
        }
    }

    public DoublyLinkedList(int value){
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length = 1;
    }

    public void printList() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.value);
            temp = temp.next;
        }
    }


    public void getHead() {
        if (head == null) {
            System.out.println("Head: null");
        } else {
            System.out.println("Head: " + head.value);
        }
    }

    public void getTail() {
        if (head == null) {
            System.out.println("Tail: null");
        } else {
            System.out.println("Tail: " + tail.value);
        }
    }

    public void getLength() {
        System.out.println("Length: " + length);
    }

    public void append(int value){
        Node newNode = new Node(value);
        if(length==0){
            head = newNode;
            tail = newNode;
//            length++;
        }
        else{
            tail.prev=tail; //interchangable with 63
            tail.next = newNode;
            tail = tail.next;
//            length++;

        }
        length++;
    }

    public Node removeLast() {

        if (length == 0) return null;
        Node temp = tail;
        if (length == 1) {
            head = null;
            tail = null;
        } else {
            tail = tail.prev;
            tail.next = null;
            temp.prev = null;
        }
        length--;
        return temp;
    }

    public void prepend(int value){
        Node newNode = new Node(value);
        if(length==0){
            head = newNode;
            tail = newNode;
        }
        else{
            newNode.next=head;
            head.prev=newNode;
            head = head.prev;
        }
        length++;

    }

    public Node removeFirst(){
        if(length==0) return null;
        Node temp = head;
        if(length==1){
            head = null;
            tail=null;}
        else{
            head = head.next;
            head.prev = null;
            temp.next = null;
        }
        length--;
        return temp;

    }

    public Node get(int index){  // LL get also works fine but this is more efficient
        if(index<0 || index>length-1) return null;
        Node temp = head;
        if(index<length/2){
            for(int i=0; i<index; i++){
                temp=temp.next;
            }}
        else{
            temp = tail;
            for(int i=length-1;i>index;i--){
                temp = temp.prev;
            }
        }

        return temp;

    }


    public boolean set(int index,int value){
        Node temp = get(index);
        if(temp!=null){
            temp.value = value;
            return true;
        }
        return false;
    }


    public boolean insert(int index, int value){
        if(index<0 || index>length) return false;

        if(index==0){
            prepend(value);
            return true;
        }
        if(index==length) {
            append(value);
            return true;
        }
        Node newNode = new Node(value);
        Node before = get(index-1);
        Node after = before.next;
        newNode.next = after;
        newNode.prev = before;
        before.next = newNode;
        after.prev = newNode;
        length++;
        return true;
    }

    public Node remove(int index){
        if(index<0 || index>=length) return null;
        if(index==0) return removeFirst();
        if(index==length-1) return removeLast();

        Node temp = get(index);
        temp.next.prev =temp.prev;
        temp.prev.next = temp.next;
        temp.next=null;
        temp.prev=null;
        length--;
        return temp;
    }

    public boolean isPalindrome(){ // we can use forward and backward instead of head and tail;
        if(head==null) return true;
        for(int i=0; i<length/2;i++){
            if(head.value!=tail.value){
                return false;
            }
            head =head.next;
            tail = tail.prev;
        }
        return true;
    }

    public void reverse(){
        Node current = head;
        Node temp = new Node(0);
        while(current!=null){
            temp = current.prev;
            current.prev = current.next;
            current.next = temp;
            current = current.prev;
        }
        temp = head;
        head = tail;
        tail = temp;
    }

    public void partitionList(int x) {
        if(head==null) return;
        Node dummy1 = new Node(0);
        Node dummy2 = new Node(0);
        Node p1= dummy1;
        Node p2=dummy2;
        Node current = head;
        while(current!=null){
            if(current.value<x){
                p1.next=current;
                current.prev = p1;
                p1 = current;
            }
            else{
                p2.next=current;
                current.prev = p2;
                p2 = current;
            }
            current = current.next;
        }
        p2.next = null;
        p1.next = dummy2.next;
        if(dummy2.next!=null){
            dummy2.next.prev = p1;
        }
        head = dummy1.next;
        if(head!=null){
            head.prev=null;
        }

        //   +===================================================+
        //   |               WRITE YOUR CODE HERE                |
        //   | Description:                                      |
        //   | - Partitions a doubly linked list around a value  |
        //   |   `x`.                                            |
        //   | - Nodes with values less than `x` come before     |
        //   |   nodes with values greater than or equal to `x`. |
        //   |                                                   |
        //   | Behavior:                                         |
        //   | - Uses two dummy nodes to build two sublists:     |
        //   |   one for < x, one for >= x.                      |
        //   | - Traverses the list, linking nodes to the        |
        //   |   appropriate sublist and updating prev pointers. |
        //   | - Joins the two sublists together.                |
        //   | - Updates the head and resets head.prev to null.  |
        //   +===================================================+
    }

    public void reverseBetween(int startIndex, int endIndex) {
        if(head==null) return;
        if(startIndex==endIndex) return;
        Node dummy = new Node(0);
        dummy.next = head;
        head.prev = dummy;
        Node prev = dummy;
        for(int i=0;i<startIndex;i++){
            prev = prev.next;
        }
        Node current= prev.next;
        for(int i=0; i<endIndex-startIndex;i++){
            Node toMove = current.next;
            current.next = toMove.next;
            if(toMove.next!=null){
                toMove.next.prev = current;
            }
            toMove.next=prev.next;
            prev.next.prev = toMove;
            prev.next = toMove;
            toMove.prev=prev;
        }
        head =dummy.next;
        head.prev=null;

        //   +===================================================+
        //   |               WRITE YOUR CODE HERE                |
        //   | Description:                                      |
        //   | - Reverses a portion of a doubly linked list      |
        //   |   between two indices (inclusive range).          |
        //   | - Only nodes between startIndex and endIndex are  |
        //   |   reversed in place.                              |
        //   |                                                   |
        //   | Behavior:                                         |
        //   | - A dummy node simplifies handling edge cases.    |
        //   | - `prev` is positioned just before the reversal.  |
        //   | - Nodes are relocated one at a time to reverse    |
        //   |   their order within the specified segment.       |
        //   | - All `next` and `prev` pointers are correctly    |
        //   |   updated to maintain list integrity.             |
        //   | - The head pointer is reset at the end.           |
        //   +===================================================+
    }
    public void swapPairs(){
        if(head==null) return;

        Node dummy = new Node(0);
        dummy.next = head;
        head.prev = dummy;
        Node prevNode = dummy;
        while(head!=null && head.next!=null){
            Node firstNode = head;
            Node secondNode = head.next;
            prevNode.next=secondNode;
            firstNode.next=secondNode.next;
            secondNode.next = firstNode;

            secondNode.prev = prevNode;
            firstNode.prev=secondNode;
            if(firstNode.next!=null){
                firstNode.next.prev = firstNode;
            }
            head = firstNode.next;
            prevNode = firstNode;
        }

        head = dummy.next;
        if(head!=null){
            head.prev = null;}
    }




}
