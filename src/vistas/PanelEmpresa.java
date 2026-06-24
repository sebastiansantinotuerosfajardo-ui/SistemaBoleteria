
package vistas;

import controladores.EmpresaController;
import javax.swing.table.DefaultTableModel;
import modelos.Empresa;
import modelos.Resultado;
import javax.swing.JOptionPane;
import javax.swing.DefaultComboBoxModel;

public class PanelEmpresa extends javax.swing.JPanel {

    EmpresaController ctrEmp = new EmpresaController();
    private DefaultTableModel modeloTabla;
    private Empresa empresaSeleccionada = null;
    private boolean modoEdicion = false;
    private DefaultComboBoxModel<Empresa> modeloComboRUC;
    private DefaultComboBoxModel<Empresa> modeloComboRazonSocial;

    public PanelEmpresa() {
        initComponents();
        configurarTabla();
        cargarLista();
        cargarComboRUC();
        cargarComboRazonSocial();
        habilitarModoRegistro();
        
        tbEmpresas.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tbEmpresas.getSelectedRow() != -1) {
                int filaSeleccionada = tbEmpresas.getSelectedRow();
                int id = (int) tbEmpresas.getValueAt(filaSeleccionada, 0);
                String ruc = (String) tbEmpresas.getValueAt(filaSeleccionada, 1);
                String razonSocial = (String) tbEmpresas.getValueAt(filaSeleccionada, 2);
                
                empresaSeleccionada = new Empresa();
                empresaSeleccionada.setId(id);
                empresaSeleccionada.setRuc(ruc);
                empresaSeleccionada.setRazon_social(razonSocial);
                
                txtRucEmpresa.setText(ruc);
                txtRazonSocialEmpresa.setText(razonSocial);
                
                // Seleccionar empresa en combobox de RUC
                for (int i = 0; i < cbRucEmpresa.getItemCount(); i++) {
                    Empresa emp = (Empresa) cbRucEmpresa.getItemAt(i);
                    if (emp != null && emp.getId() == id) {
                        cbRucEmpresa.setSelectedIndex(i);
                        break;
                    }
                }
                
                // Seleccionar empresa en combobox de razón social
                for (int i = 0; i < cbRazonSocialEmpresa.getItemCount(); i++) {
                    Empresa emp = (Empresa) cbRazonSocialEmpresa.getItemAt(i);
                    if (emp != null && emp.getId() == id) {
                        cbRazonSocialEmpresa.setSelectedIndex(i);
                        break;
                    }
                }
            }
        });
    }
    
    private void configurarTabla() {
        tbEmpresas.setDefaultEditor(Object.class, null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtRucEmpresa = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtRazonSocialEmpresa = new javax.swing.JTextField();
        btnRegistrar = new javax.swing.JButton();
        btnLimpiarEmpresa = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbEmpresas = new javax.swing.JTable();
        cbRucEmpresa = new javax.swing.JComboBox<>();
        cbRazonSocialEmpresa = new javax.swing.JComboBox<>();
        btnNuevo = new javax.swing.JButton();
        btnModificarEmpresa = new javax.swing.JButton();
        btnEliminarEmpresa = new javax.swing.JButton();
        btnBuscarPorRucEmpresa = new javax.swing.JButton();
        btnBuscarPorRazonSocialEmpresa = new javax.swing.JButton();
        btnActivarTablaEmpresa = new javax.swing.JButton();

        jLabel1.setText("REGISTRO DE EMPRESA");

        jLabel2.setText("RUC");

        txtRucEmpresa.setToolTipText("Solo RUC que empiece en 20");
        txtRucEmpresa.setName(""); // NOI18N

        jLabel3.setText("Razón Social");

        txtRazonSocialEmpresa.setToolTipText("Max. 60 caracteres");
        txtRazonSocialEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtRazonSocialEmpresaActionPerformed(evt);
            }
        });

        btnRegistrar.setText("GUARDAR");
        btnRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarActionPerformed(evt);
            }
        });

        btnLimpiarEmpresa.setText("LIMPIAR");
        btnLimpiarEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarEmpresaActionPerformed(evt);
            }
        });

        tbEmpresas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tbEmpresas);

        btnNuevo.setText("NUEVO");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        btnModificarEmpresa.setText("MODIFICAR");
        btnModificarEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarEmpresaActionPerformed(evt);
            }
        });

        btnEliminarEmpresa.setText("ELIMINAR");
        btnEliminarEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarEmpresaActionPerformed(evt);
            }
        });

        btnBuscarPorRucEmpresa.setText("BUSCAR POR RUC");
        btnBuscarPorRucEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarPorRucEmpresaActionPerformed(evt);
            }
        });

        btnBuscarPorRazonSocialEmpresa.setText("BUSCAR POR RAZON SOCIAL");
        btnBuscarPorRazonSocialEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarPorRazonSocialEmpresaActionPerformed(evt);
            }
        });

        btnActivarTablaEmpresa.setText("ACTUALIZAR TABLA");
        btnActivarTablaEmpresa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActivarTablaEmpresaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addGap(25, 25, 25)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtRazonSocialEmpresa)
                                    .addComponent(cbRucEmpresa, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(txtRucEmpresa)
                                    .addComponent(cbRazonSocialEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnModificarEmpresa)
                            .addComponent(btnEliminarEmpresa)
                            .addComponent(btnLimpiarEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscarPorRazonSocialEmpresa)
                            .addComponent(btnActivarTablaEmpresa)
                            .addComponent(btnBuscarPorRucEmpresa)
                            .addComponent(btnNuevo)
                            .addComponent(btnRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(236, 236, 236)
                        .addComponent(jLabel1)))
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
                    .addComponent(txtRucEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNuevo))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbRucEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnRegistrar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtRazonSocialEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnModificarEmpresa))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbRazonSocialEmpresa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminarEmpresa))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnLimpiarEmpresa)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscarPorRucEmpresa)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscarPorRazonSocialEmpresa)
                        .addGap(18, 18, 18)
                        .addComponent(btnActivarTablaEmpresa))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnLimpiarEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarEmpresaActionPerformed
        limpiar();
        habilitarModoRegistro();
    }//GEN-LAST:event_btnLimpiarEmpresaActionPerformed

    private void btnRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarActionPerformed
        if (modoEdicion) {
            // Modo modificación
            if (cbRucEmpresa.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione una empresa para modificar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Validaciones
            String nuevoRuc = txtRucEmpresa.getText().trim();
            String nuevaRazonSocial = txtRazonSocialEmpresa.getText().trim();
            
            if (nuevoRuc.isEmpty() || nuevaRazonSocial.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!nuevoRuc.matches("^20\\d{9}$")) {
                JOptionPane.showMessageDialog(this, "RUC no válido. Debe comenzar con 20 y tener 11 dígitos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!nuevaRazonSocial.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9\\s\\.\\-]{10,60}$")) {
                JOptionPane.showMessageDialog(this, "Razón social no válida (10-60 caracteres)", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Obtener empresa seleccionada del combobox
            Empresa empresaSeleccionadaCombo = (Empresa) cbRucEmpresa.getSelectedItem();
            if (empresaSeleccionadaCombo != null) {
                Empresa emp = new Empresa();
                emp.setId(empresaSeleccionadaCombo.getId());
                emp.setRuc(nuevoRuc);
                emp.setRazon_social(nuevaRazonSocial);

                Resultado<Empresa> res = ctrEmp.actualizar(emp);

                if (!res.isError()) {
                    JOptionPane.showMessageDialog(this, "Empresa actualizada exitosamente");
                    limpiar();
                    cargarLista();
                    cargarComboRUC();
                    cargarComboRazonSocial();
                    habilitarModoRegistro();
                }
            }
        } else {
            // Modo registro
            Resultado<Empresa> res;
            
            // Validaciones
            String ruc = txtRucEmpresa.getText().trim();
            String razonSocial = txtRazonSocialEmpresa.getText().trim();
            
            if (ruc.isEmpty() || razonSocial.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!ruc.matches("^20\\d{9}$")) {
                JOptionPane.showMessageDialog(this, "RUC no válido. Debe comenzar con 20 y tener 11 dígitos", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            if (!razonSocial.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9\\s\\.\\-]{10,60}$")) {
                JOptionPane.showMessageDialog(this, "Razón social no válida (10-60 caracteres)", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Empresa emp = new Empresa();
            emp.setRuc(ruc);
            emp.setRazon_social(razonSocial);

            res = ctrEmp.registrar(emp);

            if (!res.isError()) {
                JOptionPane.showMessageDialog(this, "Empresa registrada exitosamente");
                limpiar();
                cargarLista();
                cargarComboRUC();
                cargarComboRazonSocial();
            }
        }
    }//GEN-LAST:event_btnRegistrarActionPerformed

    private void txtRazonSocialEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtRazonSocialEmpresaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtRazonSocialEmpresaActionPerformed

    private void btnModificarEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarEmpresaActionPerformed
        if (cbRucEmpresa.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una empresa del combobox para modificar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Empresa empresaSeleccionadaCombo = (Empresa) cbRucEmpresa.getSelectedItem();
        
        // Cargar datos de la empresa seleccionada en los campos
        txtRucEmpresa.setText(empresaSeleccionadaCombo.getRuc());
        txtRazonSocialEmpresa.setText(empresaSeleccionadaCombo.getRazon_social());
        
        // Cambiar a modo edición
        modoEdicion = true;
        btnRegistrar.setText("ACTUALIZAR");
        btnModificarEmpresa.setEnabled(false);
        btnEliminarEmpresa.setEnabled(false);
        cbRucEmpresa.setEnabled(false);
        cbRazonSocialEmpresa.setEnabled(false);
        txtRucEmpresa.requestFocus();
    }//GEN-LAST:event_btnModificarEmpresaActionPerformed

    private void btnEliminarEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarEmpresaActionPerformed
        if (cbRucEmpresa.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una empresa del combobox para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Empresa empresaSeleccionadaCombo = (Empresa) cbRucEmpresa.getSelectedItem();
        
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar la empresa: " + empresaSeleccionadaCombo.getRazon_social() + "?\n" +
            "RUC: " + empresaSeleccionadaCombo.getRuc() + "\n" +
            "Esta acción no se puede deshacer.",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            Resultado<Empresa> resultado = ctrEmp.eliminar(empresaSeleccionadaCombo.getId());
            
            if (!resultado.isError()) {
                JOptionPane.showMessageDialog(this, "Empresa eliminada exitosamente");
                limpiar();
                cargarLista();
                cargarComboRUC();
                cargarComboRazonSocial();
            }
        }
    }//GEN-LAST:event_btnEliminarEmpresaActionPerformed

    private void btnBuscarPorRucEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarPorRucEmpresaActionPerformed
        if (cbRucEmpresa.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una empresa del combobox para buscar por RUC", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Empresa empresaSeleccionadaCombo = (Empresa) cbRucEmpresa.getSelectedItem();
        buscarPorRUC(empresaSeleccionadaCombo.getRuc());
    }//GEN-LAST:event_btnBuscarPorRucEmpresaActionPerformed

    private void btnBuscarPorRazonSocialEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarPorRazonSocialEmpresaActionPerformed
        if (cbRazonSocialEmpresa.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una empresa del combobox para buscar por razón social", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Empresa empresaSeleccionadaCombo = (Empresa) cbRazonSocialEmpresa.getSelectedItem();
        buscarPorRazonSocial(empresaSeleccionadaCombo.getRazon_social());
    }//GEN-LAST:event_btnBuscarPorRazonSocialEmpresaActionPerformed

    private void btnActivarTablaEmpresaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActivarTablaEmpresaActionPerformed
        cargarLista();
        cargarComboRUC();
        cargarComboRazonSocial();
        habilitarModoRegistro();
    }//GEN-LAST:event_btnActivarTablaEmpresaActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        limpiar();
        txtRucEmpresa.requestFocus();
        habilitarModoRegistro();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void cargarComboRUC() {
        modeloComboRUC = new DefaultComboBoxModel<>();
        modeloComboRUC.addElement(null);
        
        Resultado<Empresa> res = ctrEmp.listar();
        if (!res.isError() && !res.getLista().isEmpty()) {
            for (Empresa emp : res.getLista()) {
                modeloComboRUC.addElement(emp);
            }
        }
        cbRucEmpresa.setModel(modeloComboRUC);
    }
    
    private void cargarComboRazonSocial() {
        modeloComboRazonSocial = new DefaultComboBoxModel<>();
        modeloComboRazonSocial.addElement(null);
        
        Resultado<Empresa> res = ctrEmp.listar();
        if (!res.isError() && !res.getLista().isEmpty()) {
            for (Empresa emp : res.getLista()) {
                modeloComboRazonSocial.addElement(emp);
            }
        }
        cbRazonSocialEmpresa.setModel(modeloComboRazonSocial);
    }

    private void cargarLista() {
        Resultado<Empresa> res = ctrEmp.listar();

        modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("RUC");
        modeloTabla.addColumn("Razón Social");

        if (!res.isError() && !res.getLista().isEmpty()) {
            for (Empresa emp : res.getLista()) {
                modeloTabla.addRow(new Object[]{
                    emp.getId(),
                    emp.getRuc(),
                    emp.getRazon_social()
                });
            }
        }

        tbEmpresas.setModel(modeloTabla);
        
        // Configurar ancho de columnas
        if (tbEmpresas.getColumnModel().getColumnCount() >= 3) {
            tbEmpresas.getColumnModel().getColumn(0).setPreferredWidth(30);
            tbEmpresas.getColumnModel().getColumn(1).setPreferredWidth(20);
            tbEmpresas.getColumnModel().getColumn(2).setPreferredWidth(150);
        }
        
        
    }
    
    private void buscarPorRUC(String ruc) {
        Resultado<Empresa> resultado = ctrEmp.buscarPorRUC(ruc);
        
        if (!resultado.isError()) {
            DefaultTableModel modeloFiltrado = new DefaultTableModel() {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            modeloFiltrado.addColumn("ID");
            modeloFiltrado.addColumn("RUC");
            modeloFiltrado.addColumn("Razón Social");

            for (Empresa emp : resultado.getLista()) {
                modeloFiltrado.addRow(new Object[]{
                    emp.getId(),
                    emp.getRuc(),
                    emp.getRazon_social()
                });
            }
            
            if (modeloFiltrado.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No se encontró empresa con RUC: " + ruc);
                cargarLista();
            } else {
                tbEmpresas.setModel(modeloFiltrado);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Error al buscar empresa por RUC", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void buscarPorRazonSocial(String razonSocial) {
        Resultado<Empresa> resultado = ctrEmp.buscarPorRazonSocial(razonSocial);
        
        if (!resultado.isError()) {
            DefaultTableModel modeloFiltrado = new DefaultTableModel() {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            modeloFiltrado.addColumn("ID");
            modeloFiltrado.addColumn("RUC");
            modeloFiltrado.addColumn("Razón Social");

            for (Empresa emp : resultado.getLista()) {
                modeloFiltrado.addRow(new Object[]{
                    emp.getId(),
                    emp.getRuc(),
                    emp.getRazon_social()
                });
            }
            
            if (modeloFiltrado.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No se encontraron empresas con razón social: " + razonSocial);
                cargarLista();
            } else {
                tbEmpresas.setModel(modeloFiltrado);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Error al buscar empresa por razón social", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiar() {
        txtRucEmpresa.setText("");
        txtRazonSocialEmpresa.setText("");
        if (cbRucEmpresa.getItemCount() > 0) cbRucEmpresa.setSelectedIndex(0);
        if (cbRazonSocialEmpresa.getItemCount() > 0) cbRazonSocialEmpresa.setSelectedIndex(0);
        empresaSeleccionada = null;
        if (tbEmpresas.getRowCount() > 0) {
            tbEmpresas.clearSelection();
        }
    }
    
    private void habilitarModoRegistro() {
        modoEdicion = false;
        btnRegistrar.setText("GUARDAR");
        btnModificarEmpresa.setEnabled(true);
        btnEliminarEmpresa.setEnabled(true);
        cbRucEmpresa.setEnabled(true);
        cbRazonSocialEmpresa.setEnabled(true);
        limpiar();
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActivarTablaEmpresa;
    private javax.swing.JButton btnBuscarPorRazonSocialEmpresa;
    private javax.swing.JButton btnBuscarPorRucEmpresa;
    private javax.swing.JButton btnEliminarEmpresa;
    private javax.swing.JButton btnLimpiarEmpresa;
    private javax.swing.JButton btnModificarEmpresa;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JButton btnRegistrar;
    private javax.swing.JComboBox<modelos.Empresa> cbRazonSocialEmpresa;
    private javax.swing.JComboBox<modelos.Empresa> cbRucEmpresa;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbEmpresas;
    private javax.swing.JTextField txtRazonSocialEmpresa;
    private javax.swing.JTextField txtRucEmpresa;
    // End of variables declaration//GEN-END:variables
}
