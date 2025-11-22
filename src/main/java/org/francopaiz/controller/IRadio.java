package org.francopaiz.controller;

import org.francopaiz.model.Cancion;
import org.francopaiz.model.Contacto;

import java.util.ArrayList;

/**
 * Interface que define el contrato para todos los tipos de radio.
 * Permite el polimorfismo entre las diferentes clases de vehículo.
 */
public interface IRadio {

    // Métodos de encendido/apagado
    void prender();
    void apagar();
    boolean estaEncendido();

    // Métodos de volumen
    void aumentarVolumen();
    void disminuirVolumen();
    int obtenerVolumen();

    // Métodos de modo radio
    void alternarBanda();
    String obtenerBanda();
    void ajustarFrecuencia(double cambio);
    double obtenerFrecuencia();
    boolean almacenarEmisora(int indice);
    boolean recuperarEmisora(int indice);
    String[] obtenerEmisorasGuardadas();

    // Métodos de modo
    void definirModo(String modo);
    String obtenerModo();

    // Métodos de reproducción
    void definirFuente(String fuente);
    String obtenerFuente();
    void avanzarCancion();
    void retrocederCancion();
    Cancion obtenerCancionActual();
    ArrayList<Cancion> obtenerListaCanciones();

    // Métodos de teléfono
    void vincularTelefono();
    void desvincularTelefono();
    boolean hayTelefonoVinculado();
    ArrayList<Contacto> obtenerContactos();

    boolean realizarLlamada(int indice);
    void colgarLlamada();
    boolean hayLlamadaEnCurso();
    Contacto obtenerContactoEnLlamada();

    // Métodos de estado
    String obtenerEstadoActual();
    String obtenerTipoVehiculo();
}
