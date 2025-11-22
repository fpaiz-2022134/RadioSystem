package org.francopaiz.model;

/**
 * Clase que representa un contacto telefónico.
 * Se utiliza en el modo teléfono del radio.
 */
public class Contacto {

    private String nombreCompleto;
    private String telefono;

    /**
     * Constructor de la clase Contacto.
     * @param nombreCompleto Nombre del contacto
     * @param telefono Número telefónico
     */
    public Contacto(String nombreCompleto, String telefono) {
        this.nombreCompleto = nombreCompleto;
        this.telefono = telefono;
    }

    public String obtenerNombre() {
        return nombreCompleto;
    }

    public String obtenerTelefono() {
        return telefono;
    }

    @Override
    public String toString() {
        return nombreCompleto + " - " + telefono;
    }
}