package org.francopaiz.view;

import org.francopaiz.controller.IRadio;
import org.francopaiz.model.Contacto;
import org.francopaiz.model.RadioTipoA;
import org.francopaiz.model.RadioTipoB;
import org.francopaiz.model.RadioTipoC;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

/**
 * Interfaz gráfica del radio usando Java Swing.
 * Permite interactuar con cualquier tipo de radio mediante polimorfismo.
 */
public class VentanaRadio extends JFrame {

    private IRadio radioControl;
    private JTextArea areaPantalla;
    private JPanel panelBotonesModo;
    private JPanel panelAcciones;

    /**
     * Constructor que inicializa la ventana con el radio especificado.
     * @param radioControl Instancia del radio a controlar
     */
    public VentanaRadio(IRadio radioControl) {
        this.radioControl = radioControl;
        construirInterfaz();
    }

    /**
     * Construye todos los componentes de la interfaz gráfica.
     */
    private void construirInterfaz() {
        setTitle("Radio Mercedes-Benz - Clase " + radioControl.obtenerTipoVehiculo());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(700, 600);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // Panel superior - Pantalla del radio
        JPanel panelPantalla = crearPanelPantalla();
        add(panelPantalla, BorderLayout.NORTH);

        // Panel central - Controles básicos
        JPanel panelControles = crearPanelControles();
        add(panelControles, BorderLayout.CENTER);

        // Panel inferior - Acciones del modo actual
        panelAcciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        panelAcciones.setBorder(BorderFactory.createTitledBorder("Acciones del Modo"));
        add(panelAcciones, BorderLayout.SOUTH);

        refrescarPantalla();
    }

    /**
     * Crea el panel que muestra el estado del radio.
     */
    private JPanel crearPanelPantalla() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder("Pantalla"));

        areaPantalla = new JTextArea(10, 50);
        areaPantalla.setEditable(false);
        areaPantalla.setFont(new Font("Monospaced", Font.PLAIN, 12));
        areaPantalla.setBackground(new Color(30, 30, 30));
        areaPantalla.setForeground(new Color(0, 255, 0));

        JScrollPane scroll = new JScrollPane(areaPantalla);
        panel.add(scroll, BorderLayout.CENTER);

        return panel;
    }

    /**
     * Crea el panel con los controles básicos del radio.
     */
    private JPanel crearPanelControles() {
        JPanel panelPrincipal = new JPanel(new GridLayout(3, 1, 5, 5));

        // Fila 1: Encendido y Volumen
        JPanel filaEncendido = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));

        JButton btnPower = new JButton("ENCENDER/APAGAR");
        btnPower.addActionListener(e -> accionPower());
        filaEncendido.add(btnPower);

        JButton btnVolMenos = new JButton("Vol -");
        btnVolMenos.addActionListener(e -> accionVolumen(-1));
        filaEncendido.add(btnVolMenos);

        JButton btnVolMas = new JButton("Vol +");
        btnVolMas.addActionListener(e -> accionVolumen(1));
        filaEncendido.add(btnVolMas);

        panelPrincipal.add(filaEncendido);

        // Fila 2: Selección de modo
        panelBotonesModo = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        panelBotonesModo.setBorder(BorderFactory.createTitledBorder("Modos"));

        String[] modos = {"Radio", "Reproduccion", "Telefono", "Productividad"};
        String[] modosInterno = {"RADIO", "REPRODUCCION", "TELEFONO", "PRODUCTIVIDAD"};
        for (int i = 0; i < modos.length; i++) {
            JButton btn = new JButton(modos[i]);
            final String modoInterno = modosInterno[i];
            btn.addActionListener(e -> accionCambiarModo(modoInterno));
            panelBotonesModo.add(btn);
        }

        panelPrincipal.add(panelBotonesModo);

        // Fila 3: Panel vacío que se actualizará según el modo
        JPanel filaAcciones = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        filaAcciones.setBorder(BorderFactory.createTitledBorder("Controles de Modo"));
        panelPrincipal.add(filaAcciones);

        return panelPrincipal;
    }

    /**
     * Actualiza el panel de acciones según el modo actual.
     */
    private void actualizarPanelAcciones() {
        panelAcciones.removeAll();

        if (!radioControl.estaEncendido()) {
            panelAcciones.revalidate();
            panelAcciones.repaint();
            return;
        }

        String modo = radioControl.obtenerModo();

        switch (modo) {
            case "RADIO":
                agregarBotonesRadio();
                break;
            case "REPRODUCCION":
                agregarBotonesReproduccion();
                break;
            case "TELEFONO":
                agregarBotonesTelefono();
                break;
            case "PRODUCTIVIDAD":
                agregarBotonesProductividad();
                break;
        }

        panelAcciones.revalidate();
        panelAcciones.repaint();
    }

    /**
     * Agrega botones del modo radio.
     */
    private void agregarBotonesRadio() {
        JButton btnBanda = new JButton("Cambiar AM/FM");
        btnBanda.addActionListener(e -> {
            radioControl.alternarBanda();
            refrescarPantalla();
        });
        panelAcciones.add(btnBanda);

        JButton btnFreqMenos = new JButton("Freq -0.5");
        btnFreqMenos.addActionListener(e -> {
            radioControl.ajustarFrecuencia(-0.5);
            refrescarPantalla();
        });
        panelAcciones.add(btnFreqMenos);

        JButton btnFreqMas = new JButton("Freq +0.5");
        btnFreqMas.addActionListener(e -> {
            radioControl.ajustarFrecuencia(0.5);
            refrescarPantalla();
        });
        panelAcciones.add(btnFreqMas);

        JButton btnGuardar = new JButton("Guardar Emisora");
        btnGuardar.addActionListener(e -> accionGuardarEmisora());
        panelAcciones.add(btnGuardar);

        JButton btnCargar = new JButton("Cargar Emisora");
        btnCargar.addActionListener(e -> accionCargarEmisora());
        panelAcciones.add(btnCargar);
    }

    /**
     * Agrega botones del modo reproducción.
     */
    private void agregarBotonesReproduccion() {
        JButton btnCD = new JButton("CD");
        btnCD.addActionListener(e -> { radioControl.definirFuente("CD"); refrescarPantalla(); });
        panelAcciones.add(btnCD);

        JButton btnMP3 = new JButton("MP3");
        btnMP3.addActionListener(e -> { radioControl.definirFuente("MP3"); refrescarPantalla(); });
        panelAcciones.add(btnMP3);

        JButton btnSpotify = new JButton("SPOTIFY");
        btnSpotify.addActionListener(e -> { radioControl.definirFuente("SPOTIFY"); refrescarPantalla(); });
        panelAcciones.add(btnSpotify);

        JButton btnAnterior = new JButton("|◄ Anterior");
        btnAnterior.addActionListener(e -> { radioControl.retrocederCancion(); refrescarPantalla(); });
        panelAcciones.add(btnAnterior);

        JButton btnSiguiente = new JButton("Siguiente ►|");
        btnSiguiente.addActionListener(e -> { radioControl.avanzarCancion(); refrescarPantalla(); });
        panelAcciones.add(btnSiguiente);
    }

    /**
     * Agrega botones del modo teléfono.
     */
    private void agregarBotonesTelefono() {
        JButton btnConectar = new JButton("Conectar Tel");
        btnConectar.addActionListener(e -> { radioControl.vincularTelefono(); refrescarPantalla(); });
        panelAcciones.add(btnConectar);

        JButton btnDesconectar = new JButton("Desconectar");
        btnDesconectar.addActionListener(e -> { radioControl.desvincularTelefono(); refrescarPantalla(); });
        panelAcciones.add(btnDesconectar);

        JButton btnContactos = new JButton("Ver Contactos");
        btnContactos.addActionListener(e -> accionMostrarContactos());
        panelAcciones.add(btnContactos);

        JButton btnLlamar = new JButton("Llamar");
        btnLlamar.addActionListener(e -> accionLlamar());
        panelAcciones.add(btnLlamar);

        JButton btnColgar = new JButton("Colgar");
        btnColgar.addActionListener(e -> { radioControl.colgarLlamada(); refrescarPantalla(); });
        panelAcciones.add(btnColgar);

        agregarBotonesTelefonoEspecificos();
    }

    /**
     * Agrega botones específicos de teléfono según el tipo de vehículo.
     */
    private void agregarBotonesTelefonoEspecificos() {
        String tipo = radioControl.obtenerTipoVehiculo();

        switch (tipo) {
            case "A":
                RadioTipoA radioA = (RadioTipoA) radioControl;
                JButton btnSpeaker = new JButton("Speaker");
                btnSpeaker.addActionListener(e -> { radioA.activarSpeaker(); refrescarPantalla(); });
                panelAcciones.add(btnSpeaker);

                JButton btnAuric = new JButton("Auriculares");
                btnAuric.addActionListener(e -> { radioA.activarAuriculares(); refrescarPantalla(); });
                panelAcciones.add(btnAuric);
                break;

            case "B":
                RadioTipoB radioB = (RadioTipoB) radioControl;
                JButton btnRemarcar = new JButton("Remarcar Último");
                btnRemarcar.addActionListener(e -> {
                    if (!radioB.remarcarUltimo()) {
                        mostrarMensajeError("No hay contacto reciente o no se puede llamar");
                    }
                    refrescarPantalla();
                });
                panelAcciones.add(btnRemarcar);
                break;

            case "C":
                RadioTipoC radioC = (RadioTipoC) radioControl;
                JButton btnEspera = new JButton("Poner en Espera");
                btnEspera.addActionListener(e -> { radioC.pausarLlamada(); refrescarPantalla(); });
                panelAcciones.add(btnEspera);

                JButton btnReanudar = new JButton("Reanudar");
                btnReanudar.addActionListener(e -> { radioC.reanudarLlamada(); refrescarPantalla(); });
                panelAcciones.add(btnReanudar);
                break;
        }
    }

    /**
     * Agrega botones del modo productividad según el tipo de vehículo.
     */
    private void agregarBotonesProductividad() {
        String tipo = radioControl.obtenerTipoVehiculo();

        switch (tipo) {
            case "A":
                RadioTipoA radioA = (RadioTipoA) radioControl;
                JButton btnAgregarViaje = new JButton("Agregar Viaje");
                btnAgregarViaje.addActionListener(e -> {
                    String origen = JOptionPane.showInputDialog(this, "Origen:");
                    if (origen != null && !origen.isEmpty()) {
                        String destino = JOptionPane.showInputDialog(this, "Destino:");
                        if (destino != null && !destino.isEmpty()) {
                            String fecha = JOptionPane.showInputDialog(this, "Fecha:");
                            if (fecha != null && !fecha.isEmpty()) {
                                radioA.registrarViaje(origen + " - " + destino + ", " + fecha);
                                refrescarPantalla();
                            }
                        }
                    }
                });
                panelAcciones.add(btnAgregarViaje);
                break;

            case "B":
                RadioTipoB radioB = (RadioTipoB) radioControl;
                JButton btnAgregarTarjeta = new JButton("Agregar Tarjeta");
                btnAgregarTarjeta.addActionListener(e -> {
                    String nombre = JOptionPane.showInputDialog(this, "Nombre:");
                    if (nombre != null && !nombre.isEmpty()) {
                        String cargo = JOptionPane.showInputDialog(this, "Cargo:");
                        String email = JOptionPane.showInputDialog(this, "Email:");
                        String tel = JOptionPane.showInputDialog(this, "Teléfono:");
                        radioB.agregarTarjeta(nombre + " - " + cargo + " - " + email + " - " + tel);
                        refrescarPantalla();
                    }
                });
                panelAcciones.add(btnAgregarTarjeta);
                break;

            case "C":
                JLabel lblInfo = new JLabel("Pronósticos mostrados en pantalla");
                panelAcciones.add(lblInfo);
                break;
        }
    }

    // ==================== ACCIONES ====================

    private void accionPower() {
        if (radioControl.estaEncendido()) {
            radioControl.apagar();
        } else {
            radioControl.prender();
        }
        refrescarPantalla();
    }

    private void accionVolumen(int cambio) {
        if (!validarEncendido()) return;

        if (cambio > 0) {
            radioControl.aumentarVolumen();
        } else {
            radioControl.disminuirVolumen();
        }
        refrescarPantalla();
    }

    private void accionCambiarModo(String modo) {
        if (!validarEncendido()) return;
        radioControl.definirModo(modo);
        refrescarPantalla();
    }

    private void accionGuardarEmisora() {
        if (!validarEncendido()) return;

        String input = JOptionPane.showInputDialog(this, "Ingrese posición (0-49):");
        if (input != null) {
            try {
                int pos = Integer.parseInt(input);
                if (!radioControl.almacenarEmisora(pos)) {
                    mostrarMensajeError("Posición inválida (0-49)");
                } else {
                    JOptionPane.showMessageDialog(this, "Emisora guardada en posición " + pos);
                }
            } catch (NumberFormatException e) {
                mostrarMensajeError("Ingrese un número válido");
            }
        }
        refrescarPantalla();
    }

    private void accionCargarEmisora() {
        if (!validarEncendido()) return;

        // Mostrar emisoras guardadas
        String[] emisoras = radioControl.obtenerEmisorasGuardadas();
        StringBuilder lista = new StringBuilder("Emisoras guardadas:\n");
        boolean hayEmisoras = false;

        for (int i = 0; i < emisoras.length; i++) {
            if (emisoras[i] != null) {
                lista.append(emisoras[i]).append("\n");
                hayEmisoras = true;
            }
        }

        if (!hayEmisoras) {
            mostrarMensajeError("No hay emisoras guardadas");
            return;
        }

        String input = JOptionPane.showInputDialog(this, lista + "\nIngrese posición a cargar:");
        if (input != null) {
            try {
                int pos = Integer.parseInt(input);
                if (!radioControl.recuperarEmisora(pos)) {
                    mostrarMensajeError("No hay emisora en esa posición");
                }
            } catch (NumberFormatException e) {
                mostrarMensajeError("Ingrese un número válido");
            }
        }
        refrescarPantalla();
    }

    private void accionMostrarContactos() {
        if (!validarEncendido()) return;

        if (!radioControl.hayTelefonoVinculado()) {
            mostrarMensajeError("No hay teléfono conectado");
            return;
        }

        ArrayList<Contacto> contactos = radioControl.obtenerContactos();
        StringBuilder lista = new StringBuilder("Contactos:\n");
        for (int i = 0; i < contactos.size(); i++) {
            lista.append(i).append(". ").append(contactos.get(i)).append("\n");
        }
        JOptionPane.showMessageDialog(this, lista.toString());
    }

    private void accionLlamar() {
        if (!validarEncendido()) return;

        if (!radioControl.hayTelefonoVinculado()) {
            mostrarMensajeError("No hay teléfono conectado");
            return;
        }

        if (radioControl.hayLlamadaEnCurso()) {
            mostrarMensajeError("Ya hay una llamada en curso");
            return;
        }

        ArrayList<Contacto> contactos = radioControl.obtenerContactos();
        StringBuilder lista = new StringBuilder("Seleccione contacto:\n");
        for (int i = 0; i < contactos.size(); i++) {
            lista.append(i).append(". ").append(contactos.get(i)).append("\n");
        }

        String input = JOptionPane.showInputDialog(this, lista.toString());
        if (input != null) {
            try {
                int indice = Integer.parseInt(input);
                if (!radioControl.realizarLlamada(indice)) {
                    mostrarMensajeError("No se pudo realizar la llamada");
                }
            } catch (NumberFormatException e) {
                mostrarMensajeError("Ingrese un número válido");
            }
        }
        refrescarPantalla();
    }

    // ==================== UTILIDADES ====================

    private boolean validarEncendido() {
        if (!radioControl.estaEncendido()) {
            mostrarMensajeError("El radio está apagado");
            return false;
        }
        return true;
    }

    private void refrescarPantalla() {
        areaPantalla.setText(radioControl.obtenerEstadoActual());
        actualizarPanelAcciones();
    }

    private void mostrarMensajeError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}