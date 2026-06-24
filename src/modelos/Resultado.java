
package modelos;

import java.util.ArrayList;
import java.util.List;

public class Resultado<T> {

    private T dato;
    private List<T> lista;
    private boolean error;

    public Resultado() {
        this.lista = new ArrayList<>();
        this.error = false;
    }

    public T getDato() {
        return dato;
    }

    public void setDato(T dato) {
        this.dato = dato;
    }

    public List<T> getLista() {
        return lista;
    }

    public void setLista(List<T> lista) {
        this.lista = lista;
    }

    public boolean isError() {
        return error;
    }

    public void setError(boolean error) {
        this.error = error;
    }
   

}
