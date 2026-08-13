package DSA.StackAndQueue;

public class Main {

    public static void main(String[] args) {
        Stack myStack = new Stack(2);
        myStack.getTop();
        myStack.getHeight();
        myStack.printStack();

        myStack.push(1);
        System.out.println("after push");
        myStack.printStack();
    }
}
