package org.example;

public abstract class Contenido {
    private String titulo;
    private String genero;
    private double duracion; // En minutos, como lo manejas en tu Main

    public Contenido() {
    }

    public Contenido(String titulo, String genero, double duracion) {
        setTitulo(titulo);
        setGenero(genero);
        setDuracion(duracion);
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public double getDuracion() { return duracion; }
    public void setDuracion(double duracion) {
        if (duracion > 0) {
            this.duracion = duracion;
        } else {
            System.out.println("Duración no valida.");
        }
    }

    public void reproducir() {
        System.out.println("Reproduciendo: " + '"' + titulo + '"' );
    }

    public double obtenerTiempoTotal() {
        return this.duracion;
    }

    public String obtenerDatosGenerales() {
        return "Titulo: " + titulo + " / Genero: " + genero + " / Duracion: " + duracion + " min.";
    }

    public abstract String obtenerTipoContenido();
    public abstract int numeroDeEpisodios();
    public abstract String obtenerDatosParticulares();

    @Override
    public String toString() {
        return "Tipo: " + obtenerTipoContenido() + "\n" +
                obtenerDatosGenerales() + "\n" +
                "Particulares: " + obtenerDatosParticulares() + "\n";
    }
}