package principal;

import java.time.LocalDate;
import java.util.ArrayList;

import modelo.Jugador;
import modelo.Partido;
import modelo.Persona;
import modelo.Tecnico;

public class Main {

    static ArrayList<Persona> personalACB = new ArrayList<>();

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n--- MENÚ ACB ---");
            System.out.println("1. Dar de alta personal");
            System.out.println("2. Añadir partido a jugador");
            System.out.println("3. Modificar técnico");
            System.out.println("4. Listar jugadores de un equipo");
            System.out.println("0. Salir");
            System.out.print("Opción: ");

            opcion = Util.leerInt();

            switch (opcion) {
                case 1:
                    altaPersonal();
                    break;
                case 2:
                    añadirPartidoMenu();
                    break;
                case 3:
                    modificarTecnicoMenu();
                    break;
                case 4:
                    listarJugadoresEquipoMenu();
                    break;
                case 0:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción incorrecta");
            }

        } while (opcion != 0);
    }

    // --------------------------------------------------
    // 1️⃣ DAR DE ALTA PERSONAL
    // --------------------------------------------------
    public static void altaPersonal() {

        System.out.print("Jugador (J) o Técnico (T): ");
        char tipo = Util.leerChar();

        System.out.print("DNI: ");
        String dni = Util.introducirCadena();

        if (existePersona(dni)) {
            System.out.println("ERROR: Persona ya existe");
            return;
        }

        System.out.print("Nombre: ");
        String nombre = Util.introducirCadena();

        System.out.print("Apellido: ");
        String apellido = Util.introducirCadena();

        System.out.print("Año de nacimiento: ");
        int anio = Util.leerInt();

        LocalDate fecha = LocalDate.of(anio, 1, 1);

        if (tipo == 'J' || tipo == 'j') {

            System.out.print("Dorsal: ");
            int dorsal = Util.leerInt();

            System.out.print("Equipo: ");
            String equipo = Util.introducirCadena();

            System.out.print("Posición: ");
            String posicion = Util.introducirCadena();

            Jugador j = new Jugador(dni, nombre, apellido, fecha, dorsal, equipo, posicion);
            personalACB.add(j);

        } else {

            System.out.print("Equipo: ");
            String equipo = Util.introducirCadena();

            System.out.print("Salario: ");
            double salario = Util.leerDouble();

            System.out.print("Cargo: ");
            String cargo = Util.introducirCadena();

            Tecnico t = new Tecnico(dni, nombre, apellido, fecha, equipo, salario, cargo);
            personalACB.add(t);
        }

        System.out.println("Alta realizada correctamente");
    }

    // --------------------------------------------------
    // 2️⃣ AÑADIR PARTIDO
    // --------------------------------------------------
    public static void añadirPartidoMenu() {

        System.out.print("DNI del jugador: ");
        String dni = Util.introducirCadena();

        System.out.print("Puntos anotados: ");
        int puntos = Util.leerInt();

        System.out.print("Tiros lanzados: ");
        int tirosL = Util.leerInt();

        System.out.print("Tiros anotados: ");
        int tirosA = Util.leerInt();

        Partido partido = new Partido(LocalDate.now(), puntos, tirosL, tirosA);
        añadirPartido(dni, partido);
    }

    // --------------------------------------------------
    // 3️⃣ MODIFICAR TÉCNICO
    // --------------------------------------------------
    public static void modificarTecnicoMenu() {

        System.out.print("DNI del técnico: ");
        String dni = Util.introducirCadena();

        Tecnico t = buscarTecnico(dni);

        if (t == null) {
            System.out.println("ERROR: Técnico no encontrado");
            return;
        }

        System.out.print("Nuevo equipo: ");
        t.setEquipo(Util.introducirCadena());

        System.out.print("Nuevo salario: ");
        t.setSalario(Util.leerDouble());

        System.out.print("Nuevo cargo: ");
        t.setCargo(Util.introducirCadena());

        System.out.println("Técnico modificado correctamente");
    }

    // --------------------------------------------------
    // 4️⃣ LISTAR JUGADORES DE UN EQUIPO
    // --------------------------------------------------
    public static void listarJugadoresEquipoMenu() {

        System.out.print("Equipo: ");
        String equipo = Util.introducirCadena();

        listarJugadoresEquipo(equipo);
    }

    // --------------------------------------------------
    // MÉTODOS AUXILIARES
    // --------------------------------------------------
    public static boolean existePersona(String dni) {

        for (Persona p : personalACB) {
            if (p.getDni().equals(dni)) {
                return true;
            }
        }
        return false;
    }

    public static void añadirPartido(String dni, Partido partido) {

        for (Persona p : personalACB) {
            if (p instanceof Jugador && p.getDni().equals(dni)) {
                ((Jugador) p).getPartidos().add(partido);
                System.out.println("Partido añadido");
                return;
            }
        }

        System.out.println("ERROR: Jugador no encontrado");
    }

    public static Tecnico buscarTecnico(String dni) {

        for (Persona p : personalACB) {
            if (p instanceof Tecnico && p.getDni().equals(dni)) {
                return (Tecnico) p;
            }
        }
        return null;
    }

    public static void listarJugadoresEquipo(String equipo) {

        int totalPuntos = 0;
        int totalEdad = 0;
        int contador = 0;

        for (Persona p : personalACB) {

            if (p instanceof Jugador) {

                Jugador j = (Jugador) p;

                if (j.getEquipo().equalsIgnoreCase(equipo)) {

                    int puntos = 0;
                    for (Partido pa : j.getPartidos()) {
                        puntos += pa.getPuntos();
                    }

                    int edad = LocalDate.now().getYear() - j.getFecha().getYear();

                    System.out.println(
                            j.getNombre().charAt(0) + ". " +
                            j.getApellido() +
                            " Edad: " + edad +
                            " Partidos: " + j.getPartidos().size() +
                            " Puntos: " + puntos
                    );

                    totalPuntos += puntos;
                    totalEdad += edad;
                    contador++;
                }
            }
        }

        if (contador == 0) {
            System.out.println("No hay jugadores de ese equipo");
        } else {
            System.out.println("Edad media: " + (totalEdad / contador));
            System.out.println("Total puntos del equipo: " + totalPuntos);
        }
    }
}