package Ejercico5_2;
public class Alumno {
    private String dni;
    private String nombre;
    private double notaMedia;

    public Alumno(String dni, String nombre, double notaMedia) {
        this.dni = dni;
        this.nombre = nombre;
        this.notaMedia = notaMedia;
    }

    public String getDni() { return dni; }
    public String getNombre() { return nombre; }
    public double getNotaMedia() { return notaMedia; }

    @Override
    public String toString() {
        return nombre + " (DNI: " + dni + ", Nota media: " + notaMedia + ")";
    }

    // Para guardar en archivo
    public String toFileString() {
        return dni + ";" + nombre + ";" + notaMedia;
    }

    // Para leer desde archivo
    public static Alumno fromFileString(String linea) {
        String[] partes = linea.split(";");
        if (partes.length == 3) {
            return new Alumno(partes[0], partes[1], Double.parseDouble(partes[2]));
        }
        return null;
    }
}
