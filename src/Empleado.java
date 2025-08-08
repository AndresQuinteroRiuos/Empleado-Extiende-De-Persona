import java.time.LocalDate;

public class Empleado extends Persona {

    private String cargo;
    private double salario;

    public Empleado(String nombre, String tipoDocumento, String documento, double altura, double peso,
            LocalDate fechaNacimiento, String cargo, double salario) {
        super(nombre, tipoDocumento, documento, altura, peso, fechaNacimiento);
        this.cargo = cargo;
        this.salario = salario;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Cargo: " + cargo);
        System.out.println("Salario: " + salario);
    }

    // Getters y setters
    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

}
