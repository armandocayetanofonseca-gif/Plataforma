package org.example;

public class Serie extends Contenido {
    private int numerotemporadas;
    private int episodios;

    public Serie() {
    }

    public Serie(String titulo, String genero, double duracion, int numerotemporadas, int episodios) {
        super(titulo, genero, duracion);
        setNumerotemporadas(numerotemporadas);
        this.episodios = episodios;
    }

    public int getNumerotemporadas() { return numerotemporadas; }
    public void setNumerotemporadas(int numerotemporadas) { this.numerotemporadas = numerotemporadas; }

    @Override
    public String obtenerTipoContenido() {
        return "Serie";
    }

    @Override
    public int numeroDeEpisodios() {
        return this.episodios;
    }

    @Override
    public String obtenerDatosParticulares() {
        return "Temporadas: " + getNumerotemporadas() + " | Episodios: " + numeroDeEpisodios();
    }
}