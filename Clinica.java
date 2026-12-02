package veterinaria;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class Clinica {
    public static final int CANTIDAD_TURNOS = 8;
    private static final String[] HORAS = {
            "09:00", "10:00", "11:00", "12:00",
            "13:00", "14:00", "15:00", "16:00"
    };

    private final ArrayList<Paciente> pacientes = new ArrayList<>();
    private final Cita[] turnos = new Cita[CANTIDAD_TURNOS];
    private int siguienteFicha = 1;

    public Clinica() {
        registrarPaciente("perro", "Firulais", 12, new BigDecimal("30"),
                "Andrés Mora", "0991234567");
        registrarPaciente("gato", "Misha", 3, new BigDecimal("4.5"),
                "Carla Vega", "0987654321");
        registrarPaciente("conejo", "Tambor", 2, new BigDecimal("1.8"),
                "Carla Vega", "0987654321");
        registrarPaciente("perro", "Rocky", 4, new BigDecimal("12"),
                "Pedro Ruiz", "0975551234");
    }

    public Paciente registrarPaciente(String especie, String nombre, int edad, BigDecimal pesoKg,
                                      String nombreDueno, String telefonoDueno) {
        if (especie == null) {
            throw new IllegalArgumentException("La especie es obligatoria.");
        }
        Paciente paciente = crearPaciente(siguienteFicha, especie, nombre, edad, pesoKg,
                nombreDueno, telefonoDueno);
        pacientes.add(paciente);
        siguienteFicha++;
        return paciente;
    }

    public List<Paciente> getPacientes() {
        return Collections.unmodifiableList(pacientes);
    }

    public List<Paciente> buscarPorDueno(String nombreDueno) {
        ArrayList<Paciente> encontrados = new ArrayList<>();
        if (nombreDueno == null || nombreDueno.trim().isEmpty()) {
            return encontrados;
        }
        String consulta = nombreDueno.trim().toLowerCase(Locale.ROOT);
        for (Paciente paciente : pacientes) {
            if (paciente.getNombreDueno().toLowerCase(Locale.ROOT).contains(consulta)) {
                encontrados.add(paciente);
            }
        }
        return encontrados;
    }

    public Paciente buscarPorFicha(int numeroFicha) {
        for (Paciente paciente : pacientes) {
            if (paciente.getNumeroFicha() == numeroFicha) {
                return paciente;
            }
        }
        return null;
    }

    public Paciente editarPaciente(int numeroFicha, String especie, String nombre, int edad,
                                   BigDecimal pesoKg, String nombreDueno, String telefonoDueno) {
        int indice = buscarIndicePorFicha(numeroFicha);
        if (indice < 0) {
            throw new IllegalArgumentException("No existe la ficha #" + numeroFicha + ".");
        }
        Paciente pacienteActualizado = crearPaciente(numeroFicha, especie, nombre, edad, pesoKg,
                nombreDueno, telefonoDueno);
        pacientes.set(indice, pacienteActualizado);
        return pacienteActualizado;
    }

    public void eliminarPaciente(int numeroFicha) {
        int indice = buscarIndicePorFicha(numeroFicha);
        if (indice < 0) {
            throw new IllegalArgumentException("No existe la ficha #" + numeroFicha + ".");
        }
        pacientes.remove(indice);
    }

    private int buscarIndicePorFicha(int numeroFicha) {
        for (int i = 0; i < pacientes.size(); i++) {
            if (pacientes.get(i).getNumeroFicha() == numeroFicha) {
                return i;
            }
        }
        return -1;
    }

    private Paciente crearPaciente(int ficha, String especie, String nombre, int edad, BigDecimal pesoKg,
                                   String nombreDueno, String telefonoDueno) {
        if (especie == null) {
            throw new IllegalArgumentException("La especie es obligatoria.");
        }
        switch (especie.trim().toLowerCase(Locale.ROOT)) {
            case "perro":
                return new Perro(ficha, nombre, edad, pesoKg, nombreDueno, telefonoDueno);
            case "gato":
                return new Gato(ficha, nombre, edad, pesoKg, nombreDueno, telefonoDueno);
            case "conejo":
                return new Conejo(ficha, nombre, edad, pesoKg, nombreDueno, telefonoDueno);
            default:
                throw new IllegalArgumentException("Solo se registran perros, gatos y conejos.");
        }
    }

    public boolean estaOcupado(int numeroTurno) {
        validarTurno(numeroTurno);
        return turnos[numeroTurno] != null;
    }

    public Cita getCitaTurno(int numeroTurno) {
        validarTurno(numeroTurno);
        return turnos[numeroTurno];
    }

    public Cita atenderYCobrar(int numeroTurno, int numeroFicha, int cantidadVacunas) {
        validarTurno(numeroTurno);
        if (turnos[numeroTurno] != null) {
            throw new IllegalStateException("El turno que selecciono ya está ocupado.");
        }
        Paciente paciente = buscarPorFicha(numeroFicha);
        if (paciente == null) {
            throw new IllegalArgumentException("No existe la ficha #" + numeroFicha + ".");
        }
        Cita cita = new Cita(numeroTurno, paciente, cantidadVacunas);
        turnos[numeroTurno] = cita;
        return cita;
    }

    public ResumenDiario generarResumen() {
        BigDecimal recaudacion = BigDecimal.ZERO;
        int perros = 0;
        int gatos = 0;
        int conejos = 0;
        int vacunas = 0;
        int atenciones = 0;

        for (Cita cita : turnos) {
            if (cita == null) {
                continue;
            }
            atenciones++;
            recaudacion = recaudacion.add(cita.getTotal());
            vacunas += cita.getCantidadVacunas();
            switch (cita.getPaciente().getEspecie()) {
                case "Perro":
                    perros++;
                    break;
                case "Gato":
                    gatos++;
                    break;
                case "Conejo":
                    conejos++;
                    break;
                default:
                    throw new IllegalStateException("Mascota no reconocida.");
            }
        }
        return new ResumenDiario(recaudacion, atenciones, perros, gatos, conejos, vacunas);
    }

    public static String getHoraTurno(int numeroTurno) {
        validarTurno(numeroTurno);
        return HORAS[numeroTurno];
    }

    private static void validarTurno(int numeroTurno) {
        if (numeroTurno < 0 || numeroTurno >= CANTIDAD_TURNOS) {
            throw new IllegalArgumentException("Seleccione un turno entre 1 y 8.");
        }
    }
}
