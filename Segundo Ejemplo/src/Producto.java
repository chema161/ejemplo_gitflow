public class Producto {

    private int id;
    private double precio;
    private boolean congelado;
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public boolean isCongelado() {
        return congelado;
    }
    public void setCongelado(boolean congelado) {
        this.congelado = congelado;
    }
    public Producto(int id, double precio, boolean congelado) {
        this.id = id;
        this.precio = precio;
        this.congelado = congelado;
    }
    @Override
    public String toString() {
        return "Producto [id=" + id + ", precio=" + precio + ", congelado=" + congelado + "]";
    }
    

}
