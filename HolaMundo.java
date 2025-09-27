public class HolaMundo {
    public static void main(String[] args) {
        // Crear empleados usando ambos constructores
        Empleado e1 = new Empleado(1, "Ana Pérez", "Desarrolladora", 850000);
        Empleado e2 = new Empleado("Luis Gómez", "QA");
        Empleado e3 = new Empleado("Carla Díaz", "Soporte");

        // Aplicar aumentos
        e1.actualizarSalario(10);    // +10%
        e2.actualizarSalario(50000); // +$50.000

        // Mostrar información con toString()
        System.out.println(e1);
        System.out.println(e2);
        System.out.println(e3);

        // Mostrar total de empleados
        System.out.println("\nTotal de empleados: " + Empleado.mostrarTotalEmpleados());

        // Usar setters y getters (encapsulamiento)
        e3.setSalario(720000);
        System.out.println("Nuevo salario de " + e3.getNombre() + ": " + e3.getSalario());
    }
}

// =========================
// Clase Empleado
// =========================
class Empleado {
    // === Atributos privados ===
    private int id;
    private String nombre;
    private String puesto;
    private double salario;

    // === Atributos estáticos ===
    private static int totalEmpleados = 0;
    private static int ultimoIdGenerado = 0;
    private static final double SALARIO_POR_DEFECTO = 650000;

    // === Constructores sobrecargados ===
    public Empleado(int id, String nombre, String puesto, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = salario;
        totalEmpleados++;
        if (id > ultimoIdGenerado) {
            ultimoIdGenerado = id;
        }
    }

    public Empleado(String nombre, String puesto) {
        this.id = ++ultimoIdGenerado;   // id automático
        this.nombre = nombre;
        this.puesto = puesto;
        this.salario = SALARIO_POR_DEFECTO;
        totalEmpleados++;
    }

    // === Métodos sobrecargados actualizarSalario ===
    public void actualizarSalario(double porcentaje) {
        this.salario = this.salario * (1 + porcentaje / 100.0);
    }

    public void actualizarSalario(int montoFijo) {
        this.salario += montoFijo;
    }

    // === toString ===
    @Override
    public String toString() {
        return "Empleado { id=" + id + ", nombre=" + nombre +
               ", puesto=" + puesto + ", salario=" + salario + " }";
    }

    // === Método estático ===
    public static int mostrarTotalEmpleados() {
        return totalEmpleados;
    }

    // === Getters y Setters ===
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getPuesto() { return puesto; }
    public void setPuesto(String puesto) { this.puesto = puesto; }
    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
}
