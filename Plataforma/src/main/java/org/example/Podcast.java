package org.example;

public class Podcast extends Contenido {
    private String anfitrion;
    private int episodios;

    public Podcast() {
    }

    public Podcast(String titulo, String genero, double duracion, String anfitrion, int episodios) {
        super(titulo, genero, duracion);
        this.anfitrion = anfitrion;
        this.episodios = episodios;
    }

    public String getAnfitrion() { return anfitrion; }
    public void setAnfitrion(String anfitrion) { this.anfitrion = anfitrion; }

    @Override
    public String obtenerTipoContenido() {
        return "Podcast";
    }

    @Override
    public int numeroDeEpisodios() {
        return this.episodios;
    }

    @Override
    public String obtenerDatosParticulares() {
        return "Anfitrion: " + getAnfitrion() + " | Episodios: " + numeroDeEpisodios();
    }
}