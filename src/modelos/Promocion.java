
package modelos;

import java.util.Optional;

public class Promocion {
    private int id, evento_id;
    private String descripcion;
    private Optional<Double> importe, porcentaje;
    
    public Promocion() {
        importe = null;
        porcentaje = null;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getEvento_id() {
        return evento_id;
    }

    public void setEvento_id(int evento_id) {
        this.evento_id = evento_id;
    }

    public Optional<Double> getImporte() {
        return importe;
    }

    public void setImporte(Optional<Double> importe) {
        this.importe = importe;
    }

    public Optional<Double> getPorcentaje() {
        return porcentaje;
    }

    public void setPorcentaje(Optional<Double> porcentaje) {
        this.porcentaje = porcentaje;
    }

    @Override
    public String toString() {
        return descripcion;
    }
    
    
}
