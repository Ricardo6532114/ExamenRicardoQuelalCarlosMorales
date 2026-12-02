package veterinaria;

import java.math.BigDecimal;

public abstract class Paciente {
    private final int numeroFicha;
    private final String nombre;
    private final int edad;
    private final BigDecimal pesoKg;
    private final String nombreDueno;
    private final String telefonoDueno;

    protected Paciente(int numeroFicha, String nombre, int edad, BigDecimal pesoKg,
                       String nombreDueno, String telefonoDueno) {
        if (numeroFicha < 1) {
            throw new IllegalArgumentException("El número de ficha debe ser positivo.");
        }
        this.nombre = validarNombre(nombre, "El nombre del paciente");
        this.nombreDueno = validarNombre(nombreDueno, "El nombre del dueño");
        this.telefonoDueno = validarTelefono(telefonoDueno);
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        if (pesoKg == null || pesoKg.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("El peso debe ser mayor que cero.");
        }

        this.numeroFicha = numeroFicha;
        this.edad = edad;
        this.pesoKg = pesoKg;
    }

    private static String validarNombre(String valor, String campo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(campo + " es obligatorio.");
        }
        String nombreNormalizado = valor.trim();
        if (!nombreNormalizado.matches("\\p{L}+(?: +\\p{L}+)*")) {
            throw new IllegalArgumentException(campo
                    + " solo puede contener letras y espacios; no use números ni caracteres especiales.");
        }
        return nombreNormalizado;
    }

    private static String validarTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono es obligatorio.");
        }
        String numero = telefono.trim();
        if (!numero.matches("[0-9]{1,10}")) {
            throw new IllegalArgumentException(
                    "El teléfono debe contener solo dígitos, sin negativos, y tener como máximo 10 números.");
        }
        return numero;
    }

    public abstract String getEspecie();

    public abstract BigDecimal calcularCostoConsulta();

    public int getNumeroFicha() {
        return numeroFicha;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public BigDecimal getPesoKg() {
        return pesoKg;
    }

    public String getNombreDueno() {
        return nombreDueno;
    }

    public String getTelefonoDueno() {
        return telefonoDueno;
    }

    public boolean tieneDescuentoPorEdad() {
        return edad >= 10;
    }

    @Override
    public String toString() {
        return "Ficha #" + numeroFicha + " | " + nombre + " (" + getEspecie() + ")"
                + " | " + edad + " años | " + pesoKg.stripTrailingZeros().toPlainString()
                + " kg | Dueño: " + nombreDueno + " | Teléfono: " + telefonoDueno;
    }
}
