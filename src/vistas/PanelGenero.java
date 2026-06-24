
package vistas;

import controladores.GeneroController;
import controladores.CategoriaController;
import javax.swing.table.DefaultTableModel;
import java.util.*;
import modelos.Categoria;
import modelos.Genero;
import modelos.Resultado;
import javax.swing.JOptionPane;
import javax.swing.DefaultComboBoxModel;

public class PanelGenero extends javax.swing.JPanel {
    
    GeneroController ctrGen = new GeneroController();
    CategoriaController ctrCat = new CategoriaController();
    private DefaultTableModel modeloTabla;
    private Genero generoSeleccionado = null;
    private boolean modoEdicion = false;
    private DefaultComboBoxModel<Genero> modeloComboGeneros;

    public PanelGenero() {
        initComponents();
        configurarTabla();
        cargarCategorias();
        cargarLista();
        cargarComboGeneros();
        habilitarModoRegistro();
        
        // Agregar listener para selección en tabla
        tbGenero.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && tbGenero.getSelectedRow() != -1) {
                int filaSeleccionada = tbGenero.getSelectedRow();
                int id = (int) tbGenero.getValueAt(filaSeleccionada, 0);
                String descripcion = (String) tbGenero.getValueAt(filaSeleccionada, 1);
                int categoriaId = (int) tbGenero.getValueAt(filaSeleccionada, 2);
                
                generoSeleccionado = new Genero();
                generoSeleccionado.setId(id);
                generoSeleccionado.setDescripcion(descripcion);
                generoSeleccionado.setCategoria_id(categoriaId);
                
                txtDescripcionGenero.setText(descripcion);
                
                // Seleccionar género en combobox
                for (int i = 0; i < cbGenero.getItemCount(); i++) {
                    Genero gen = (Genero) cbGenero.getItemAt(i);
                    if (gen != null && gen.getId() == id) {
                        cbGenero.setSelectedIndex(i);
                        break;
                    }
                }
                
                // Seleccionar categoría
                for (int i = 0; i < cbCategoriaGenero.getItemCount(); i++) {
                    Categoria cat = (Categoria) cbCategoriaGenero.getItemAt(i);
                    if (cat.getId() == categoriaId) {
                        cbCategoriaGenero.setSelectedIndex(i);
                        break;
                    }
                }
            }
        });
    }
    
    private void configurarTabla() {
        tbGenero.setDefaultEditor(Object.class, null);
    }
    
    private void cargarComboGeneros() {
        modeloComboGeneros = new DefaultComboBoxModel<>();
        modeloComboGeneros.addElement(null);
        
        Resultado<Genero> resultado = ctrGen.listar();
        if (!resultado.isError()) {
            List<Genero> lista = resultado.getLista();
            if (lista != null) {
                for (Genero gen : lista) {
                    modeloComboGeneros.addElement(gen);
                }
            }
        }
        cbGenero.setModel(modeloComboGeneros);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txtDescripcionGenero = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        cbCategoriaGenero = new javax.swing.JComboBox<>();
        btnRegistrarGenero = new javax.swing.JButton();
        btnLimpiarGenero = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbGenero = new javax.swing.JTable();
        btnNuevoGenero = new javax.swing.JButton();
        btnModificarGenero = new javax.swing.JButton();
        btnEliminarGenero = new javax.swing.JButton();
        btnBuscarPorCategoriaGenero = new javax.swing.JButton();
        btnActualizarTablaGenero = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        cbGenero = new javax.swing.JComboBox<>();

        jLabel1.setText("REGISTRAR GENERO");

        jLabel2.setText("Descripcion:");

        jLabel3.setText("Categoria:");

        cbCategoriaGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbCategoriaGeneroActionPerformed(evt);
            }
        });

        btnRegistrarGenero.setText("AGREGAR");
        btnRegistrarGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarGeneroActionPerformed(evt);
            }
        });

        btnLimpiarGenero.setText("LIMPIAR");
        btnLimpiarGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarGeneroActionPerformed(evt);
            }
        });

        tbGenero.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        jScrollPane1.setViewportView(tbGenero);

        btnNuevoGenero.setText("NUEVO");
        btnNuevoGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoGeneroActionPerformed(evt);
            }
        });

        btnModificarGenero.setText("MODIFICAR");
        btnModificarGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarGeneroActionPerformed(evt);
            }
        });

        btnEliminarGenero.setText("ELIMINAR");
        btnEliminarGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarGeneroActionPerformed(evt);
            }
        });

        btnBuscarPorCategoriaGenero.setText("BUSCAR POR CATEGORIA");
        btnBuscarPorCategoriaGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarPorCategoriaGeneroActionPerformed(evt);
            }
        });

        btnActualizarTablaGenero.setText("ACTUALIZAR TABLA");
        btnActualizarTablaGenero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarTablaGeneroActionPerformed(evt);
            }
        });

        jLabel4.setText("Genero:");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(141, 141, 141)
                        .addComponent(jLabel1))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 369, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel4))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cbCategoriaGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtDescripcionGenero, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                                    .addComponent(cbGenero, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(btnLimpiarGenero)
                            .addComponent(btnModificarGenero)
                            .addComponent(btnEliminarGenero)
                            .addComponent(btnBuscarPorCategoriaGenero)
                            .addComponent(btnActualizarTablaGenero)
                            .addComponent(btnNuevoGenero)
                            .addComponent(btnRegistrarGenero))))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtDescripcionGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNuevoGenero))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnRegistrarGenero)
                    .addComponent(jLabel4)
                    .addComponent(cbGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnModificarGenero)
                    .addComponent(jLabel3)
                    .addComponent(cbCategoriaGenero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnEliminarGenero)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiarGenero)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscarPorCategoriaGenero)
                        .addGap(18, 18, 18)
                        .addComponent(btnActualizarTablaGenero))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnLimpiarGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarGeneroActionPerformed
        limpiar();
        habilitarModoRegistro();
    }//GEN-LAST:event_btnLimpiarGeneroActionPerformed

    private void btnRegistrarGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarGeneroActionPerformed
        if (modoEdicion) {
            // Modo modificación - usa el género seleccionado en el combobox
            if (cbGenero.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un género para modificar", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            String descripcion = txtDescripcionGenero.getText().trim();
            Categoria categoriaSeleccionada = (Categoria) cbCategoriaGenero.getSelectedItem();

            if (descripcion.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Debe ingresar una descripción para el género.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                txtDescripcionGenero.requestFocus();
                return;
            }

            if (categoriaSeleccionada == null) {
                JOptionPane.showMessageDialog(this,
                        "Debe seleccionar una categoría.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Validar formato de descripción
            if (!descripcion.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) {
                JOptionPane.showMessageDialog(this,
                        "La descripción solo debe contener letras y espacios.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            Genero generoSeleccionadoCombo = (Genero) cbGenero.getSelectedItem();
            if (generoSeleccionadoCombo != null) {
                Genero gen = new Genero();
                gen.setId(generoSeleccionadoCombo.getId());
                gen.setDescripcion(descripcion);
                gen.setCategoria_id(categoriaSeleccionada.getId());
                
                Resultado<Genero> resultado = ctrGen.actualizar(gen);
                
                if (!resultado.isError()) {
                    JOptionPane.showMessageDialog(this, "Género actualizado correctamente.");
                    limpiar();
                    cargarLista();
                    cargarComboGeneros();
                    habilitarModoRegistro();
                }
            }
        } else {
            // Modo registro
            String descripcion = txtDescripcionGenero.getText().trim();
            Categoria categoriaSeleccionada = (Categoria) cbCategoriaGenero.getSelectedItem();

            if (descripcion.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Debe ingresar una descripción para el género.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                txtDescripcionGenero.requestFocus();
                return;
            }

            if (categoriaSeleccionada == null) {
                JOptionPane.showMessageDialog(this,
                        "Debe seleccionar una categoría.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            // Validar formato de descripción
            if (!descripcion.matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+$")) {
                JOptionPane.showMessageDialog(this,
                        "La descripción solo debe contener letras y espacios.",
                        "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            Genero gen = new Genero();
            gen.setDescripcion(descripcion);
            gen.setCategoria_id(categoriaSeleccionada.getId());

            Resultado<Genero> resultado = ctrGen.registrar(gen);

            if (!resultado.isError()) {
                JOptionPane.showMessageDialog(this, "Género registrado correctamente.");
                cargarLista();
                cargarComboGeneros();
                limpiar();
            }
        }
    }//GEN-LAST:event_btnRegistrarGeneroActionPerformed

    private void cbCategoriaGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbCategoriaGeneroActionPerformed
        // Acción al cambiar categoría
        if (cbCategoriaGenero.getSelectedItem() != null && !modoEdicion) {
            txtDescripcionGenero.requestFocus();
        }
    }//GEN-LAST:event_cbCategoriaGeneroActionPerformed

    private void btnModificarGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarGeneroActionPerformed
        if (cbGenero.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un género del combobox para modificar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Genero generoSeleccionadoCombo = (Genero) cbGenero.getSelectedItem();
        
        // Cargar datos del género seleccionado en los campos
        txtDescripcionGenero.setText(generoSeleccionadoCombo.getDescripcion());
        
        // Buscar y seleccionar la categoría del género
        Categoria categoriaGenero = null;
        for (int i = 0; i < cbCategoriaGenero.getItemCount(); i++) {
            Categoria cat = (Categoria) cbCategoriaGenero.getItemAt(i);
            if (cat.getId() == generoSeleccionadoCombo.getCategoria_id()) {
                categoriaGenero = cat;
                cbCategoriaGenero.setSelectedItem(cat);
                break;
            }
        }
        
        // Cambiar a modo edición
        modoEdicion = true;
        btnRegistrarGenero.setText("ACTUALIZAR");
        btnModificarGenero.setEnabled(false);
        btnEliminarGenero.setEnabled(false);
        cbGenero.setEnabled(false);
        txtDescripcionGenero.requestFocus();
    }//GEN-LAST:event_btnModificarGeneroActionPerformed

    private void btnEliminarGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarGeneroActionPerformed
        if (cbGenero.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un género del combobox para eliminar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        Genero generoSeleccionadoCombo = (Genero) cbGenero.getSelectedItem();
        
        int confirmacion = JOptionPane.showConfirmDialog(this,
            "¿Está seguro de eliminar el género: " + generoSeleccionadoCombo.getDescripcion() + "?\n" +
            "Esta acción no se puede deshacer.",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        
        if (confirmacion == JOptionPane.YES_OPTION) {
            Resultado<Genero> resultado = ctrGen.eliminar(generoSeleccionadoCombo.getId());
            
            if (!resultado.isError()) {
                JOptionPane.showMessageDialog(this, "Género eliminado correctamente.");
                limpiar();
                cargarLista();
                cargarComboGeneros();
            }
        }
    }//GEN-LAST:event_btnEliminarGeneroActionPerformed

    private void btnBuscarPorCategoriaGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarPorCategoriaGeneroActionPerformed
        Categoria categoria = (Categoria) cbCategoriaGenero.getSelectedItem();
        if (categoria == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una categoría para buscar", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        buscarPorCategoria(categoria.getId());
    }//GEN-LAST:event_btnBuscarPorCategoriaGeneroActionPerformed

    private void btnActualizarTablaGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnActualizarTablaGeneroActionPerformed
        // TODO add your handling code here:
        cargarLista();
        cargarComboGeneros();
        habilitarModoRegistro();
    }//GEN-LAST:event_btnActualizarTablaGeneroActionPerformed

    private void btnNuevoGeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoGeneroActionPerformed
        // TODO add your handling code here:
        limpiar();
        txtDescripcionGenero.requestFocus();
        habilitarModoRegistro();
    }//GEN-LAST:event_btnNuevoGeneroActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnActualizarTablaGenero;
    private javax.swing.JButton btnBuscarPorCategoriaGenero;
    private javax.swing.JButton btnEliminarGenero;
    private javax.swing.JButton btnLimpiarGenero;
    private javax.swing.JButton btnModificarGenero;
    private javax.swing.JButton btnNuevoGenero;
    private javax.swing.JButton btnRegistrarGenero;
    private javax.swing.JComboBox<modelos.Categoria> cbCategoriaGenero;
    private javax.swing.JComboBox<modelos.Genero> cbGenero;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbGenero;
    private javax.swing.JTextField txtDescripcionGenero;
    // End of variables declaration//GEN-END:variables

    private void buscarPorCategoria(int categoriaId) {
        Resultado<Genero> resultado = ctrGen.listarPorCategoria(categoriaId);
        
        if (!resultado.isError()) {
            DefaultTableModel modeloFiltrado = new DefaultTableModel() {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };
            modeloFiltrado.addColumn("ID");
            modeloFiltrado.addColumn("DESCRIPCIÓN");
            modeloFiltrado.addColumn("ID CATEGORÍA");

            for (Genero g : resultado.getLista()) {
                modeloFiltrado.addRow(new Object[]{
                    g.getId(),
                    g.getDescripcion(),
                    g.getCategoria_id()
                });
            }
            
            if (modeloFiltrado.getRowCount() == 0) {
                JOptionPane.showMessageDialog(this, "No se encontraron géneros para esta categoría");
                cargarLista();
            } else {
                tbGenero.setModel(modeloFiltrado);
            }
        } else {
            JOptionPane.showMessageDialog(this, "Error al buscar géneros por categoría", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private void cargarCategorias() {
        Resultado<Categoria> res = ctrCat.listar();
        cbCategoriaGenero.removeAllItems();

        if (!res.isError()) {
            for (Categoria c : res.getLista()) {
                cbCategoriaGenero.addItem(c);
            }
        }
    }

    private void cargarLista() {
        Resultado<Genero> resultado = ctrGen.listar();
        modeloTabla = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        modeloTabla.addColumn("ID");
        modeloTabla.addColumn("DESCRIPCIÓN");
        modeloTabla.addColumn("ID CATEGORÍA");
        modeloTabla.addColumn("CATEGORÍA");

        if (!resultado.isError()) {
            for (Genero g : resultado.getLista()) {
                // Obtener nombre de categoría
                String categoriaNombre = "";
                for (int i = 0; i < cbCategoriaGenero.getItemCount(); i++) {
                    Categoria cat = (Categoria) cbCategoriaGenero.getItemAt(i);
                    if (cat.getId() == g.getCategoria_id()) {
                        categoriaNombre = cat.getDescripcion();
                        break;
                    }
                }
                
                modeloTabla.addRow(new Object[]{
                    g.getId(),
                    g.getDescripcion(),
                    g.getCategoria_id(),
                    categoriaNombre
                });
            }
        }

        tbGenero.setModel(modeloTabla);
        
        // Configurar ancho de columnas
        if (tbGenero.getColumnModel().getColumnCount() >= 4) {
            tbGenero.getColumnModel().getColumn(0).setPreferredWidth(50);
            tbGenero.getColumnModel().getColumn(1).setPreferredWidth(150);
            tbGenero.getColumnModel().getColumn(2).setPreferredWidth(80);
            tbGenero.getColumnModel().getColumn(3).setPreferredWidth(150);
        }
        
        
    }
    
    private void limpiar() {
        txtDescripcionGenero.setText("");
        if (cbCategoriaGenero.getItemCount() > 0) {
            cbCategoriaGenero.setSelectedIndex(0);
        }
        if (cbGenero.getItemCount() > 0) {
            cbGenero.setSelectedIndex(0);
        }
        generoSeleccionado = null;
        if (tbGenero.getRowCount() > 0) {
            tbGenero.clearSelection();
        }
        txtDescripcionGenero.requestFocus();
    }
    
    private void habilitarModoRegistro() {
        modoEdicion = false;
        btnRegistrarGenero.setText("AGREGAR");
        btnModificarGenero.setEnabled(true);
        btnEliminarGenero.setEnabled(true);
        cbGenero.setEnabled(true);
        limpiar();
    }
}
