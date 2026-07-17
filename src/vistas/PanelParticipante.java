
package vistas;

import controladores.GeneroController;
import controladores.ParticipanteController;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelos.Genero;
import modelos.Participante;
import modelos.Resultado;

public class PanelParticipante extends javax.swing.JPanel {

    Participante participante = new Participante();
    ParticipanteController ctrParticipante = new ParticipanteController();
    GeneroController ctrGenero = new GeneroController();
    private DefaultTableModel modeloTabla;
    private Participante participanteSeleccionado = null;
    
    public PanelParticipante() {
        initComponents();
        cargarGeneros();
        cargarLista();
        
        tbParticipantes.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tbParticipantes.getSelectedRow() != -1) {
                int filaSeleccionada = tbParticipantes.getSelectedRow();
                int id = (int) tbParticipantes.getValueAt(filaSeleccionada, 0);
                String nombre = (String) tbParticipantes.getValueAt(filaSeleccionada, 1);
                String nombreGenero = (String) tbParticipantes.getValueAt(filaSeleccionada, 2);
                
                // Buscar participante completo
                Resultado<Participante> resultadoBusqueda = ctrParticipante.listar();
                if (!resultadoBusqueda.isError()) {
                    for (Participante part : resultadoBusqueda.getLista()) {
                        if (part.getId() == id) {
                            participanteSeleccionado = part;
                            break;
                        }
                    }
                }
                
                txtNombre.setText(nombre);
                
                // Seleccionar género en combobox
                for (int i = 0; i < cbGenero.getItemCount(); i++) {
                    Genero gen = (Genero) cbGenero.getItemAt(i);
                    if (gen.getId() == participanteSeleccionado.getGenero_id()) {
                        cbGenero.setSelectedIndex(i);
                        break;
                    }
                }
            }
        });
        
        jComboBox1.addActionListener(e -> {
            int idx = jComboBox1.getSelectedIndex();
            if (idx <= 0) return; // índice 0 es el placeholder
            // Seleccionar la fila correspondiente en la tabla
            tbParticipantes.setRowSelectionInterval(idx - 1, idx - 1);
            tbParticipantes.scrollRectToVisible(tbParticipantes.getCellRect(idx - 1, 0, true));
        });
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cbGenero = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbParticipantes = new javax.swing.JTable();
        btRegistrar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jComboBox1 = new javax.swing.JComboBox<>();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        jLabel1.setText("REGISTRO DE PARTICIPANTE");

        jLabel2.setText("Nombre");

        txtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombreActionPerformed(evt);
            }
        });

        jLabel3.setText("Genero");

        tbParticipantes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tbParticipantes);

        btRegistrar.setText("GUARDAR");
        btRegistrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btRegistrarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("LIMPIAR");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        jButton1.setText("MODIFICAR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("ELIMINAR");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("NUEVO");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setText("BUSCAR POR NOMBRE");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jButton5.setText("BUSCAR POR GENERO");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setText("ACTUALIZAR TABLA");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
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
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3))
                                .addGap(38, 38, 38)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(cbGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 205, Short.MAX_VALUE)
                                        .addComponent(jComboBox1, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                        .addGap(47, 47, 47)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton1)
                            .addComponent(btnLimpiar)
                            .addComponent(jButton2)
                            .addComponent(jButton4)
                            .addComponent(jButton5)
                            .addComponent(jButton6)
                            .addComponent(btRegistrar, javax.swing.GroupLayout.PREFERRED_SIZE, 94, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton3)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(116, 116, 116)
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
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton3))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jComboBox1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btRegistrar))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton1))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton2)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar)
                        .addGap(18, 18, 18)
                        .addComponent(jButton4)
                        .addGap(18, 18, 18)
                        .addComponent(jButton5)
                        .addGap(18, 18, 18)
                        .addComponent(jButton6))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btRegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btRegistrarActionPerformed
        String nombre = txtNombre.getText().trim();
        Genero generoSeleccionado = (Genero) cbGenero.getSelectedItem();

        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe ingresar un nombre.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (!nombre.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{2,50}$")) {
            JOptionPane.showMessageDialog(this, "El nombre solo puede contener letras y espacios.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (generoSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar un género.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        participante.setNombre(nombre);
        participante.setGenero_id(generoSeleccionado.getId());

        Resultado<Participante> resultado = ctrParticipante.registrar(participante);
        
        if (!resultado.isError()) {
            JOptionPane.showMessageDialog(this, "Participante registrado correctamente");
            cargarLista();
            limpiar();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar participante", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btRegistrarActionPerformed

    private void txtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombreActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiar();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        if (participanteSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un participante de la tabla para modificar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        String nuevoNombre = txtNombre.getText().trim();
        Genero nuevoGenero = (Genero) cbGenero.getSelectedItem();
        
        if (nuevoNombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un nombre", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (!nuevoNombre.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ\\s]{2,50}$")) {
            JOptionPane.showMessageDialog(this, "El nombre solo puede contener letras y espacios", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        if (nuevoGenero == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un género", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        participanteSeleccionado.setNombre(nuevoNombre);
        participanteSeleccionado.setGenero_id(nuevoGenero.getId());
        
        Resultado<Participante> res = ctrParticipante.actualizar(participanteSeleccionado);
        if (!res.isError()) {
            JOptionPane.showMessageDialog(this, "Participante modificado correctamente");
            limpiar();
            cargarLista();
        } else {
         JOptionPane.showMessageDialog(this, "Error al modificar participante", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        if (participanteSeleccionado == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un participante de la tabla para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar al participante: " + participanteSeleccionado.getNombre() + "?",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            Resultado<Participante> res = ctrParticipante.eliminar(participanteSeleccionado.getId());
            if (!res.isError()) {
                JOptionPane.showMessageDialog(this, "Participante eliminado correctamente");
                limpiar();
                cargarLista();
            } else {
                JOptionPane.showMessageDialog(this, "Error al eliminar participante", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
        String nombreBuscar = JOptionPane.showInputDialog(this, "Ingrese el nombre del participante a buscar:");
        
        if (nombreBuscar != null && !nombreBuscar.trim().isEmpty()) {
            buscarPorNombre(nombreBuscar);
        }
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        // TODO add your handling code here:
        Genero genero = (Genero) cbGenero.getSelectedItem();
        if (genero == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un género para buscar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        buscarPorGenero(genero.getId());
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        // TODO add your handling code here:
        cargarLista();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        limpiar();
        txtNombre.requestFocus();
    }//GEN-LAST:event_jButton3ActionPerformed

    void cargarGeneros() {
        Resultado<Genero> resultado = ctrGenero.listar();

        cbGenero.removeAllItems();

        if (!resultado.isError()) {
            for (Genero g : resultado.getLista()) {
                cbGenero.addItem(g);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Error al cargar géneros", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void buscarPorNombre(String nombre) {
        Resultado<Participante> resultado = ctrParticipante.listar();
        DefaultTableModel modeloFiltrado = new DefaultTableModel();
        modeloFiltrado.addColumn("ID");
        modeloFiltrado.addColumn("Nombre");
        modeloFiltrado.addColumn("Género");

        if (!resultado.isError()) {
            for (Participante p : resultado.getLista()) {
                if (p.getNombre().toLowerCase().contains(nombre.toLowerCase())) {
                    String nombreGenero = obtenerNombreGenero(p.getGenero_id());
                    modeloFiltrado.addRow(new Object[]{
                        p.getId(), 
                        p.getNombre(),
                        nombreGenero
                    });
                }
            }
        }
        
        if (modeloFiltrado.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No se encontraron participantes con nombre: " + nombre);
            cargarLista();
        } else {
            tbParticipantes.setModel(modeloFiltrado);
        }
    }

    private void buscarPorGenero(int generoId) {
        Resultado<Participante> resultado = ctrParticipante.listar();
        DefaultTableModel modeloFiltrado = new DefaultTableModel();
        modeloFiltrado.addColumn("ID");
        modeloFiltrado.addColumn("Nombre");
        modeloFiltrado.addColumn("Género");

        if (!resultado.isError()) {
            for (Participante p : resultado.getLista()) {
                if (p.getGenero_id() == generoId) {
                    String nombreGenero = obtenerNombreGenero(p.getGenero_id());
                    modeloFiltrado.addRow(new Object[]{
                        p.getId(), 
                        p.getNombre(),
                        nombreGenero
                    });
                }
            }
        }

        if (modeloFiltrado.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this, "No se encontraron participantes para este género");
            cargarLista();
        } else {
            tbParticipantes.setModel(modeloFiltrado);
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btRegistrar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JComboBox<Genero> cbGenero;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbParticipantes;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables

    private void cargarLista() {
        modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("Nombre");
        modeloTabla.addColumn("Género");

        Resultado<Participante> resultado = ctrParticipante.listar();

        if (!resultado.isError()) {
            for (Participante p : resultado.getLista()) {
                // Obtener nombre del género
                String nombreGenero = obtenerNombreGenero(p.getGenero_id());
                
                modeloTabla.addRow(new Object[]{
                    p.getId(), 
                    p.getNombre(),
                    nombreGenero
                });
            }
        }

        tbParticipantes.setModel(modeloTabla);

        // Cargar combobox de búsqueda rápida
        jComboBox1.removeAllItems();
        jComboBox1.addItem("-- Seleccionar participante --");
        if (!resultado.isError()) {
            for (Participante p : resultado.getLista()) {
                jComboBox1.addItem(p.getNombre());
            }
        }
    }

    private String obtenerNombreGenero(int genero_id) {
        Resultado<Genero> resultado = ctrGenero.listar();
        
        if (!resultado.isError()) {
            for (Genero g : resultado.getLista()) {
                if (g.getId() == genero_id) {
                    return g.getDescripcion();
                }
            }
        }
        return "Desconocido";    
    }
    
    private void limpiar() {
        txtNombre.setText("");
        if (cbGenero.getItemCount() > 0) {
            cbGenero.setSelectedIndex(0);
        }
        if (jComboBox1.getItemCount() > 0) {
            jComboBox1.setSelectedIndex(0);
        }
        participanteSeleccionado = null;
        if (tbParticipantes.getRowCount() > 0) {
            tbParticipantes.clearSelection();
        }
        txtNombre.requestFocus();
    }

}
