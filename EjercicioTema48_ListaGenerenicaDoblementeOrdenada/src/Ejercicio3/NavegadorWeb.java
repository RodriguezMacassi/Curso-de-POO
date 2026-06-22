package Ejercicio3;
public class NavegadorWeb {
    private Nodo<Pagina> actual;

    public NavegadorWeb() {
        actual = null;
    }

    // 1. Visitar una nueva página
    public void visitar(String url, String titulo) {
        Nodo<Pagina> nuevo = new Nodo<>(new Pagina(url, titulo));
        if (actual != null) {
            nuevo.ant = actual;
            actual.sig = nuevo;
        }
        actual = nuevo;
        System.out.println("Visitando: " + titulo + " (" + url + ")");
    }

    // 2. Retroceder a la página anterior
    public void retroceder() {
        if (actual != null && actual.ant != null) {
            actual = actual.ant;
            System.out.println("Retrocediendo a: " + actual.info);
        } else {
            System.out.println("No hay página anterior.");
        }
    }

    // 3. Avanzar a la página siguiente
    public void avanzar() {
        if (actual != null && actual.sig != null) {
            actual = actual.sig;
            System.out.println("Avanzando a: " + actual.info);
        } else {
            System.out.println("No hay página siguiente.");
        }
    }

    // 4. Mostrar la página actual
    public void mostrarActual() {
        if (actual != null) {
            System.out.println("Página actual: " + actual.info);
        } else {
            System.out.println("No hay páginas en el historial.");
        }
    }

    // 5. Mostrar todo el historial
    public void mostrarHistorial() {
        if (actual == null) {
            System.out.println("Historial vacío.");
            return;
        }
        Nodo<Pagina> inicio = actual;
        while (inicio.ant != null) inicio = inicio.ant;
        System.out.println("\nHistorial de navegación:");
        while (inicio != null) {
            System.out.println(" - " + inicio.info);
            inicio = inicio.sig;
        }
    }
}
