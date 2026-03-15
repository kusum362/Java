import java.util.*;
public class TreeMapExample {
    public static void main(String[] args) {
        TreeMap<Integer,String> map = new TreeMap<>();
        map.put(3,"Ravi");
        map.put(1,"Anil");
        map.put(2,"Kiran");
        System.out.println(map);
        System.out.println("First Key: " + map.firstKey());
        System.out.println("Last Key: " + map.lastKey());
    }
}

