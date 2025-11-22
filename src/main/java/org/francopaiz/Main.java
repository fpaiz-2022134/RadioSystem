package org.francopaiz;

import org.francopaiz.controller.IRadio;
import org.francopaiz.model.RadioTipoA;
import org.francopaiz.model.RadioTipoB;
import org.francopaiz.model.RadioTipoC;
import org.francopaiz.view.VentanaRadio;

import javax.swing.*;

/**
 * Clase principal que inicia la aplicación.
 * Permite seleccionar el tipo de vehículo y lanza la interfaz gráfica.
 */
public class Main {

    /**
     * Punto de entrada de la aplicación.
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        // Configurar Look and Feel del sistema
        configurarLookAndFeel();

        // Ejecutar en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {
            IRadio radio = seleccionarTipoVehiculo();

            if (radio != null) {
                VentanaRadio ventana = new VentanaRadio(radio);
                ventana.setVisible(true);
            } else {
                System.exit(0);
            }
        });
    }

    /**
     * Configura el Look and Feel del sistema operativo.
     */
    private static void configurarLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {

        }
    }

    /**
     * Muestra un diálogo para seleccionar el tipo de vehículo.
     * @return Instancia del radio según el tipo seleccionado, o null si cancela
     */
    private static IRadio seleccionarTipoVehiculo() {
        String[] opciones = {"Clase A", "Clase B", "Clase C"};

        int seleccion = JOptionPane.showOptionDialog(
                null,
                "Seleccione el tipo de vehículo:",
                "Radio Mercedes-Benz",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );

        switch (seleccion) {
            case 0:
                return new RadioTipoA();
            case 1:
                return new RadioTipoB();
            case 2:
                return new RadioTipoC();
            default:
                return null;
        }
    }
}