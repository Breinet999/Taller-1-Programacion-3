import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class DemoColection {
    public static void main(String[] args) {
        Manager manager = new Manager();

        // ArrayList<String> listName = new ArrayList();

        List<People> listName = new LinkedList();

        listName.add("MMMMMM");
         listName.add("AAAAA");
        listName.add("Pedro");

        Collections.sort(listName);

        for (People name : listName) {
            System.out.println(name);
        }
        // ordenar un objeto con organizacion adentro
        // sea cualquier estructura 
    }
    
}
