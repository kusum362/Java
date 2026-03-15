import java.util.ArrayList;
public class ArrayListExample {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Ravi");
        students.add("Kiran");
        students.add("Anil");
        System.out.println("Students: " + students);
        System.out.println("First Student: " + students.get(0));
        students.set(1, "Mahesh");
        students.remove("Anil");
        System.out.println("Contains Ravi? " + students.contains("Ravi"));
       System.out.println("Size: " + students.size());
        System.out.println("Final List: " + students);
    }
}
