package veterinaria;

import java.math.BigDecimal;

public class Perro extends Paciente {
    private static final BigDecimal TARIFA = new BigDecimal("25.00");
    private static final BigDecimal RECARGO = new BigDecimal("5.00");
    private static final BigDecimal PESO_PERRO_GRANDE = new BigDecimal("25");

    public Perro(int numeroFicha, String nombre, int edad, BigDecimal pesoKg,
                 String nombreDueno, String telefonoDueno) {
        super(numeroFicha, nombre, edad, pesoKg, nombreDueno, telefonoDueno);
    }

    @Override
    public String getEspecie() {
        return "Perro";
    }

    @Override
    public BigDecimal calcularCostoConsulta() {
        return getPesoKg().compareTo(PESO_PERRO_GRANDE) > 0 ? TARIFA.add(RECARGO) : TARIFA;
    }
}
