import java.util.Comparator;

public class Trabajador implements Comparable<Trabajador> {

    private String nombre;
    private String dni;
    private int horasTrabajadas;
    private double sueldoFinal;

    public Trabajador(String nombre, String dni, int horasTrabajadas) {
        this.nombre = nombre;
        this.dni = dni;
        this.horasTrabajadas = horasTrabajadas;
        this.sueldoFinal = calcularSueldo();
    }

    private double calcularSueldo() {
        double tarifaHora = 15.0; // cálculo sencillo: tarifa fija por hora
        return tarifaHora * horasTrabajadas;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public int getHorasTrabajadas() {
        return horasTrabajadas;
    }

    public double getSueldoFinal() {
        return sueldoFinal;
    }

    @Override
    public int compareTo(Trabajador other) {
        return Integer.compare(this.horasTrabajadas, other.horasTrabajadas);
    }

    public static final Comparator<Trabajador> HORAS_DESC = new Comparator<Trabajador>() {
        @Override
        public int compare(Trabajador t1, Trabajador t2) {
            return Integer.compare(t2.horasTrabajadas, t1.horasTrabajadas);
        }
    };

    public static final Comparator<Trabajador> SUELDO_DESC = Comparator.comparingDouble(Trabajador::getSueldoFinal).reversed();

    @Override
    public String toString() {
        return "Trabajador [nombre=" + nombre + ", dni=" + dni + ", horas=" + horasTrabajadas + ", sueldo=" + sueldoFinal + "]";
    }
}
