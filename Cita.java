package veterinaria;

import java.math.BigDecimal;

public class Cita {
    private static final BigDecimal COSTO_VACUNA = new BigDecimal("12.00");
    private static final BigDecimal DESCUENTO = new BigDecimal("0.15");

    private final int numeroTurno;
    private final Paciente paciente;
    private final int cantidadVacunas;
    private final BigDecimal costoConsulta;
    private final BigDecimal costoVacunas;
    private final BigDecimal total;

    public Cita(int numeroTurno, Paciente paciente) {
        this(numeroTurno, paciente, 0);
    }

    public Cita(int numeroTurno, Paciente paciente, int cantidadVacunas) {
        if (numeroTurno < 0 || numeroTurno >= Clinica.CANTIDAD_TURNOS) {
            throw new IllegalArgumentException("Seleccione un turno entre 1 y 8.");
        }
        if (paciente == null) {
            throw new IllegalArgumentException("El paciente no existe.");
        }
        if (cantidadVacunas < 0 || cantidadVacunas > 3) {
            throw new IllegalArgumentException("La cantidad de vacunas debe estar entre 0 y 3.");
        }

        this.numeroTurno = numeroTurno;
        this.paciente = paciente;
        this.cantidadVacunas = cantidadVacunas;

        BigDecimal consulta = paciente.calcularCostoConsulta();
        if (paciente.tieneDescuentoPorEdad()) {
            consulta = consulta.multiply(BigDecimal.ONE.subtract(DESCUENTO));
        }
        this.costoConsulta = consulta;
        this.costoVacunas = COSTO_VACUNA.multiply(BigDecimal.valueOf(cantidadVacunas));
        this.total = costoConsulta.add(costoVacunas);
    }

    public int getNumeroTurno() {
        return numeroTurno;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public int getCantidadVacunas() {
        return cantidadVacunas;
    }

    public BigDecimal getCostoConsulta() {
        return costoConsulta;
    }

    public BigDecimal getCostoVacunas() {
        return costoVacunas;
    }

    public BigDecimal getTotal() {
        return total;
    }
}
