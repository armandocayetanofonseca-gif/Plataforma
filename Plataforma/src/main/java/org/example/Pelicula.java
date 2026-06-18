package org.example;

public class Pelicula extends Contenido {
    private String director;

    public Pelicula() {
    }

    public Pelicula(String titulo, String genero, double duracion, String director) {
        super(titulo, genero, duracion);
        setDirector(director);
    }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    @Override
    public String obtenerTipoContenido() {
        return "Pelicula";
    }

    @Override
    public int numeroDeEpisodios() {
        return 0; // Las películas no manejan episodios
    }

    @Override
    public String obtenerDatosParticulares() {
        return "Director: " + getDirector();
    }
}