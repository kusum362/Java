import java.util.*;
public class HashtableExample {
    public static void main(String[] args) {
        Hashtable<Integer,String> table = new Hashtable<>();
        table.put(1,"Ravi");
        table.put(2,"Kiran");
        table.put(3,"Anil");
        System.out.println(table);
        System.out.println("Value for key 2: " + table.get(2));
        table.remove(3);
        System.out.println(table);
    }
}


