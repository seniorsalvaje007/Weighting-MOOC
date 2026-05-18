
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        // Use this main program for testing your classes!
        Item libro = new Item("Libro de JAVA", 2);
        Item laptop = new Item("Laptop", 3);
        Item pesas = new Item("Pesas de gimnasio", 15);
        Item switchConsole = new Item("Nintendo Switch", 1);
        
        Suitcase maleta = new Suitcase(15);
        maleta.addItem(libro);
        maleta.addItem(laptop);
        maleta.addItem(pesas);
        maleta.addItem(switchConsole);
        
        List<Item> articulos = new ArrayList<>();
        articulos.add(libro);
        articulos.add(laptop);
        articulos.add(pesas);
        articulos.add(switchConsole);
        
        System.out.println("Articulos pesados(> 2kg): ");
        
        articulos.stream()
                .filter(item -> item.getWeight() > 2)
                .forEach(System.out :: println);
        
        List<String> nombresMayusculas = articulos.stream()
                .map(item -> item.getName().toUpperCase())
                .collect(Collectors.toList());
        
        System.out.println("Nombres de los articulos en mayusculas: ");
        System.out.println(nombresMayusculas);
        
        int pesoTotal = articulos.stream()
                .mapToInt(item -> item.getWeight())
                .sum();
        
        Double promedio = articulos.stream()
                .mapToInt(item -> item.getWeight())
                .average()
                .orElse(0.0);
        
        System.out.println("El peso total de todos los articulos es: " + pesoTotal);
        System.out.println("Y el promedio total de todos los productos es: " + promedio);
    }
}
