
package vistas;

import controladores.MetodoPagoController;
import javax.swing.table.DefaultTableModel;
import modelos.MetodoPago;
import modelos.Resultado;
import javax.swing.JOptionPane;

public class PanelMetodoPago extends javax.swing.JPanel {

    MetodoPago metodoPago = new MetodoPago();    
    MetodoPagoController ctrMP = new MetodoPagoController();
    private DefaultTableModel modeloTabla;
    private MetodoPago metodoSeleccionado = null;
    
    public PanelMetodoPago() {
        initComponents();
        cargarLista();
        
        tbMetodosPago.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tbMetodosPago.getSelectedRow() != -1) {
                int filaSeleccionada = tbMetodosPago.getSelectedRow();
                int id = (int) tbMetodosPago.getValueAt(filaSeleccionada, 0);
                String descripcion = (String) tbMetodosPago.getValueAt(filaSeleccionada, 1);

                metodoSeleccionado = new MetodoPago();
                metodoSeleccionado.setId(id);
                metodoSeleccionado.setDescripcion(descripcion);

                txtDescripcion.setText(descripcion);
            }
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtDescripcion = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbMetodosPago = new javax.swing.JTable();
        btnGuardar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnActualizar = new javax.swing.JButton();

        jLabel1.setText("REGISTRO DE METODO DE PAGO");

        jLabel2.setText("Descripcion");

        txtDescripcion.setToolTipText("Minimo 4 caracteres. Maximo 30");

        tbMetodosPago.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tbMetodosPago);

        btnGuardar.setText("GUARDAR");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnModificar.setText("MODIFICAR");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnNuevo.setText("NUEVO");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnEliminar.setText("ELIMINAR");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnActualizar.setText("ACTUALIZAR TABLA");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(jLabel1)
                        .addGroup(layout.createSequentialGroup()
                            .addComponent(jLabel2)
                            .addGap(62, 62, 62)
                            .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 289, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnActualizar)
                    .addComponent(btnLimpiar)
                    .addComponent(btnGuardar)
                    .addComponent(btnModificar)
                    .addComponent(btnNuevo)
                    .addComponent(btnEliminar))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnGuardar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnModificar)
                        .addGap(18, 18, 18)
                        .addComponent(btnNuevo)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminar)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar)
                        .addGap(18, 18, 18)
                        .addComponent(btnActualizar))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (txtDescripcion.getText().trim().isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "La descripción no puede estar vacía.");
            return;
        }

        if (!txtDescripcion.getText().matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{3,50}$")) {
            javax.swing.JOptionPane.showMessageDialog(this, "La descripción debe tener entre 3 y 50 letras y solo puede contener texto.");
            return;
        }

        metodoPago.setDescripcion(txtDescripcion.getText());

        Resultado<MetodoPago> resultado = ctrMP.registrar(metodoPago);
        
        if (!resultado.isError()) {
            JOptionPane.showMessageDialog(this, "Método de pago registrado exitosamente");
            cargarLista();
            txtDescripcion.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar método de pago", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        // TODO add your handling code here:
        if (metodoSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un método de pago de la tabla para modificar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String nuevaDescripcion = txtDescripcion.getText().trim();
        if (nuevaDescripcion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese una descripción", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!nuevaDescripcion.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{3,50}$")) {
            JOptionPane.showMessageDialog(this, "La descripción debe tener entre 3 y 50 letras", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        metodoSeleccionado.setDescripcion(nuevaDescripcion);
        
        Resultado<MetodoPago> res = ctrMP.actualizar(metodoSeleccionado);
        if (!res.isError()) {
            JOptionPane.showMessageDialog(this, "Método de pago modificado correctamente");
            limpiar();
            cargarLista();
        } else {
            JOptionPane.showMessageDialog(this, "Error al modificar método de pago", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        // TODO add your handling code here:
        limpiar();
        txtDescripcion.requestFocus();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        // TODO add your handling code here:
        if (metodoSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un método de pago de la tabla para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar el método de pago: " + metodoSeleccionado.getDescripcion() + "?",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            Resultado<MetodoPago> res = ctrMP.eliminar(metodoSeleccionado.getId());
            if (!res.isError()) {
                JOptionPane.showMessageDialog(this, "Método de pago eliminado correctamente");
                limpiar();
                cargarLista();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar método de pago", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        // TODO add your handling code here:
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarActionPerformed
        // TODO add your handling code here:
        cargarLista();
    }//GEN-LAST:event_btnActualizarActionPerformed

    private void cargarLista() {
        modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Descripcion");

        Resultado<MetodoPago> lista = ctrMP.listar();

        if (lista != null && lista.getLista() != null) {
            for (MetodoPago mp : lista.getLista()) {
                modeloTabla.addRow(new Object[]{
                    mp.getId(),
                    mp.getDescripcion()
                });
            }
        }

        tbMetodosPago.setModel(modeloTabla);
    }
    
    private void limpiar() {
        txtDescripcion.setText("");
        metodoSeleccionado = null;
        if (tbMetodosPago.getRowCount() > 0) {
            tbMetodosPago.clearSelection();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbMetodosPago;
    private javax.swing.JTextField txtDescripcion;
    // End of variables declaration//GEN-END:variables
}
