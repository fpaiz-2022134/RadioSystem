package org.francopaiz.model;

import java.util.ArrayList;

/**
 * Radio para vehículos Clase A.
 * Funcionalidades adicionales: Speaker/Auriculares y Planificación de viajes.
 */
public class RadioTipoA extends Radio {

    private boolean speakerActivo;
    private ArrayList<String> listaViajes;

    /**
     * Constructor que inicializa el radio Tipo A.
     */
    public RadioTipoA() {
        super();
        this.speakerActivo = true;
        this.listaViajes = new ArrayList<>();
        cargarViajesPrueba();
    }

    /**
     * Carga viajes de prueba.
     */
    private void cargarViajesPrueba() {
        listaViajes.add("Guatemala - Antigua, 25/12/2024");
        listaViajes.add("Guatemala - Quetzaltenango, 01/01/2025");
    }

    /**
     * Activa el speaker para llamadas.
     */
    public void activarSpeaker() {
        if (estaEncendido && hayLlamadaActiva) {
            speakerActivo = true;
        }
    }

    /**
     * Activa los auriculares para llamadas.
     */
    public void activarAuriculares() {
        if (estaEncendido && hayLlamadaActiva) {
            speakerActivo = false;
        }
    }

    /**
     * Verifica si el speaker está activo.
     * @return true si está usando speaker
     */
    public boolean estaSpeakerActivo() {
        return speakerActivo;
    }

    /**
     * Registra un nuevo viaje.
     * @param viaje Descripción del viaje
     */
    public void registrarViaje(String viaje) {
        if (estaEncendido) {
            listaViajes.add(viaje);
        }
    }

    /**
     * Obtiene la lista de viajes planificados.
     * @return Lista de viajes
     */
    public ArrayList<String> obtenerViajes() {
        return listaViajes;
    }

    @Override
    public String obtenerTipoVehiculo() {
        return "A";
    }

    @Override
    public String obtenerEstadoActual() {
        String estadoBase = super.obtenerEstadoActual();

        if (!estaEncendido) {
            return estadoBase;
        }

        StringBuilder estado = new StringBuilder(estadoBase);

        if (modoSeleccionado.equals("TELEFONO") && hayLlamadaActiva) {
            estado.append("\nAudio: ").append(speakerActivo ? "Speaker" : "Auriculares");
        }

        if (modoSeleccionado.equals("PRODUCTIVIDAD")) {
            estado.append("\n\n--- Viajes Planificados ---");
            if (listaViajes.isEmpty()) {
                estado.append("\nNo hay viajes planificados");
            } else {
                for (int i = 0; i < listaViajes.size(); i++) {
                    estado.append("\n").append(i + 1).append(". ").append(listaViajes.get(i));
                }
            }
        }

        return estado.toString();
    }
}