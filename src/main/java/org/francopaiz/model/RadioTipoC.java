package org.francopaiz.model;

import java.util.ArrayList;

/**
 * Radio para vehículos Clase C.
 * Funcionalidades adicionales: Llamada en espera y Pronóstico del tiempo.
 */
public class RadioTipoC extends Radio {

    private boolean enEspera;
    private ArrayList<String> listaPronosticos;

    /**
     * Constructor que inicializa el radio Tipo C.
     */
    public RadioTipoC() {
        super();
        this.enEspera = false;
        this.listaPronosticos = new ArrayList<>();
        cargarPronosticosPrueba();
    }

    /**
     * Carga pronósticos del tiempo de prueba.
     */
    private void cargarPronosticosPrueba() {
        listaPronosticos.add("Guatemala Ciudad - 22°C - Parcialmente nublado - Humedad: 65%");
        listaPronosticos.add("Antigua Guatemala - 19°C - Soleado - Humedad: 55%");
        listaPronosticos.add("Quetzaltenango - 15°C - Nublado - Humedad: 70%");
        listaPronosticos.add("Puerto San José - 32°C - Soleado - Humedad: 80%");
    }

    /**
     * Pone la llamada actual en espera.
     */
    public void pausarLlamada() {
        if (estaEncendido && hayLlamadaActiva) {
            enEspera = true;
        }
    }

    /**
     * Reanuda la llamada en espera.
     */
    public void reanudarLlamada() {
        if (estaEncendido && hayLlamadaActiva) {
            enEspera = false;
        }
    }

    /**
     * Verifica si la llamada está en espera.
     * @return true si está en espera
     */
    public boolean estaEnEspera() {
        return enEspera;
    }

    /**
     * Obtiene la lista de pronósticos del tiempo.
     * @return Lista de pronósticos
     */
    public ArrayList<String> obtenerPronosticos() {
        return listaPronosticos;
    }

    @Override
    public void colgarLlamada() {
        super.colgarLlamada();
        enEspera = false;
    }

    @Override
    public String obtenerTipoVehiculo() {
        return "C";
    }

    @Override
    public String obtenerEstadoActual() {
        String estadoBase = super.obtenerEstadoActual();

        if (!estaEncendido) {
            return estadoBase;
        }

        StringBuilder estado = new StringBuilder(estadoBase);

        if (modoSeleccionado.equals("TELEFONO") && hayLlamadaActiva) {
            estado.append("\nEstado llamada: ").append(enEspera ? "EN ESPERA" : "Activa");
        }

        if (modoSeleccionado.equals("PRODUCTIVIDAD")) {
            estado.append("\n\n--- Pronóstico del Tiempo ---");
            for (int i = 0; i < listaPronosticos.size(); i++) {
                estado.append("\n").append(i + 1).append(". ").append(listaPronosticos.get(i));
            }
        }

        return estado.toString();
    }
}