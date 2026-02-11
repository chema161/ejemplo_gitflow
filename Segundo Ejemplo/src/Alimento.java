public class Alimento extends Producto{

    private String fecha;
    private String nombre;
    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Alimento(int id, double precio, boolean congelado, String fecha, String nombre) {
        super(id, precio, congelado);
        this.fecha = fecha;
        this.nombre = nombre;
    }
    @Override
    public String toString() {
        return super.toString()+"Alimento [fecha=" + fecha + ", nombre=" + nombre + "]";
    }

    
}
