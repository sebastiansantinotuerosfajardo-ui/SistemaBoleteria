
package vistas;

import controladores.EventoController;
import controladores.PromocionController;
import java.util.List;
import java.util.Optional;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelos.Evento;
import modelos.Promocion;
import modelos.Resultado;
import javax.swing.DefaultComboBoxModel;

public class PanelPromocion extends javax.swing.JPanel {

    Promocion promocion = new Promocion();
    Evento evento = new Evento();
    PromocionController ctrPromo = new PromocionController();
    EventoController ctrEvento = new EventoController();
    private DefaultTableModel modeloTabla;
    private Promocion promocionSeleccionada = null;
    private boolean modoEdicion = false;
    private DefaultComboBoxModel<Promocion> modeloComboPromociones;

    public PanelPromocion() {
        initComponents();
        configurarTabla();
        habilitarDescuento();
        cargarEventos();
        cargarLista();
        cargarComboPromociones();
        habilitarModoRegistro();
        
        tbPromociones.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tbPromociones.getSelectedRow() != -1) {
                int fila = tbPromociones.getSelectedRow();
                int id = (int) tbPromociones.getValueAt(fila, 0);
                String descripcion = (String) tbPromociones.getValueAt(fila, 2);
                String tipo = (String) tbPromociones.getValueAt(fila, 3);
                String valorStr = (String) tbPromociones.getValueAt(fila, 4);
                
                txtDescripcionPromocion.setText(descripcion);
                
                if ("IMPORTE".equals(tipo)) {
                    rbImporte.setSelected(true);
                    txtImportePromocion.setText(valorStr.replace("S/", "").trim());
                    txtPorcentajePromocion.setText("");
                } else if ("PORCENTAJE".equals(tipo)) {
                    rbPorcentaje.setSelected(true);
                    txtPorcentajePromocion.setText(valorStr.replace("%", "").trim());
                    txtImportePromocion.setText("");
                }
                habilitarDescuento();
                
                String nombreEvento = (String) tbPromociones.getValueAt(fila, 1);
                for (int i = 0; i < cbEvento.getItemCount(); i++) {
                    Evento ev = (Evento) cbEvento.getItemAt(i);
                    if (ev.getNombre().equals(nombreEvento)) {
                        cbEvento.setSelectedIndex(i);
                        break;
                    }
                }
                
                promocionSeleccionada = new Promocion();
                promocionSeleccionada.setId(id);
                promocionSeleccionada.setDescripcion(descripcion);
                promocionSeleccionada.setEvento_id(((Evento) cbEvento.getSelectedItem()).getId());
                
                if ("IMPORTE".equals(tipo)) {
                    try {
                        double valor = Double.parseDouble(valorStr);
                        promocionSeleccionada.setImporte(Optional.of(valor));
                        promocionSeleccionada.setPorcentaje(Optional.empty());
                    } catch (NumberFormatException ex) {
                        // Ignorar error
                    }
                } else if ("PORCENTAJE".equals(tipo)) {
                    try {
                        double valor = Double.parseDouble(valorStr.replace("%", "").trim());
                        promocionSeleccionada.setPorcentaje(Optional.of(valor));
                        promocionSeleccionada.setImporte(Optional.empty());
                    } catch (NumberFormatException ex) {
                        // Ignorar error
                    }
                }
            }
        });
    }
    
    private void configurarTabla() {
        tbPromociones.setDefaultEditor(Object.class, null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        txtDescripcionPromocion = new javax.swing.JTextField();
        rbImporte = new javax.swing.JRadioButton();
        rbPorcentaje = new javax.swing.JRadioButton();
        txtImportePromocion = new javax.swing.JTextField();
        txtPorcentajePromocion = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cbEvento = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbPromociones = new javax.swing.JTable();
        lblTituloPromocion = new javax.swing.JLabel();
        btnRegistrar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnLimpiarPromocion = new javax.swing.JButton();
        btnActivarPromocion = new javax.swing.JButton();
        btnDesactivarPromocion = new javax.swing.JButton();
        btnBuscarPorEventoPromocion = new javax.swing.JButton();
        btnAplicarDescuento = new javax.swing.JButton();
        btnActualizarTablaPromocion = new javax.swing.JButton();

        jLabel2.setText("Descripcion");

        rbImporte.setSelected(true);
        rbImporte.setText("Importe");
        rbImporte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbImporteActionPerformed(evt);
            }
        });

        rbPorcentaje.setText("Porcentaje");
        rbPorcentaje.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rbPorcentajeActionPerformed(evt);
            }
        });

        txtPorcentajePromocion.setEditable(false);

        jLabel3.setText("Evento");

        cbEvento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbEventoActionPerformed(evt);
            }
        });

        tbPromociones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tbPromociones);

        lblTituloPromocion.setText("REGISTRO DE PROMOCION");

        btnRegistrar.setText("GUARDAR");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnNuevo.setText("NUEVO");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnLimpiarPromocion.setText("LIMPIAR");
        btnLimpiarPromocion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarPromocionActionPerformed(evt);
            }
        });

        btnActivarPromocion.setText("ACTIVAR PROMOCIÓN");
        btnActivarPromocion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActivarPromocionActionPerformed(evt);
            }
        });

        btnDesactivarPromocion.setText("DESACTIVAR PROMOCIÓN");
        btnDesactivarPromocion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDesactivarPromocionActionPerformed(evt);
            }
        });

        btnBuscarPorEventoPromocion.setText("BUSCAR POR EVENTO");
        btnBuscarPorEventoPromocion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarPorEventoPromocionActionPerformed(evt);
            }
        });

        btnAplicarDescuento.setText("APLICAR DESCUENTO");
        btnAplicarDescuento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAplicarDescuentoActionPerformed(evt);
            }
        });

        btnActualizarTablaPromocion.setText("ACTUALIZAR TABLA");
        btnActualizarTablaPromocion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarTablaPromocionActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addComponent(rbImporte)
                                .addGap(56, 56, 56))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(rbPorcentaje)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addGap(42, 42, 42)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtDescripcionPromocion)
                            .addComponent(txtPorcentajePromocion)
                            .addComponent(txtImportePromocion, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cbEvento, 0, 175, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(179, 179, 179)
                        .addComponent(lblTituloPromocion)
                        .addGap(177, 177, 177)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(9, 9, 9)
                        .addComponent(btnActivarPromocion))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnLimpiarPromocion)
                            .addComponent(btnRegistrar)
                            .addComponent(btnNuevo))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 486, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnDesactivarPromocion)
                    .addComponent(btnBuscarPorEventoPromocion)
                    .addComponent(btnAplicarDescuento)
                    .addComponent(btnActualizarTablaPromocion))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTituloPromocion)
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtDescripcionPromocion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNuevo))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbImporte)
                    .addComponent(txtImportePromocion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRegistrar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(rbPorcentaje)
                    .addComponent(txtPorcentajePromocion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiarPromocion))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbEvento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnActivarPromocion))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnDesactivarPromocion)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscarPorEventoPromocion)
                        .addGap(18, 18, 18)
                        .addComponent(btnAplicarDescuento)
                        .addGap(18, 18, 18)
                        .addComponent(btnActualizarTablaPromocion)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void rbImporteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbImporteActionPerformed
        // TODO add your handling code here:
        habilitarDescuento();
    }//GEN-LAST:event_rbImporteActionPerformed

    private void rbPorcentajeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rbPorcentajeActionPerformed
        // TODO add your handling code here:
        habilitarDescuento();
    }//GEN-LAST:event_rbPorcentajeActionPerformed

    private void cbEventoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbEventoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbEventoActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        if (modoEdicion) {
            // Modo modificación
            if (promocionSeleccionada == null) {
                JOptionPane.showMessageDialog(this, "Seleccione una promoción para modificar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            try {
                evento = (Evento) cbEvento.getSelectedItem();

                if (txtDescripcionPromocion.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Debe ingresar una descripción", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (evento == null) {
                    JOptionPane.showMessageDialog(this, "Debe seleccionar un evento", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Promocion promo = new Promocion();
                promo.setId(promocionSeleccionada.getId());
                promo.setDescripcion(txtDescripcionPromocion.getText());
                promo.setEvento_id(evento.getId());

                if (rbImporte.isSelected() && !txtImportePromocion.getText().trim().isEmpty()) {
                    double importe = Double.parseDouble(txtImportePromocion.getText().trim());
                    if (importe <= 0 || importe > 9999.99) {
                        JOptionPane.showMessageDialog(this, "El importe debe estar entre 0.01 y 9999.99", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    promo.setImporte(Optional.of(importe));
                    promo.setPorcentaje(Optional.empty());
                } else if (rbPorcentaje.isSelected() && !txtPorcentajePromocion.getText().trim().isEmpty()) {
                    double porcentaje = Double.parseDouble(txtPorcentajePromocion.getText().trim());
                    if (porcentaje <= 0 || porcentaje > 100) {
                        JOptionPane.showMessageDialog(this, "El porcentaje debe estar entre 0.01 y 100", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    promo.setPorcentaje(Optional.of(porcentaje));
                    promo.setImporte(Optional.empty());
                } else {
                    JOptionPane.showMessageDialog(this, "Debe ingresar un valor de descuento", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Resultado<Promocion> resultado = ctrPromo.actualizar(promo);

                if (!resultado.isError()) {
                    JOptionPane.showMessageDialog(this, "Promoción actualizada correctamente");
                    cargarLista();
                    cargarComboPromociones();
                    limpiarCampos();
                    habilitarModoRegistro();
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "El valor de descuento debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else {
            // Modo registro
            try {
                evento = (Evento) cbEvento.getSelectedItem();

                if (txtDescripcionPromocion.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Debe ingresar una descripción", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                if (evento == null) {
                    JOptionPane.showMessageDialog(this, "Debe seleccionar un evento", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                promocion.setDescripcion(txtDescripcionPromocion.getText());
                promocion.setEvento_id(evento.getId());

                if (rbImporte.isSelected() && !txtImportePromocion.getText().trim().isEmpty()) {
                    double importe = Double.parseDouble(txtImportePromocion.getText().trim());
                    if (importe <= 0 || importe > 9999.99) {
                        JOptionPane.showMessageDialog(this, "El importe debe estar entre 0.01 y 9999.99", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    promocion.setImporte(Optional.of(importe));
                    promocion.setPorcentaje(Optional.empty());
                } else if (rbPorcentaje.isSelected() && !txtPorcentajePromocion.getText().trim().isEmpty()) {
                    double porcentaje = Double.parseDouble(txtPorcentajePromocion.getText().trim());
                    if (porcentaje <= 0 || porcentaje > 100) {
                        JOptionPane.showMessageDialog(this, "El porcentaje debe estar entre 0.01 y 100", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    promocion.setPorcentaje(Optional.of(porcentaje));
                    promocion.setImporte(Optional.empty());
                } else {
                    JOptionPane.showMessageDialog(this, "Debe ingresar un valor de descuento", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Resultado<Promocion> resultado = ctrPromo.registrar(promocion);

                if (!resultado.isError()) {
                    JOptionPane.showMessageDialog(this, "Promoción registrada correctamente");
                    cargarLista();
                    cargarComboPromociones();
                    limpiarCampos();
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "El valor de descuento debe ser un número válido", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiarCampos();
        txtDescripcionPromocion.requestFocus();
        habilitarModoRegistro();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnLimpiarPromocionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarPromocionActionPerformed
        limpiarCampos();
        habilitarModoRegistro();
    }//GEN-LAST:event_btnLimpiarPromocionActionPerformed

    private void btnActivarPromocionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActivarPromocionActionPerformed
        if (promocionSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una promoción de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Buscar la promoción actual en la lista para ver su estado
        Resultado<Promocion> resultadoBusqueda = ctrPromo.listar();
        if (!resultadoBusqueda.isError()) {
            for (Promocion p : resultadoBusqueda.getLista()) {
                if (p.getId() == promocionSeleccionada.getId()) {
                    // Verificar si ya está activa
                    // (Nota: Necesitaríamos un campo estado en el modelo Promocion)
                    Resultado<Promocion> resultado = ctrPromo.activar(p.getId());
                    
                    if (!resultado.isError()) {
                        JOptionPane.showMessageDialog(this, "Promoción activada correctamente");
                        cargarLista();
                        cargarComboPromociones();
                    }
                    break;
                }
            }
        }
    }//GEN-LAST:event_btnActivarPromocionActionPerformed

    private void btnDesactivarPromocionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDesactivarPromocionActionPerformed
        if (promocionSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una promoción de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de desactivar la promoción: " + promocionSeleccionada.getDescripcion() + "?",
            "Confirmar desactivación", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            Resultado<Promocion> resultado = ctrPromo.eliminar(promocionSeleccionada.getId());
            
            if (!resultado.isError()) {
                JOptionPane.showMessageDialog(this, "Promoción desactivada correctamente");
                cargarLista();
                cargarComboPromociones();
                limpiarCampos();
            }
        }
    }//GEN-LAST:event_btnDesactivarPromocionActionPerformed

    private void btnBuscarPorEventoPromocionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarPorEventoPromocionActionPerformed
        Evento ev = (Evento) cbEvento.getSelectedItem();
        if (ev == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un evento para buscar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        buscarPorEvento(ev.getId());
    }//GEN-LAST:event_btnBuscarPorEventoPromocionActionPerformed

    private void btnAplicarDescuentoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAplicarDescuentoActionPerformed
        if (promocionSeleccionada == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una promoción de la tabla", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Aquí podrías implementar la lógica para aplicar el descuento a una venta
        // Por ahora solo mostramos información
        String tipoDescuento = promocionSeleccionada.getImporte().isPresent() ? "IMPORTE" : "PORCENTAJE";
        String valor = promocionSeleccionada.getImporte().isPresent() ? 
                       String.valueOf(promocionSeleccionada.getImporte().get()) :
                       String.valueOf(promocionSeleccionada.getPorcentaje().get()) + "%";
        
        JOptionPane.showMessageDialog(this, 
            "Descuento aplicado:\n" +
            "Promoción: " + promocionSeleccionada.getDescripcion() + "\n" +
            "Tipo: " + tipoDescuento + "\n" +
            "Valor: " + valor);
    }//GEN-LAST:event_btnAplicarDescuentoActionPerformed

    private void btnActualizarTablaPromocionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarTablaPromocionActionPerformed
        cargarLista();
        cargarComboPromociones();
        habilitarModoRegistro();
    }//GEN-LAST:event_btnActualizarTablaPromocionActionPerformed

    private void cargarComboPromociones() {
        modeloComboPromociones = new DefaultComboBoxModel<>();
        modeloComboPromociones.addElement(null);
        
        Resultado<Promocion> resultado = ctrPromo.listar();
        if (!resultado.isError()) {
            for (Promocion p : resultado.getLista()) {
                modeloComboPromociones.addElement(p);
            }
        }
    }

    private void cargarEventos() {
        Resultado<Evento> resultado = ctrEvento.listar();
        cbEvento.removeAllItems();
        if (!resultado.isError()) {
            for(Evento ev : resultado.getLista()) {
                cbEvento.addItem(ev);
            }
        }
    }

    private void habilitarDescuento() {
        boolean importeSeleccionado = rbImporte.isSelected();
        txtImportePromocion.setEditable(importeSeleccionado);
        txtPorcentajePromocion.setEditable(!importeSeleccionado);
        if (importeSeleccionado) {
            txtImportePromocion.setText("");
            txtPorcentajePromocion.setText("");
        } else {
            txtPorcentajePromocion.setText("");
            txtImportePromocion.setText("");
        }
    }

    private void cargarLista() {
        modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Evento");
        modeloTabla.addColumn("Descripción");
        modeloTabla.addColumn("Tipo");
        modeloTabla.addColumn("Valor");
        modeloTabla.addColumn("Estado");

        Resultado<Promocion> resultado = ctrPromo.listar();
        if (!resultado.isError()) {
            for (Promocion p : resultado.getLista()) {
                String nombreEvento = obtenerNombreEvento(p.getEvento_id());
                String tipo = p.getImporte().isPresent() ? "IMPORTE" : "PORCENTAJE";
                String valor = p.getImporte().isPresent() ? 
                               String.format("%.2f", p.getImporte().get()) :
                               String.format("%.1f%%", p.getPorcentaje().get());
                
                modeloTabla.addRow(new Object[]{
                    p.getId(),
                    nombreEvento,
                    p.getDescripcion(),
                    tipo,
                    valor,
                    "ACTIVO"
                });
            }
        }
        
        tbPromociones.setModel(modeloTabla);
        
        // Configurar ancho de columnas
        if (tbPromociones.getColumnModel().getColumnCount() >= 6) {
            tbPromociones.getColumnModel().getColumn(0).setPreferredWidth(50);
            tbPromociones.getColumnModel().getColumn(1).setPreferredWidth(150);
            tbPromociones.getColumnModel().getColumn(2).setPreferredWidth(200);
            tbPromociones.getColumnModel().getColumn(3).setPreferredWidth(80);
            tbPromociones.getColumnModel().getColumn(4).setPreferredWidth(80);
            tbPromociones.getColumnModel().getColumn(5).setPreferredWidth(80);
        }
        
        
    }
    
    private String obtenerNombreEvento(int eventoId) {
        Resultado<Evento> resultado = ctrEvento.listar();
        if (!resultado.isError()) {
            for (Evento ev : resultado.getLista()) {
                if (ev.getId() == eventoId) {
                    return ev.getNombre();
                }
            }
        }
        return "Desconocido";
    }
    
    private void limpiarCampos() {
        txtDescripcionPromocion.setText("");
        txtImportePromocion.setText("");
        txtPorcentajePromocion.setText("");
        rbImporte.setSelected(true);
        habilitarDescuento();
        if (cbEvento.getItemCount() > 0) {
            cbEvento.setSelectedIndex(0);
        }
        promocionSeleccionada = null;
        if (tbPromociones.getRowCount() > 0) {
            tbPromociones.clearSelection();
        }
    }
    
    private void buscarPorEvento(int eventoId) {
        Resultado<Promocion> resultado = ctrPromo.listarPorEvento(eventoId);
        
        if (!resultado.isError()) {
            DefaultTableModel modeloFiltrado = new DefaultTableModel() {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            modeloFiltrado.addColumn("ID");
            modeloFiltrado.addColumn("Evento");
            modeloFiltrado.addColumn("Descripción");
            modeloFiltrado.addColumn("Tipo");
            modeloFiltrado.addColumn("Valor");
            modeloFiltrado.addColumn("Estado");

            for (Promocion p : resultado.getLista()) {
                String nombreEvento = obtenerNombreEvento(p.getEvento_id());
                String tipo = p.getImporte().isPresent() ? "IMPORTE" : "PORCENTAJE";
                String valor = p.getImporte().isPresent() ? 
                               String.format("%.2f", p.getImporte().get()) :
                               String.format("%.1f%%", p.getPorcentaje().get());
                
                modeloFiltrado.addRow(new Object[]{
                    p.getId(),
                    nombreEvento,
                    p.getDescripcion(),
                    tipo,
                    valor,
                    "ACTIVO"
                });
            }

            if (modeloFiltrado.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No se encontraron promociones para este evento");
                cargarLista();
            } else {
                tbPromociones.setModel(modeloFiltrado);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Error al buscar promociones por evento", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void habilitarModoRegistro() {
        modoEdicion = false;
        btnRegistrar.setText("GUARDAR");
        btnActivarPromocion.setEnabled(true);
        btnDesactivarPromocion.setEnabled(true);
        limpiarCampos();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActivarPromocion;
    private javax.swing.JButton btnActualizarTablaPromocion;
    private javax.swing.JButton btnAplicarDescuento;
    private javax.swing.JButton btnBuscarPorEventoPromocion;
    private javax.swing.JButton btnDesactivarPromocion;
    private javax.swing.JButton btnLimpiarPromocion;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<Evento> cbEvento;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblTituloPromocion;
    private javax.swing.JRadioButton rbImporte;
    private javax.swing.JRadioButton rbPorcentaje;
    private javax.swing.JTable tbPromociones;
    private javax.swing.JTextField txtDescripcionPromocion;
    private javax.swing.JTextField txtImportePromocion;
    private javax.swing.JTextField txtPorcentajePromocion;
    // End of variables declaration//GEN-END:variables
}
