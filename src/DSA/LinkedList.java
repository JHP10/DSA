package DSA;

public class LinkedList {
    private Node head;
    private Node tail;
    private int length =1;

    public LinkedList(int value){
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
    }

    class Node {
        int value;
        Node next;

        Node(int value){
            this.value = value;
        }
    }

    void getHead(){
        System.out.println("head: "+ head.value);
    }
    void getTail(){
        System.out.println("tail: "+ tail.value);
    }
    void getLength(){
        System.out.println("length: "+ length);
    }

    public void printList(){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void append(int value){
        Node newNode= new Node(value);
        if(length==0){  //or if(length==0)
            head = newNode;
            tail = newNode;
        }
        else{
            tail.next=newNode;
            tail = newNode;
        }
        length++;
    }

    public Node removeLast(){ // also refer notes for alternative code
        Node temp = head;
        Node pre = head;
        if(length==0){
            System.out.println("No elements to remove");
            return null;
        }
        else if (length==1) {
            temp = head;
            head = null;
            tail = null;
            length--;
        }
        else{
            while(temp.next!=null){
                pre = temp;
                temp= temp.next;
            }
            tail = pre;
            tail.next=null;
            length--;

        }
        return  temp;
    }


    public void prepend(int value){
        Node newNode = new Node(value);
       if(length==0){
           head = newNode;
           tail = newNode;
       }
       else{
//       Node temp = newNode;
       newNode.next=head;
       head = newNode;}
       length++;
    }

    public Node removeFirst(){

        if(length==0) return null;

        Node temp = head;
        head = head.next;
        temp.next = null;
        length--;
        if(length==0){
            tail = null;
        }
        return temp;
    }

    public Node get(int index){
        if(index<0 || index >=length){
            return null;
        }
        Node temp = head;
        for(int i =0; i<index;i++){
            temp = temp.next;
        }
        return temp;
    }

//    public boolean set(int index, int value){
//        if(index<0||index>length){
//            return false;
//        }
//        Node temp = head;
//        for(int i=0; i<=index; i++){
//            if(i==index){
//                temp.value=value;
//            }
//            else{temp=temp.next;}
//        }
//        return true;
//    }

    public boolean set(int index, int value){
        Node temp = get(index);
        if(temp!=null){
            temp.value=value;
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
        if(index==length){
            append(value);
            return true;
        }
        Node newNode = new Node(value);
        Node temp = get(index-1);
        newNode.next = temp.next;
        temp.next = newNode;
        length++;
        return true;
    }


    public Node remove(int index){
        if(index<0 || index >=length) return null;
        if(index==0) return removeFirst();
        if(index == length-1) return removeLast();
        Node prev = get(index-1);
        Node temp = prev.next;

        prev.next = temp.next;
        temp.next = null;
        length--;
        return  temp;

    }

    public void reverse() {
        Node temp = head;
        head = tail;
        tail = temp;

        Node after = temp.next;
        Node before =null;

        for (int i = 0; i < length; i++) {
            after = temp.next;
            temp.next=before;
            before=temp;
            temp=after;
        }
    }

    public Node findMiddleNode(){
        Node slow = head;
        Node fast = head;

        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }return slow;
    }

    public boolean hasLoop() {
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast) return true;
    } return false;
    }

    public Node findKthNode(int k) {
        Node slow = head;
        Node fast = head;
        if (k <= 0) return null;
        for (int i = 0; i < k; i++) {
            if(fast==null) return null;
            fast = fast.next;
        }
        while(fast!=null){
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }

    public void removeDuplicates(){
        Node current = head;
        while(current!=null) {
            Node runner = current;
            while (runner.next != null) {
                if (runner.next.value == current.value) {
                    runner.next = runner.next.next;
                    length--;
                } else runner = runner.next;
            }
            current = current.next;
        }
    }

    public int binaryToDecimal(){
        int decimal = 0;
        Node current = head;
        while(current!=null){
            if(current.value==0){
                decimal*= 2;
            }
            else{
                decimal = decimal*2 + 1;
            }
            current = current.next;
        }
        return decimal;
    }


    public void partitionList(int x){
        Node dummy1= new Node(0);
        Node dummy2= new Node(0);
        Node prev1 = dummy1;
        Node prev2 = dummy2;

        if(head==null){ //optional
            return;
        }

        while(head!=null){
            if(head.value<x){
                prev1.next=head;
                prev1=prev1.next;
            }else if(head.value>=x){
                prev2.next=head;
                prev2=prev2.next;
            }
            head = head.next;
        }
        prev2.next=null;
        prev1.next = dummy2.next;
        head = dummy1.next;
    }

    public void reverseBetweenOwn(int first, int second){
        Node prev = new Node(0);
        for(int i=0; i<first; i++){
            prev.next = head;
            prev=prev.next;
        }
        Node current = prev.next;
        for(int i =0; i< Math.abs(first-second); i++){
            Node toMove = current.next;
            current.next=toMove.next;
            toMove.next = prev.next;
            prev.next=toMove;
        }
    }
    public void reverseBetween(int startIndex, int endIndex){
        if(head==null) return;
        Node dummyNode = new Node(0);
        dummyNode.next = head;
        Node prev = dummyNode;
        for(int i=0; i<startIndex; i++){
            prev=prev.next;
        }
        // if(prev.next==null) return;
        Node current = prev.next;
        for(int i=0;i<endIndex-startIndex;i++){
            Node toMove = current.next;
            current.next=toMove.next;
            toMove.next = prev.next;
            prev.next=toMove;
        }
        head = dummyNode.next;
    }


    public void swapNodesinPairs(){
        if(head==null) return;
        Node first = head;
        Node dummy = new Node(0);
        dummy.next = head;
        Node prev = dummy;
        while(first!=null&& first.next!=null){
            Node second = first.next;
            first.next = second.next; // can interchange 324 and 323
            prev.next = second;
            second.next = first;
            prev = first;
            first = prev.next;
        }
        head = dummy.next;
    }


    public Node addTwoNumbers(Node l1, Node l2) {
        Node sum = new Node(0);
        Node temp = sum;
        Node value = l1;
        int reminder = 0;
        if(l1==null && l2==null) return null;
        if(l1==null)return l2;
        else if(l2==null) return l1;
        while(l1!=null && l2!=null){
            int sumVal = 0;
            Node newNode = new Node(0);
            // if(l1==null) l1.val=0;
            if(l2==null) newNode.value = l1.value + reminder;
            else if(l2==null) newNode.value = reminder + l2.value;
            else newNode.value = reminder + l1.value + l2.value;
            if(newNode.value>=10){
                newNode.value = newNode.value-10;
                reminder = 1;
            }else reminder = 0;
            sum.next = newNode;
            // if(l1.next==null) l2 = l2.next;
            // else if(l2.next==null) l1 = l1.next;
            // else if(l1!=null && l2!=null){
            l1 = l1.next;
            l2 = l2.next;
            // }
        }

        return temp;

    }




}
