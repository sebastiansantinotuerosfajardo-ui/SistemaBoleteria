
package modelos;

import java.time.*;

public class Evento {
    private int id, entradas_totales, entradas_disponibles, local_id;
    private String nombre, descripcion, estado;
    private LocalDateTime fecha;

    public Evento() {
        entradas_totales = 0;
        entradas_disponibles = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEntradas_totales() {
        return entradas_totales;
    }

    public void setEntradas_totales(int entradas_totales) {
        this.entradas_totales = entradas_totales;
    }

    public int getEntradas_disponibles() {
        return entradas_disponibles;
    }

    public void setEntradas_disponibles(int entradas_disponibles) {
        this.entradas_disponibles = entradas_disponibles;
    }

    public int getLocal_id() {
        return local_id;
    }

    public void setLocal_id(int local_id) {
        this.local_id = local_id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return nombre;
    }
    
}
