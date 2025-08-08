import java.time.LocalDate;

public class App {
    public static void main(String[] args) {
        Persona persona1 = new Persona("Darwin", "CC", "123456789", 1.80, 85, LocalDate.of(1992, 3, 5));
        persona1.calcularEdad();
        System.out.println("Edad de " + persona1.getNombre() + ": " + persona1.getEdad());

        Empleado empleadoCristian = new Empleado("Cristian", "CC", "122334432534", 1.79, 78,
                LocalDate.of(2000, 1, 23), "Developer", 50000);
        empleadoCristian.calcularEdad();
        empleadoCristian.mostrarInformacion();
    }
}
