package DSA.hashTable;

public class Main {
    static void main() {

        HashTable ht = new HashTable();

        ht.printTable();

        ht.set("nail2",100);
        ht.set("tile",50);
        ht.set("lumber",80);

        ht.set("bolts",200);
        ht.printTable();
        System.out.println(ht.get("bolts"));
        System.out.println(ht.get("lumber"));
        System.out.println(ht.keys());
    }
}
