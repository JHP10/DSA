package DSA.StackAndQueue;

public class Stack {
    private Node top;
//    private Node bottom;  // no need of bottom
    private int height;

    public Stack(int value){
        Node newNode = new Node(value);
        top = newNode;
        height = 1;
    }


    class Node{
        int value;
        Node next;

        Node(int value){
            this.value = value;
        }
    }

    public void printStack(){
        Node temp = top;
        while(temp!=null){
            System.out.println(temp.value);
            temp = temp.next;
        }
    }

    public void getTop(){
        System.out.println("Top: "+top.value);
    }
    public void getHeight(){
        System.out.println("Height: "+height);
    }

    public void push(int value){
        Node newNode = new Node(value);
        if(top==null) top = newNode;
        else{
            newNode.next=top;
            top=newNode;
        }
        height++;
    }

    public Node pop(){
        if(top==null) return null;
        Node temp = top;
        top = top.next;
        temp.next = null;
        height--;
        return temp;
    }




}
