package veterinaria;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

public class SistemaCLI {
    private final Scanner scanner;
    private final Clinica clinica;

    public SistemaCLI() {
        this(new Clinica(), new Scanner(System.in));
    }

    public SistemaCLI(Clinica clinica, Scanner scanner) {
        this.clinica = clinica;
        this.scanner = scanner;
    }

    public void iniciar() {
        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            String opcion = leerLinea("Opción: ");
            if (opcion == null) {
                return;
            }
            switch (opcion.trim()) {
                case "1":
                    crearPaciente();
                    break;
                case "2":
                    mostrarPacientes(clinica.getPacientes());
                    break;
                case "3":
                    buscarPacientesPorDueno();
                    break;
                case "4":
                    mostrarAgenda();
                    break;
                case "5":
                    mostrarAtencion();
                    break;
                case "6":
                    generarCobros();
                    break;
                case "0":
                    continuar = false;
                    break;
                default:
                    System.out.println("Opción no válida, inténtelo de nuevo.");
            }
        }
        System.out.println("Programa finalizado");
    }

    private void mostrarMenu() {
        System.out.println("\nClínica Veterinaria San Roque");
        System.out.println("1. Registrar paciente");
        System.out.println("2. Mostrar todos los pacientes");
        System.out.println("3. Buscar pacientes por dueño");
        System.out.println("4. Mostrar agenda y turnos disponibles....");
        System.out.println("5. Asignar turno, atender y cobrar");
        System.out.println("6. Generar resumen de cobros del día");
        System.out.println("0. Salir");
    }

    public void crearPaciente() {
        try {
            String especie = leerObligatorio("Especie (perro, gato o conejo): ");
            String nombre = leerObligatorio("Nombre del paciente (solo letras): ");
            int edad = leerEntero("Edad en años: ");
            BigDecimal peso = leerDecimal("Peso en kg (mayor que 0): ");
            String dueno = leerObligatorio("Nombre del dueño (solo letras): ");
            String telefono = leerObligatorio("Teléfono del dueño (máximo 10 dígitos): ");
            Paciente paciente = clinica.registrarPaciente(especie, nombre, edad, peso, dueno, telefono);
            System.out.println("Registrado: ficha #" + paciente.getNumeroFicha());
        } catch (IllegalArgumentException ex) {
            System.out.println("No se pudo registrar: intentelo de nuevo. " + ex.getMessage());
        }
    }

    public void mostrarAgenda() {
        System.out.println("\nAgenda diaria ");
        for (int i = 0; i < Clinica.CANTIDAD_TURNOS; i++) {
            System.out.print(Clinica.getHoraTurno(i) + " - ");
            System.out.println(clinica.estaOcupado(i) ? "Ocupado" : "Disponible");
        }
    }

    public void mostrarAtencion() {
        mostrarAgenda();
        try {
            int turno = leerEntero("Número de turno disponible (1-8): ") - 1;
            int ficha = leerEntero("Número de ficha del paciente: ");
            int vacunas = leerEntero("Cantidad de vacunas (0-3): ");
            Cita cita = clinica.atenderYCobrar(turno, ficha, vacunas);
            System.out.println("Atención registrada para " + cita.getPaciente().getNombre()
                    + " a las " + Clinica.getHoraTurno(cita.getNumeroTurno()) + ".");
            System.out.println("Consulta: " + dinero(cita.getCostoConsulta()));
            System.out.println("Vacunas: " + dinero(cita.getCostoVacunas()));
            System.out.println("Total: " + dinero(cita.getTotal()));
        } catch (IllegalArgumentException | IllegalStateException ex) {
            System.out.println("No se pudo completar la atención: intentelo de nuevo. " + ex.getMessage());
        }
    }

    public void generarCobros() {
        ResumenDiario resumen = clinica.generarResumen();
        System.out.println("\n Resumen de cobros del día de hoy");
        System.out.println("Recaudación total: " + dinero(resumen.getRecaudacion()));
        System.out.println("Atenciones: " + resumen.getTotalAtenciones());
        System.out.println("Perros: " + resumen.getAtencionesPerros());
        System.out.println("Gatos: " + resumen.getAtencionesGatos());
        System.out.println("Conejos: " + resumen.getAtencionesConejos());
        System.out.println("Vacunas aplicadas: " + resumen.getTotalVacunas());
    }

    private void buscarPacientesPorDueno() {
        String dueno = leerLinea("Nombre del dueño: ");
        if (dueno == null) {
            return;
        }
        List<Paciente> encontrados = clinica.buscarPorDueno(dueno);
        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron pacientes para de ese dueño.");
        } else {
            mostrarPacientes(encontrados);
        }
    }

    private void mostrarPacientes(List<Paciente> pacientes) {
        if (pacientes.isEmpty()) {
            System.out.println("No hay pacientes registrados.");
            return;
        }
        for (Paciente paciente : pacientes) {
            System.out.println(paciente);
        }
    }

    private String leerObligatorio(String mensaje) {
        String valor = leerLinea(mensaje);
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El dato no puede quedar vacío.");
        }
        return valor.trim();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            String texto = leerLinea(mensaje);
            if (texto == null) {
                throw new IllegalArgumentException("No se recibió el dato.");
            }
            try {
                return Integer.parseInt(texto.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un número entero válido.");
            }
        }
    }

    private BigDecimal leerDecimal(String mensaje) {
        while (true) {
            String texto = leerLinea(mensaje);
            if (texto == null) {
                throw new IllegalArgumentException("No se recibió el dato.");
            }
            try {
                return new BigDecimal(texto.trim().replace(',', '.'));
            } catch (NumberFormatException ex) {
                System.out.println("Ingrese un número válido, por ejemplo 4.5.");
            }
        }
    }

    private String leerLinea(String mensaje) {
        System.out.print(mensaje);
        return scanner.hasNextLine() ? scanner.nextLine() : null;
    }

    private String dinero(BigDecimal valor) {
        return String.format(Locale.US, "$%.2f", valor);
    }
}
