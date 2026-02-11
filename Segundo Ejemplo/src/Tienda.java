import java.util.Arrays;

public class Tienda {

    private Producto lista [];

    public Producto[] getLista() {
        return lista;
    }

    public void setLista(Producto[] lista) {
        this.lista = lista;
    }

    public Tienda(Producto[] lista) {
        this.lista = lista;
    }

    public int findById (Producto p){
      return p.getId();
         
    }

    @Override
    public String toString() {
        return "Tienda [lista=" + Arrays.toString(lista) + "]";
    }
    
}
