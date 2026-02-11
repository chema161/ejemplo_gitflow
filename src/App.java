import java.time.LocalDate;

public class App {
    public static void main(String[] args) throws Exception {
        var articulo = new Articulo("VS Code con Java", new Autor("Jose Manuel"), 
                LocalDate.of(2026, 2, 11), Categoria.Backend);
        System.out.println(articulo);
    }
}
