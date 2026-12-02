package veterinaria;

import java.math.BigDecimal;

public class Conejo extends Paciente {
    public Conejo(int numeroFicha, String nombre, int edad, BigDecimal pesoKg,
                  String nombreDueno, String telefonoDueno) {
        super(numeroFicha, nombre, edad, pesoKg, nombreDueno, telefonoDueno);
    }

    @Override
    public String getEspecie() {
        return "Conejo";
    }

    @Override
    public BigDecimal calcularCostoConsulta() {
        return new BigDecimal("18.00");
    }
}
