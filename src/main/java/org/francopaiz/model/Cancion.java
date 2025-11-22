package org.francopaiz.model;
/**
 * Clase que representa una canción con su información básica.
 * Se utiliza en el modo reproducción del radio.
 */
public class Cancion {

    private String titulo;
    private String tiempo;
    private String artista;
    private String categoria;

    /**
     * Constructor de la clase Cancion.
     * @param titulo Nombre de la canción
     * @param tiempo Duración en formato "mm:ss"
     * @param artista Nombre del artista o banda
     * @param categoria Género musical
     */
    public Cancion(String titulo, String tiempo, String artista, String categoria) {
        this.titulo = titulo;
        this.tiempo = tiempo;
        this.artista = artista;
        this.categoria = categoria;
    }

    public String obtenerTitulo() {
        return titulo;
    }

    public String obtenerTiempo() {
        return tiempo;
    }

    public String obtenerArtista() {
        return artista;
    }

    public String obtenerCategoria() {
        return categoria;
    }

    @Override
    public String toString() {
        return titulo + " - " + artista + " [" + tiempo + "] (" + categoria + ")";
    }
}