package modelo;

import java.time.LocalDate;
import java.util.ArrayList;

public class Jugador extends Persona {

    private int dorsal;
    private String equipo;
    private String posicion;
    private ArrayList<Partido> partidos; // ✅ aquí sí va la lista de partidos

    public Jugador(String dni, String nombre, String apellido, LocalDate fechaNacimiento,
                   int dorsal, String equipo, String posicion) {

        super(dni, nombre, apellido, fechaNacimiento);
        this.dorsal = dorsal;
        this.equipo = equipo;
        this.posicion = posicion;
        this.partidos = new ArrayList<>(); // 🔴 inicializar lista
    }

    public ArrayList<Partido> getPartidos() {
        return partidos;
    }

    public void setPartidos(ArrayList<Partido> partidos) {
        this.partidos = partidos;
    }

    public int getDorsal() {
        return dorsal;
    }

    public void setDorsal(int dorsal) {
        this.dorsal = dorsal;
    }

    public String getEquipo() {
        return equipo;
    }

    public void setEquipo(String equipo) {
        this.equipo = equipo;
    }

    public String getPosicion() {
        return posicion;
    }

    public void setPosicion(String posicion) {
        this.posicion = posicion;
    }

    @Override
    public String toString() {
        return "Jugador [dorsal=" + dorsal + ", equipo=" + equipo +
               ", posicion=" + posicion + ", partidos=" + partidos + "]";
    }
}


