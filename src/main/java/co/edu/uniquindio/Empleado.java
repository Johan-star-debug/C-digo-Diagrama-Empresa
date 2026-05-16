package co.edu.uniquindio;

import java.time.LocalDate;
import java.time.LocalTime;

public class Empleado {
    private String nombre;
    private String Cedula;
    private Empresa Empresa;
    private LocalTime HoraEntrada;
    private LocalTime HoraSalida;

    public Empleado(String nombre, String cedula, LocalTime HoraEntrada, LocalTime HoraSalida, Empresa empresa) {
        this.nombre = nombre;
        this.Cedula = cedula;
        this.Empresa = empresa;
        this.HoraEntrada = HoraEntrada;
        this.HoraSalida = HoraSalida;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return Cedula;
    }

    public void setCedula(String Cedula) {
        this.Cedula = Cedula;
    }

    public Empresa getEmpresa() {
        return Empresa;
    }

    public void setEmpresa(Empresa Empresa) {
        this.Empresa = Empresa;
    }

    public LocalTime getHoraEntrada() {
        return HoraEntrada;
    }

    public void setHoraEntrada(LocalTime HoraEntrada) {
        this.HoraEntrada = HoraEntrada;
    }

    public LocalTime getHoraSalida() {
        return HoraSalida;
    }

    public void setHoraSalida(LocalTime HoraSalida) {
        this.HoraSalida = HoraSalida;
    }

    public boolean llegoTarde(LocalTime HoraEntradaEmpresa) {
    boolean resultado = HoraEntrada.isAfter(HoraEntradaEmpresa);

        return resultado;
    }
}