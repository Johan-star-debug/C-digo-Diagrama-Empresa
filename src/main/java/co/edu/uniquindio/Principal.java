package co.edu.uniquindio;
// Clase Principal (Prueba)
import java.time.LocalTime;
import java.util.ArrayList;

public class Principal {

    public static void main(String[] args) {

        Empresa empresa = new Empresa("Mi Empresa");

        Empleado e1 = new Empleado("Juan","123",LocalTime.of(8, 10),LocalTime.of(17, 0);

        Empleado e2 = new Empleado("María","456",LocalTime.of(7, 55),LocalTime.of(17, 0);

        Empleado e3 = new Empleado("Pedro","789",LocalTime.of(8, 30),LocalTime.of(17, 0);

        empresa.agregarEmpleado(e1);
        empresa.agregarEmpleado(e2);
        empresa.agregarEmpleado(e3);

        // Hora oficial de entrada de la empresa: 8:00 AM
        LocalTime horaEntradaEmpresa = LocalTime.of(8, 0);

        ArrayList<Empleado> empleadosTarde =
                empresa.consultarEmpleadosTarde(horaEntradaEmpresa);

        System.out.println("Empleados que llegaron tarde:");

        for (Empleado empleado : empleadosTarde) {
            System.out.println("- " + empleado.getNombre()
                    + " (" + empleado.getHoraEntrada() + ")");
        }
    }
}