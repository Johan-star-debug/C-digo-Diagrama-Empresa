package co.edu.uniquindio;// Clase Empresa
import java.time.LocalTime;
import java.util.ArrayList;

public class Empresa {

    private String nombre;
    private ArrayList<Empleado> listaEmpleados;

    public Empresa(String nombre) {
        this.nombre = nombre;
        this.listaEmpleados = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarEmpleado(Empleado empleado) {
        listaEmpleados.add(empleado);
    }

    /**
     * Retorna una lista con los empleados que llegaron tarde.
     */
    public ArrayList<Empleado> consultarEmpleadosTarde(LocalTime horaEntradaEmpresa) {

        ArrayList<Empleado> resultado = new ArrayList<>();

        for (int i = 0; i < listaEmpleados.size(); i++) {

            Empleado empleadoAux = listaEmpleados.get(i);

            if (empleadoAux.llegoTarde(horaEntradaEmpresa)) {
                resultado.add(empleadoAux);
            }
        }

        return resultado;
    }
}