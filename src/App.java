import java.util.*;

public class App {
    public static void main(String[] args) {
        List<Persona> personas = new ArrayList<>();
        personas.add(new Persona("Ana", 30, "14267181R"));
        personas.add(new Persona("Luis", 25, "45628280F"));
        personas.add(new Persona("María", 35, "78102063P"));
        personas.add(new Persona("Carlos", 28, "09223147W"));
        personas.add(new Persona("Beatriz", 22, "39118534E"));

        System.out.println("Lista NO ordenada:");
        personas.forEach(System.out::println);

        List<Persona> ordenNatural = new ArrayList<>(personas);
        Collections.sort(ordenNatural);
        System.out.println("\nLista ordenada (alfabéticamente por nombre):");
        ordenNatural.forEach(System.out::println);

        List<Persona> ordenNoNatural = new ArrayList<>(personas);
        ordenNoNatural.sort(Comparator.comparingInt(Persona::getEdad).reversed());
        System.out.println("\nLista ordenada (por edad descendente) — orden no natural:");
        ordenNoNatural.forEach(System.out::println);
    }
}
