/*46 - Estructuras dinámicas: Listas genéricas
 * Continuando con el tema de listas trabajaremos con las listas genéricas. Una lista se comporta como genérica cuando las inserciones y extracciones se realizan en cualquier parte de la lista. Codificaremos una serie de métodos para administrar listas genéricas.

Métodos a desarrollar:
Inserta un nodo en la posición (pos) y con la información que hay en el parámetro x.
void insertar(int pos, int x)
Extrae la información del nodo de la posición indicada (pos). Se debe eliminar el nodo.
int extraer(int pos)
Borra el nodo de la posición (pos).
void borrar(int pos)
Intercambia las informaciones de los nodos de las posiciones pos1 y pos2.
void intercambiar(int pos1,int pos2)
Retorna el valor del nodo con mayor información.
int mayor()
Retorna la posición del nodo con mayor información.
int posMayor()
Retorna la cantidad de nodos de la lista.
int cantidad()
Debe retornar true si la lista está ordenada de menor a mayor, false en caso contrario.
boolean ordenada()
Debe retornar true si existe la información que llega en el parámetro, false en caso contrario.
boolean existe(int info)
El método vacía debe retornar true si está vacía y false si no lo está.
boolean vacia()
 * */

package ejercicios;

public class ListaGenerica {


class Nodo {

int info;

Nodo sig;

}


private Nodo raiz;


public ListaGenerica () {

raiz=null;

}


void insertar (int pos, int x)

{

if (pos <= cantidad () + 1) {

Nodo nuevo = new Nodo ();

nuevo.info = x;

if (pos == 1){

nuevo.sig = raiz;

raiz = nuevo;

} else

if (pos == cantidad () + 1) {

Nodo reco = raiz;

while (reco.sig != null) {

reco = reco.sig;

}

reco.sig = nuevo;

nuevo.sig = null;

} else {

Nodo reco = raiz;

for (int f = 1 ; f <= pos - 2 ; f++)

reco = reco.sig;

Nodo siguiente = reco.sig;

reco.sig = nuevo;

nuevo.sig = siguiente;

}

}

}


public int extraer (int pos) {

if (pos <= cantidad ()) {

int informacion;

if (pos == 1) {

informacion = raiz.info;

raiz = raiz.sig;

} else {

Nodo reco;

reco = raiz;

for (int f = 1 ; f <= pos - 2 ; f++)

reco = reco.sig;

Nodo prox = reco.sig;

reco.sig = prox.sig;

informacion = prox.info;

}

return informacion;

}

else

return Integer.MAX_VALUE;

}


public void borrar (int pos)

{

if (pos <= cantidad ()) {

if (pos == 1) {

raiz = raiz.sig;

} else {

Nodo reco;

reco = raiz;

for (int f = 1 ; f <= pos - 2 ; f++)

reco = reco.sig;

Nodo prox = reco.sig;

reco.sig = prox.sig;

}

}

}


public void intercambiar (int pos1, int pos2) {

if (pos1 <= cantidad () && pos2 <= cantidad ()) {

Nodo reco1 = raiz;

for (int f = 1 ; f < pos1 ; f++)

reco1 = reco1.sig;

Nodo reco2 = raiz;

for (int f = 1 ; f < pos2 ; f++)

reco2 = reco2.sig;

int aux = reco1.info;

reco1.info = reco2.info;

reco2.info = aux;

}

}


public int mayor () {

if (!vacia ()) {

int may = raiz.info;

Nodo reco = raiz.sig;

while (reco != null) {

if (reco.info > may)

may = reco.info;

reco = reco.sig;

}

return may;

}

else

return Integer.MAX_VALUE;

}


private boolean vacia() {
	// TODO Auto-generated method stub
	return false;
}


public int posMayor() {

if (!vacia ()) {

int may = raiz.info;

int x=1;

int pos=x;

Nodo reco = raiz.sig;

while (reco != null){

if (reco.info > may) {

may = reco.info;

pos=x;

}

reco = reco.sig;

x++;

}

return pos;

}

else

return Integer.MAX_VALUE;

}


public int cantidad ()

{

int cant = 0;

Nodo reco = raiz;

while (reco != null) {

reco = reco.sig;

cant++;

}
return cant;
}

@SuppressWarnings("unused")
public boolean ordenada() {

if (cantidad()>1) {

Nodo reco1=raiz;

Nodo reco2=raiz.sig;

while (reco2!=null) {

}
}

return false;

}


public boolean vacia1 ()

{

if (raiz == null)

return true;

else

return false;

}


public void imprimir ()

{

Nodo reco = raiz;

while (reco != null) {

System.out.print (reco.info + "-");

reco = reco.sig;

}

System.out.println();

}


public static void main(String[] ar) {

ListaGenerica lg=new ListaGenerica();

lg.insertar (1, 10);

lg.insertar (2, 20);

lg.insertar (3, 30);

lg.insertar (4, 15);

lg.insertar (5, 115);

lg.imprimir ();

System.out.println ("Luego de Borrar el primero");

lg.borrar (1);

lg.imprimir ();

System.out.println ("Luego de Extraer el segundo");

lg.extraer (2);

lg.imprimir ();

System.out.println ("Luego de Intercambiar el primero con el tercero");

lg.intercambiar (1, 3);

lg.imprimir ();

if (lg.existe(20))

System.out.println("Se encuentra el 20 en la lista");

else

System.out.println("No se encuentra el 20 en la lista");

System.out.println("La posición del mayor es:"+lg.posMayor());

if (lg.ordenada())

System.out.println("La lista está ordenada de menor a mayor");

else

System.out.println("La lista no está ordenada de menor a mayor");

}


private boolean existe(int i) {
	// TODO Auto-generated method stub
	return false;
}

}
