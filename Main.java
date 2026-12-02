package veterinaria;

import java.awt.GraphicsEnvironment;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        if (GraphicsEnvironment.isHeadless()) {
            new SistemaCLI().iniciar();
            return;
        }

        String[] opciones = {"Interfaz gráfica", "Consola"};
        int seleccion = JOptionPane.showOptionDialog(
                null,
                "Seleccione cómo desea usar el sistema.",
                "Clínica Veterinaria San Roque",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]);

        if (seleccion == 1) {
            new SistemaCLI().iniciar();
        } else if (seleccion == 0) {
            SwingUtilities.invokeLater(() -> new VentanaClinica().setVisible(true));
        }
    }
}
