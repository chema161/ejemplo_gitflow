import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {

        Producto p = new Producto (1, 5.50, false);
        Alimento a= new Alimento (2, 4.25, true, "24", "Leche");
        System.out.println(p);
        System.out.println(a);

        List<Trabajador> trabajadores = new ArrayList<>();
        trabajadores.add(new Trabajador("Ana", "123A", 30));
        trabajadores.add(new Trabajador("Luis", "456B", 25));
        trabajadores.add(new Trabajador("María", "789C", 40));
        trabajadores.add(new Trabajador("José", "321D", 20));

        System.out.println();
        System.out.println("Trabajadores (original):");
        for (Trabajador t : trabajadores) System.out.println(t);

        // Orden natural: por horas (menor a mayor) gracias a Comparable
        Collections.sort(trabajadores);
        System.out.println();
        System.out.println("Ordenados por horas (menor a mayor):");
        for (Trabajador t : trabajadores) System.out.println(t);

        // Orden por horas (mayor a menor) usando Comparator proporcionado
        Collections.sort(trabajadores, Trabajador.HORAS_DESC);
        System.out.println();
        System.out.println("Ordenados por horas (mayor a menor):");
        for (Trabajador t : trabajadores) System.out.println(t);

        // Orden por sueldo (mayor a menor)
        Collections.sort(trabajadores, Trabajador.SUELDO_DESC);
        System.out.println();
        System.out.println("Ordenados por sueldo (mayor a menor):");
        for (Trabajador t : trabajadores) System.out.println(t);
    }
}
