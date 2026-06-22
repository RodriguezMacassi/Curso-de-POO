package Ejercicio4_2;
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

/*Canción añadida: "Imagine" - John Lennon (3.1 min)
Canción añadida: "Bohemian Rhapsody" - Queen (5.9 min)
Canción añadida: "Hotel California" - Eagles (6.3 min)
Reproducción automática:
▶ "Imagine" - John Lennon (3.1 min)
▶ "Bohemian Rhapsody" - Queen (5.9 min)
▶ "Hotel California" - Eagles (6.3 min)
Fin de la lista.
Modo aleatorio:
▶ "Hotel California" - Eagles (6.3 min)
▶ "Imagine" - John Lennon (3.1 min)
▶ "Bohemian Rhapsody" - Queen (5.9 min)
Fin del modo aleatorio.
*/