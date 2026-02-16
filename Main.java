import java.lang.reflect.Array;

public class Main {

    public static void main(String[] args) {

       Manager manager = new Manager();

       for(int i = 0; i <10; i++){
            manager.addFinal("Hola "+ i);
       }

       manager.showList();

    //    investigar estrcuturas de datos y como usarlos en 
    //    algoritmos para java 
    // empezar a revisar como optimizar el codigo y como usarlo en algoritmos de ordenamiento y busqueda
    // quitando if y usando operadores ternarios
    // libro codigo limpio ver 
    // aprender a usar interfaces y clases abstractas para mejorar la estructura del codigo y hacerlo mas reutilizable y facil de mantener
    }
}