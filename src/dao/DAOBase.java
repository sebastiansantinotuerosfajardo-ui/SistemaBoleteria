
package dao;

import javax.swing.JOptionPane;

public abstract class DAOBase {
    protected String agregarError(String actual, String nuevo) {
        if (actual == null || actual.isEmpty()) {
            return "» " + nuevo;
        }
        return actual + "\n» " + nuevo;
    }

    protected void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
