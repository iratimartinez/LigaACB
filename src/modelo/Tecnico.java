package modelo;

import java.time.LocalDate;

public class Tecnico extends Persona {
	
	private String equipo;
	private double salario;
	private String cargo;
	public Tecnico(String dni, String nombre, String apellido, LocalDate fecha, String equipo, double salario,
			String cargo) {
		super(dni, nombre, apellido, fecha);
		this.equipo = equipo;
		this.salario = salario;
		this.cargo = cargo;
	}
	public String getEquipo() {
		return equipo;
	}
	public void setEquipo(String equipo) {
		this.equipo = equipo;
	}
	public double getSalario() {
		return salario;
	}
	public void setSalario(double salario) {
		this.salario = salario;
	}
	public String getCargo() {
		return cargo;
	}
	public void setCargo(String cargo) {
		this.cargo = cargo;
	}
	@Override
	public String toString() {
		return "Tecnico [equipo=" + equipo + ", salario=" + salario + ", cargo=" + cargo + "]";
	}
	
}