package org.francopaiz.model;

import org.francopaiz.controller.IRadio;

import java.util.ArrayList;

/**
 * Clase base que implementa la funcionalidad común de todos los radios.
 * Contiene la lógica de negocio para los modos radio, reproducción y teléfono.
 */
public class Radio implements IRadio {

    // Atributos de estado general
    protected boolean estaEncendido;
    protected int nivelVolumen;
    protected String modoSeleccionado;

    // Atributos de modo radio
    protected String bandaSeleccionada;
    protected double frecuenciaSintonizada;
    protected double[] listaEmisoras;
    protected String[] listaBandas;

    // Atributos de modo reproducción
    protected ArrayList<Cancion> listaCanciones;
    protected int posicionCancion;
    protected String fuenteSeleccionada;

    // Atributos de modo teléfono
    protected ArrayList<Contacto> listaContactos;
    protected boolean hayTelefonoConectado;
    protected boolean hayLlamadaActiva;
    protected Contacto contactoActual;

    // Constantes
    protected static final int VOLUMEN_MIN = 0;
    protected static final int VOLUMEN_MAX = 100;
    protected static final double FM_MIN = 87.5;
    protected static final double FM_MAX = 108.0;
    protected static final double AM_MIN = 530.0;
    protected static final double AM_MAX = 1700.0;
    protected static final int MAX_EMISORAS = 50;

    /**
     * Constructor que inicializa el radio con valores por defecto.
     */
    public Radio() {
        this.estaEncendido = false;
        this.nivelVolumen = 50;
        this.modoSeleccionado = "RADIO";
        this.bandaSeleccionada = "FM";
        this.frecuenciaSintonizada = FM_MIN;
        this.listaEmisoras = new double[MAX_EMISORAS];
        this.listaBandas = new String[MAX_EMISORAS];
        this.listaCanciones = new ArrayList<>();
        this.posicionCancion = 0;
        this.fuenteSeleccionada = "CD";
        this.listaContactos = new ArrayList<>();
        this.hayTelefonoConectado = false;
        this.hayLlamadaActiva = false;
        this.contactoActual = null;

        cargarDatosPrueba();
    }

    /**
     * Carga datos de prueba para canciones y contactos.
     */
    protected void cargarDatosPrueba() {
        // Canciones de prueba
        listaCanciones.add(new Cancion("Bohemian Rhapsody", "5:55", "Queen", "Rock"));
        listaCanciones.add(new Cancion("Hotel California", "6:30", "Eagles", "Rock"));
        listaCanciones.add(new Cancion("Billie Jean", "4:54", "Michael Jackson", "Pop"));
        listaCanciones.add(new Cancion("Sweet Child O Mine", "5:56", "Guns N Roses", "Rock"));
        listaCanciones.add(new Cancion("Smells Like Teen Spirit", "5:01", "Nirvana", "Grunge"));

        // Contactos de prueba
        listaContactos.add(new Contacto("Juan Pérez", "5555-1234"));
        listaContactos.add(new Contacto("María García", "5555-5678"));
        listaContactos.add(new Contacto("Carlos López", "5555-9012"));
        listaContactos.add(new Contacto("Ana Martínez", "5555-3456"));
        listaContactos.add(new Contacto("Pedro Sánchez", "5555-7890"));
    }

    @Override
    public void prender() {
        estaEncendido = true;
    }

    @Override
    public void apagar() {
        estaEncendido = false;
        if (hayLlamadaActiva) {
            colgarLlamada();
        }
    }

    @Override
    public boolean estaEncendido() {
        return estaEncendido;
    }

    @Override
    public void aumentarVolumen() {
        if (estaEncendido && nivelVolumen < VOLUMEN_MAX) {
            nivelVolumen++;
        }
    }

    @Override
    public void disminuirVolumen() {
        if (estaEncendido && nivelVolumen > VOLUMEN_MIN) {
            nivelVolumen--;
        }
    }

    @Override
    public int obtenerVolumen() {
        return nivelVolumen;
    }

    @Override
    public void alternarBanda() {
        if (estaEncendido) {
            if (bandaSeleccionada.equals("FM")) {
                bandaSeleccionada = "AM";
                frecuenciaSintonizada = AM_MIN;
            } else {
                bandaSeleccionada = "FM";
                frecuenciaSintonizada = FM_MIN;
            }
        }
    }

    @Override
    public String obtenerBanda() {
        return bandaSeleccionada;
    }

    @Override
    public void ajustarFrecuencia(double cambio) {
        if (!estaEncendido) return;

        double nuevaFrecuencia = frecuenciaSintonizada + cambio;

        if (bandaSeleccionada.equals("FM")) {
            if (nuevaFrecuencia >= FM_MIN && nuevaFrecuencia <= FM_MAX) {
                frecuenciaSintonizada = nuevaFrecuencia;
            }
        } else {
            if (nuevaFrecuencia >= AM_MIN && nuevaFrecuencia <= AM_MAX) {
                frecuenciaSintonizada = nuevaFrecuencia;
            }
        }
    }

    @Override
    public double obtenerFrecuencia() {
        return frecuenciaSintonizada;
    }

    @Override
    public boolean almacenarEmisora(int indice) {
        if (!estaEncendido || indice < 0 || indice >= MAX_EMISORAS) {
            return false;
        }
        listaEmisoras[indice] = frecuenciaSintonizada;
        listaBandas[indice] = bandaSeleccionada;
        return true;
    }

    @Override
    public boolean recuperarEmisora(int indice) {
        if (!estaEncendido || indice < 0 || indice >= MAX_EMISORAS) {
            return false;
        }
        if (listaBandas[indice] == null || listaEmisoras[indice] == 0) {
            return false;
        }
        bandaSeleccionada = listaBandas[indice];
        frecuenciaSintonizada = listaEmisoras[indice];
        return true;
    }

    @Override
    public String[] obtenerEmisorasGuardadas() {
        String[] emisoras = new String[MAX_EMISORAS];
        for (int i = 0; i < MAX_EMISORAS; i++) {
            if (listaBandas[i] != null && listaEmisoras[i] != 0) {
                emisoras[i] = "[" + i + "] " + listaBandas[i] + " " + listaEmisoras[i];
            }
        }
        return emisoras;
    }

    @Override
    public void definirModo(String modo) {
        if (estaEncendido) {
            this.modoSeleccionado = modo;
        }
    }

    @Override
    public String obtenerModo() {
        return modoSeleccionado;
    }

    @Override
    public void definirFuente(String fuente) {
        if (estaEncendido) {
            this.fuenteSeleccionada = fuente;
        }
    }

    @Override
    public String obtenerFuente() {
        return fuenteSeleccionada;
    }

    @Override
    public void avanzarCancion() {
        if (estaEncendido && !listaCanciones.isEmpty()) {
            posicionCancion = (posicionCancion + 1) % listaCanciones.size();
        }
    }

    @Override
    public void retrocederCancion() {
        if (estaEncendido && !listaCanciones.isEmpty()) {
            posicionCancion = (posicionCancion - 1 + listaCanciones.size()) % listaCanciones.size();
        }
    }

    @Override
    public Cancion obtenerCancionActual() {
        if (listaCanciones.isEmpty()) {
            return null;
        }
        return listaCanciones.get(posicionCancion);
    }

    @Override
    public ArrayList<Cancion> obtenerListaCanciones() {
        return listaCanciones;
    }

    @Override
    public void vincularTelefono() {
        if (estaEncendido) {
            hayTelefonoConectado = true;
        }
    }

    @Override
    public void desvincularTelefono() {
        if (estaEncendido) {
            if (hayLlamadaActiva) {
                colgarLlamada();
            }
            hayTelefonoConectado = false;
        }
    }

    @Override
    public boolean hayTelefonoVinculado() {
        return hayTelefonoConectado;
    }

    @Override
    public ArrayList<Contacto> obtenerContactos() {
        return listaContactos;
    }

    @Override
    public boolean realizarLlamada(int indice) {
        if (!estaEncendido || !hayTelefonoConectado) {
            return false;
        }
        if (indice < 0 || indice >= listaContactos.size()) {
            return false;
        }
        if (hayLlamadaActiva) {
            return false;
        }
        contactoActual = listaContactos.get(indice);
        hayLlamadaActiva = true;
        return true;
    }

    @Override
    public void colgarLlamada() {
        hayLlamadaActiva = false;
        contactoActual = null;
    }

    @Override
    public boolean hayLlamadaEnCurso() {
        return hayLlamadaActiva;
    }

    @Override
    public Contacto obtenerContactoEnLlamada() {
        return contactoActual;
    }

    @Override
    public String obtenerEstadoActual() {
        StringBuilder estado = new StringBuilder();

        if (!estaEncendido) {
            return "Radio apagado";
        }

        estado.append("=== RADIO CLASE ").append(obtenerTipoVehiculo()).append(" ===\n");
        estado.append("Estado: Encendido | Volumen: ").append(nivelVolumen).append("\n");
        estado.append("Modo: ").append(modoSeleccionado).append("\n\n");

        switch (modoSeleccionado) {
            case "RADIO":
                estado.append("Banda: ").append(bandaSeleccionada).append("\n");
                estado.append("Frecuencia: ").append(String.format("%.1f", frecuenciaSintonizada));
                estado.append(bandaSeleccionada.equals("FM") ? " MHz" : " kHz");
                break;
            case "REPRODUCCION":
                estado.append("Fuente: ").append(fuenteSeleccionada).append("\n");
                Cancion cancion = obtenerCancionActual();
                if (cancion != null) {
                    estado.append("Reproduciendo: ").append(cancion.toString());
                }
                break;
            case "TELEFONO":
                estado.append("Teléfono: ").append(hayTelefonoConectado ? "Conectado" : "Desconectado").append("\n");
                if (hayLlamadaActiva && contactoActual != null) {
                    estado.append("En llamada con: ").append(contactoActual.obtenerNombre());
                }
                break;
            case "PRODUCTIVIDAD":
                estado.append("Modo productividad activo");
                break;
        }

        return estado.toString();
    }

    @Override
    public String obtenerTipoVehiculo() {
        return "BASE";
    }
}