package pack2;
import pack1.NumberFile;
public class MainClass {
    public static void main(String[] args) {
        try {
            NumberFile obj = new NumberFile();
            obj.separateNumbers();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}

