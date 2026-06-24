
package modelos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pago {
    private int venta_id, metodo_id;
    private BigDecimal monto;
    private LocalDateTime fecha;
    private String estado, observacion;

    public int getVenta_id() {
        return venta_id;
    }

    public void setVenta_id(int venta_id) {
        this.venta_id = venta_id;
    }

    public int getMetodo_id() {
        return metodo_id;
    }

    public void setMetodo_id(int metodo_id) {
        this.metodo_id = metodo_id;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }
    
    
}
