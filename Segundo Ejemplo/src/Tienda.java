import java.util.Arrays;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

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

    public Producto buscarPorId(int id) {
        for (Producto p : lista) {
            if (p != null && p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    public double sumarTodo() {
        double suma = 0;
        for (Producto p : lista) {
            if (p != null) {
                suma += p.getPrecio();
            }
        }
        return suma;
    }

    public void aplicarDescuento() {
        for (Producto p : lista) {
            if (p != null && p.isCongelado()) {
                double precioConDescuento = p.getPrecio() * 0.8;
                p.setPrecio(precioConDescuento);
            }
        }
    }

    public void alimentosPorCaducar() {
        LocalDate hoy = LocalDate.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        for (Producto p : lista) {
            if (p != null && p instanceof Alimento) {
                Alimento alimento = (Alimento) p;
                try {
                    LocalDate fechaCaducidad = LocalDate.parse(alimento.getFecha(), formato);
                    YearMonth mesCaducidad = YearMonth.from(fechaCaducidad);
                    YearMonth mesActual = YearMonth.from(hoy);
                    
                    // Calcular días hasta fin de mes
                    int diasEnMes = mesCaducidad.atEndOfMonth().getDayOfMonth();
                    int diasHasta = diasEnMes - fechaCaducidad.getDayOfMonth();
                    
                    if (diasHasta <= 5 && mesCaducidad.equals(mesActual)) {
                        System.out.println("Ojo, que caduca - " + alimento.getNombre() + " (" + alimento.getFecha() + ")");
                    }
                } catch (Exception e) {
                    System.out.println("Error al procesar fecha: " + alimento.getFecha());
                }
            }
        }
    }

    @Override
    public String toString() {
        return "Tienda [lista=" + Arrays.toString(lista) + "]";
    }
    
}
