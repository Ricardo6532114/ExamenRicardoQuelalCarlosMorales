package veterinaria;

import java.math.BigDecimal;

public class Gato extends Paciente {
    public Gato(int numeroFicha, String nombre, int edad, BigDecimal pesoKg,
                String nombreDueno, String telefonoDueno) {
        super(numeroFicha, nombre, edad, pesoKg, nombreDueno, telefonoDueno);
    }

    @Override
    public String getEspecie() {
        return "Gato";
    }

    @Override
    public BigDecimal calcularCostoConsulta() {
        return new BigDecimal("20.00");
    }
}
