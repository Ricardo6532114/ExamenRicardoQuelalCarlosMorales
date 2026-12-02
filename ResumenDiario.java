package veterinaria;

import java.math.BigDecimal;

public class ResumenDiario {
    private final BigDecimal recaudacion;
    private final int totalAtenciones;
    private final int atencionesPerros;
    private final int atencionesGatos;
    private final int atencionesConejos;
    private final int totalVacunas;

    public ResumenDiario(BigDecimal recaudacion, int totalAtenciones, int atencionesPerros,
                         int atencionesGatos, int atencionesConejos, int totalVacunas) {
        this.recaudacion = recaudacion;
        this.totalAtenciones = totalAtenciones;
        this.atencionesPerros = atencionesPerros;
        this.atencionesGatos = atencionesGatos;
        this.atencionesConejos = atencionesConejos;
        this.totalVacunas = totalVacunas;
    }

    public BigDecimal getRecaudacion() {
        return recaudacion;
    }

    public int getTotalAtenciones() {
        return totalAtenciones;
    }

    public int getAtencionesPerros() {
        return atencionesPerros;
    }

    public int getAtencionesGatos() {
        return atencionesGatos;
    }

    public int getAtencionesConejos() {
        return atencionesConejos;
    }

    public int getTotalVacunas() {
        return totalVacunas;
    }
}
