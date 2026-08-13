package DSA;

public class Main {
    public static void main(String[] args) {
        LinkedList linkedList = new LinkedList(4);
        linkedList.getHead();
        linkedList.getTail();
        linkedList.getLength();
        linkedList.printList();
        linkedList.append(2);
        linkedList.printList();
        linkedList.append(3);
        linkedList.printList();
        linkedList.append(5);

        System.out.println("removed last: "+ linkedList.removeLast().value);
        System.out.println("removed last: "+linkedList.removeLast().value);
        System.out.println("removed last: "+linkedList.removeLast().value);
        System.out.println("removed last: "+linkedList.removeLast().value);
        System.out.println("removed last: "+linkedList.removeLast());

        linkedList.append(5);
        linkedList.prepend(6);
        linkedList.prepend(1);
        System.out.println("prepend print: ");
        linkedList.printList();
        System.out.println("remove first :" + linkedList.removeFirst().value);

        linkedList.printList();
        System.out.println("remove first :" + linkedList.removeFirst().value);
        System.out.println("remove first :" + linkedList.removeFirst().value);
        System.out.println("remove first :" + linkedList.removeFirst());


        linkedList.append(1);
        linkedList.append(2);
        linkedList.append(3);

        System.out.println( "LL get " + linkedList.get(0).value + "\n");
        linkedList.set(2,5);
        System.out.println( "LL get after set " + linkedList.get(2).value + "\n");

        LinkedList insertLL = new LinkedList(0);
        insertLL.append(2);
        insertLL.insert(1,3);
        System.out.println("printing inserted value");
        insertLL.printList();

        LinkedList removetLL = new LinkedList(0);
        removetLL.append(2);
        removetLL.append(3);
        removetLL.printList();
        System.out.println("remove LL");
        removetLL.remove(2);
        removetLL.printList();

        LinkedList reverseLL = new LinkedList(0);
        reverseLL.append(1);
        reverseLL.append(2);
        reverseLL.append(3);
        System.out.println("printing before Reverse");
        reverseLL.printList();
        System.out.println("printing after Reverse");
        reverseLL.reverse();
        reverseLL.printList();

        LinkedList removeDupe = new LinkedList(1);
        removeDupe.append(4);
        removeDupe.append(4);
        removeDupe.append(3);
        removeDupe.append(6);
        removeDupe.append(2);
        removeDupe.append(3);
//        removeDupe.append(5);
//        System.out.println(removeDupe.removeDuplicates());
        removeDupe.printList();
        System.out.println("partitionList");
        removeDupe.partitionList(4);
        removeDupe.printList();

        LinkedList reverseBtw = new LinkedList(1);
        reverseBtw.append(2);
        reverseBtw.append(3);
        reverseBtw.append(4);
        reverseBtw.append(5);
        reverseBtw.reverseBetweenOwn(0,0);
        reverseBtw.reverseBetween(0,0);
        System.out.println("reverse between LL");
        reverseBtw.printList();

        LinkedList swapNodesInPairs = new LinkedList(1);
        swapNodesInPairs.append(2);
        swapNodesInPairs.append(3);
        swapNodesInPairs.append(4);
        swapNodesInPairs.append(5);
        swapNodesInPairs.append(6);
        System.out.println("swap nodes in pairs");
        swapNodesInPairs.swapNodesinPairs();
        swapNodesInPairs.printList();

        LinkedList l1 = new LinkedList(9);
        l1.append(9);
        l1.append(9);
        l1.append(9);
        l1.append(9);
        l1.append(9);
        l1.append(9);

        LinkedList l2 = new LinkedList(9);
        l2.append(9);
        l2.append(9);
        l2.append(9);

        System.out.println("sum of two nodes");
//        swapNodesInPairs.addTwoNumbers(l1,l2);



    }


}
