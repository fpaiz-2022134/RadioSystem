package org.francopaiz.model;

import java.util.ArrayList;

/**
 * Radio para vehículos Clase B.
 * Funcionalidades adicionales: Remarcar último contacto y Tarjetas de presentación.
 */
public class RadioTipoB extends Radio {

    private Contacto contactoReciente;
    private ArrayList<String> listaTarjetas;

    /**
     * Constructor que inicializa el radio Tipo B.
     */
    public RadioTipoB() {
        super();
        this.contactoReciente = null;
        this.listaTarjetas = new ArrayList<>();
        cargarTarjetasPrueba();
    }

    /**
     * Carga tarjetas de presentación de prueba.
     */
    private void cargarTarjetasPrueba() {
        listaTarjetas.add("Ing. Roberto Méndez - Gerente TI - rmendez@empresa.com - 5555-1111");
        listaTarjetas.add("Lic. Sofia Herrera - Directora Ventas - sherrera@corp.com - 5555-2222");
        listaTarjetas.add("Dr. Miguel Ángel Torres - Consultor - matorres@consulting.com - 5555-3333");
    }

    /**
     * Llama al último contacto con quien se habló.
     * @return true si se pudo realizar la llamada
     */
    public boolean remarcarUltimo() {
        if (!estaEncendido || !hayTelefonoConectado) {
            return false;
        }
        if (contactoReciente == null) {
            return false;
        }
        if (hayLlamadaActiva) {
            return false;
        }
        contactoActual = contactoReciente;
        hayLlamadaActiva = true;
        return true;
    }

    /**
     * Obtiene el último contacto llamado.
     * @return Último contacto o null
     */
    public Contacto obtenerContactoReciente() {
        return contactoReciente;
    }

    /**
     * Obtiene la lista de tarjetas de presentación.
     * @return Lista de tarjetas
     */
    public ArrayList<String> obtenerTarjetas() {
        return listaTarjetas;
    }

    /**
     * Agrega una tarjeta de presentación.
     * @param tarjeta Información de la tarjeta
     */
    public void agregarTarjeta(String tarjeta) {
        if (estaEncendido) {
            listaTarjetas.add(tarjeta);
        }
    }

    @Override
    public boolean realizarLlamada(int indice) {
        boolean resultado = super.realizarLlamada(indice);
        if (resultado) {
            contactoReciente = contactoActual;
        }
        return resultado;
    }

    @Override
    public String obtenerTipoVehiculo() {
        return "B";
    }

    @Override
    public String obtenerEstadoActual() {
        String estadoBase = super.obtenerEstadoActual();

        if (!estaEncendido) {
            return estadoBase;
        }

        StringBuilder estado = new StringBuilder(estadoBase);

        if (modoSeleccionado.equals("TELEFONO")) {
            estado.append("\nÚltimo contacto: ");
            estado.append(contactoReciente != null ? contactoReciente.obtenerNombre() : "Ninguno");
        }

        if (modoSeleccionado.equals("PRODUCTIVIDAD")) {
            estado.append("\n\n--- Tarjetas de Presentación ---");
            if (listaTarjetas.isEmpty()) {
                estado.append("\nNo hay tarjetas guardadas");
            } else {
                for (int i = 0; i < listaTarjetas.size(); i++) {
                    estado.append("\n").append(i + 1).append(". ").append(listaTarjetas.get(i));
                }
            }
        }

        return estado.toString();
    }
}