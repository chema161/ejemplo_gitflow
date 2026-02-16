import java.util.*;

public class App {
    public static void main(String[] args) {
        List<Persona> personas = new ArrayList<>();
        personas.add(new Persona("Ana", 30, "123A"));
        personas.add(new Persona("Luis", 25, "456B"));
        personas.add(new Persona("María", 35, "789C"));
        personas.add(new Persona("Carlos", 28, "012D"));
        personas.add(new Persona("Beatriz", 22, "345E"));

        System.out.println("Lista NO ordenada:");
        personas.forEach(System.out::println);

        List<Persona> ordenNatural = new ArrayList<>(personas);
        Collections.sort(ordenNatural);
        System.out.println("\nLista ORDENADA (alfabéticamente por nombre):");
        ordenNatural.forEach(System.out::println);

        List<Persona> ordenNoNatural = new ArrayList<>(personas);
        ordenNoNatural.sort(Comparator.comparingInt(Persona::getEdad).reversed());
        System.out.println("\nLista ORDENADA (por edad descendente) — orden no natural:");
        ordenNoNatural.forEach(System.out::println);
    }
}
