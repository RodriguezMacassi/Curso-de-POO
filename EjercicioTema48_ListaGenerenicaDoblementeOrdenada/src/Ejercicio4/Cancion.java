package Ejercicio4;

public class Cancion {
    private String titulo;
    private String artista;
    private double duracion; // en minutos

    public Cancion(String titulo, String artista, double duracion) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracion = duracion;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public double getDuracion() {
        return duracion;
    }

    @Override
    public String toString() {
        return "\"" + titulo + "\" - " + artista + " (" + duracion + " min)";
    }
}

