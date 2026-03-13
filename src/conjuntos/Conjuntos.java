package conjuntos;

import java.util.Arrays;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class Conjuntos <T> implements Conjuntable<T>, Iterator<T> {
    private T[] data;
    private int nElem, pos;
    private static final int SIZE = 20;

    public Conjuntos(){
        this(SIZE);
    }

    public Conjuntos(int size){
        data = (T[]) new Object[size > 0 ? size : SIZE];
        Arrays.fill(data, null);
        nElem = pos = 0;
    }

    public Conjuntos(Conjuntos<T> set){
        this.data = Arrays.copyOf(set.data, set.data.length);
        this.nElem = set.nElem;
    }

    @Override
    public boolean vacio() {
        return nElem == 0;
    }

    @Override
    public void limpia() {
        Arrays.fill(data, null);
        nElem = 0;
    }

    @Override
    public void agregar(T elemento) {
        if(elemento == null) return;  // ← ignora nulls
        if(contiene(elemento) == -1){
            if(nElem >= data.length){
                data = Arrays.copyOf(data, data.length + 1);
            }
            data[nElem++] = elemento;
        }
    }

    @Override
    public void elimianr(T elemento) {
        data[contiene(elemento)] = null;
    }

    @Override
    public int contiene(T elemento) {
        return contiene(elemento, 0);
    }

    public int contiene(T elemento, int index){
        if(index == data.length){
            return -1;
        }
        if(data[index] == null){
            return contiene(elemento, index + 1);
        }
        if(data[index].equals(elemento)){
            return index;
        }
        return contiene(elemento, index + 1);
    }

    @Override
    public Conjuntos<T> union(Conjuntos<T> set) {
        Conjuntos<T> nuevo = new Conjuntos<T>(this);
        // a {13 5 7 3} set {5 3 20 2}
        //nuevo {13 5 7 3 20 2}
        for (int i = 0; i < set.data.length; i++){
            if(nuevo.contiene(set.data[i]) == -1){ //no esta
                nuevo.agregar(set.data[i]); //lo agrego en nuevo
            }
        }
        return nuevo;
    }

    @Override
    public Conjuntos<T> interseccion(Conjuntos<T> set) {
        Conjuntos<T> nuevo = new Conjuntos<>();
        for(int i = 0; i < this.nElem; i++){
            if(set.contiene(this.data[i]) != -1){
                nuevo.agregar(this.data[i]);
            }
        }
        return nuevo;
    }

    @Override
    public Conjuntos<T> diferencia(Conjuntos<T> set) {
        Conjuntos<T> nuevo = new Conjuntos<>();
        for(int i = 0; i < this.nElem; i++){
            if(set.contiene(this.data[i]) == -1){
                nuevo.agregar(this.data[i]);
            }
        }
        return nuevo;
    }

    @Override
    public boolean subconjunto(Conjuntos<T> set) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] != null && set.contiene(data[i]) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean hasNext() {
        return pos < nElem;
    }

    @Override
    public T next() throws NoSuchElementException {
        if(hasNext()){
            return data[pos++];
        }
        throw new NoSuchElementException("No hay mas elementos");
    }

    public int getnElem() {
        return nElem;
    }

    public T[] getData(){
        return data;
    }

    @Override
    public String toString() {
        StringBuilder cadena = new StringBuilder("{");
        for (int i = 0; i < nElem; i++) {
            cadena.append(data[i]);
            if (i < nElem - 1) cadena.append(", ");
        }
        cadena.append("}");
        return nElem + " Elementos: " + cadena;
    }
}