/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package modaexpress_gm;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;


public class Producto extends javax.swing.JFrame {

    //Atributos
    Conexion objcon; 
    ResultSet rs; 
    ResultSetMetaData rsmd; 
    String tabla, campos, datos, cod;
    DefaultTableModel mod;
    
    //metodo ver la tabla
    public void cargarTabla(){
        
        try {
            mod = new DefaultTableModel();
            tabla = "producto";
            rs = objcon.consDatos(tabla);
            rsmd = rs.getMetaData();
            int col = rsmd.getColumnCount();
            for(int i = 1; i<=col; i++){
                mod.addColumn(rsmd.getColumnName(i));
                
            }
            while(rs.next()){
                Object []row = new Object[col];
                for(int i = 0; i<col; i++){
                    row[i]=rs.getObject(i+1);
 
                }
                mod.addRow(row);
            }
            
            tbprod.setModel(mod);
        } catch (SQLException ex) {
            Logger.getLogger(Producto.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //metodo para cargar los combobox
    public void verCombo(String tb, javax.swing.JComboBox cmb){
        try {
            cmb.removeAllItems();
            cmb.addItem("seleccionar una opcion");
            rs = objcon.consDatos(tb);
            while (rs.next()){
                cmb.addItem(new CargarCombo(rs.getInt(1), rs.getString(2)));
            }
        } catch (SQLException ex) {
            Logger.getLogger(Producto.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    //Metodo construcor
    public Producto() {
        objcon = new Conexion();
        initComponents();
        cargarTabla();
        verCombo("categoria", comcat);
        verCombo("proveedor", compro);
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btcrear = new javax.swing.JButton();
        btbuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbprod = new javax.swing.JTable();
        txtdes = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtpre = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtcan = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        btmod = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        comcat = new javax.swing.JComboBox<>();
        compro = new javax.swing.JComboBox<>();

        jMenuItem1.setText("Eliminar");
        jMenuItem1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jMenuItem1MouseClicked(evt);
            }
        });
        jMenuItem1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem1ActionPerformed(evt);
            }
        });
        jPopupMenu1.add(jMenuItem1);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Mono Uralic", 3, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 102, 204));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("GESTION DE PRODUCTO");

        jLabel2.setFont(new java.awt.Font("Mono Uralic", 3, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 0, 153));
        jLabel2.setText("Descripcion");

        btcrear.setFont(new java.awt.Font("Mono Uralic", 3, 13)); // NOI18N
        btcrear.setForeground(new java.awt.Color(0, 204, 153));
        btcrear.setText("Crear");
        btcrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btcrearActionPerformed(evt);
            }
        });

        btbuscar.setFont(new java.awt.Font("Mono Uralic", 3, 13)); // NOI18N
        btbuscar.setText("Buscar");

        tbprod.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbprod.setComponentPopupMenu(jPopupMenu1);
        tbprod.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbprodMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbprod);

        jLabel3.setFont(new java.awt.Font("Mono Uralic", 3, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 0, 153));
        jLabel3.setText("Precio");

        jLabel4.setFont(new java.awt.Font("Mono Uralic", 3, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 0, 153));
        jLabel4.setText("Cantidad");

        jLabel5.setFont(new java.awt.Font("Mono Uralic", 3, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(102, 0, 102));

        btmod.setFont(new java.awt.Font("Mono Uralic", 1, 13)); // NOI18N
        btmod.setText("modificar");
        btmod.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btmodActionPerformed(evt);
            }
        });

        jLabel6.setFont(new java.awt.Font("Mono Uralic", 3, 13)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 0, 153));
        jLabel6.setText("Proveedor:");

        jLabel7.setFont(new java.awt.Font("Mono Uralic", 3, 13)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 0, 153));
        jLabel7.setText("Categoria:");

        comcat.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        compro.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btcrear)
                        .addGap(60, 60, 60)
                        .addComponent(btbuscar)
                        .addGap(41, 41, 41)
                        .addComponent(btmod))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 49, Short.MAX_VALUE)
                        .addComponent(txtcan, javax.swing.GroupLayout.PREFERRED_SIZE, 222, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txtpre)
                            .addComponent(txtdes)))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel6, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(jLabel5))
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(28, 28, 28)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(compro, 0, 121, Short.MAX_VALUE)
                                            .addComponent(comcat, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(215, 215, 215))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtdes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(txtpre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtcan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addGap(49, 49, 49)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(comcat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel5)
                .addGap(42, 42, 42)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(compro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 31, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btbuscar)
                    .addComponent(btcrear)
                    .addComponent(btmod))
                .addGap(33, 33, 33)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btcrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btcrearActionPerformed
        
        try {
            int cate = 0, prov = 0;
            if(comcat.getSelectedIndex()>0){
                CargarCombo cc = (CargarCombo) comcat.getSelectedItem();
                cate = cc.getId();
            }
            
            if(compro.getSelectedIndex()>0){
                CargarCombo cc = (CargarCombo) compro.getSelectedItem();
                prov = cc.getId();
            }
            tabla = "producto";
            campos = "`descripcion`, `precio`, `cantidad`, `id_categoria`, `id_proveedor`";
            datos = "'"+ txtdes.getText()+"'";
            datos += ", '"+ txtpre.getText()+"'";
            datos += ", '"+ txtcan.getText()+"'";
            datos += ", '"+cate + "'";
            datos += ", '"+prov + "'";
               
            objcon.CrearDatos(tabla,campos, datos);
            cargarTabla();
        } catch (SQLException ex) {
            Logger.getLogger(Producto.class.getName()).log(Level.SEVERE, null, ex);
        }
        

    }//GEN-LAST:event_btcrearActionPerformed

    public void seleccionarID(String tb, javax.swing.JComboBox cmb){
        for(int i=0; i<cmb.getItemCount(); i++){
            Object it = cmb.getItemAt(i);
            if(it instanceof CargarCombo){
                CargarCombo objc = (CargarCombo) it;
                if(String.valueOf(objc.getId()).equals(tb)){
                    cmb.setSelectedIndex(i);
                    break;
                }
            }
        }
    }
    
    private void tbprodMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbprodMouseClicked
        int f = tbprod.getSelectedRow();
        cod = tbprod.getValueAt(f, 0).toString();
        txtdes.setText(tbprod.getValueAt(f, 1).toString());
        txtpre.setText(tbprod.getValueAt(f, 2).toString());
        txtcan.setText(tbprod.getValueAt(f, 3).toString());
        seleccionarID(tbprod.getValueAt(f, 4).toString(),comcat);
        seleccionarID(tbprod.getValueAt(f, 5).toString(),compro);
        
    }//GEN-LAST:event_tbprodMouseClicked

    private void btmodActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btmodActionPerformed
        
        try {
            int cate = 0, prov = 0;
            if(comcat.getSelectedIndex()>0){
                CargarCombo cc = (CargarCombo) comcat.getSelectedItem();
                cate = cc.getId();
            }
            
            if(compro.getSelectedIndex()>0){
                CargarCombo cc = (CargarCombo) compro.getSelectedItem();
                prov = cc.getId();
            }
            campos = "`id_producto`='" + cod +"'";
            datos = " descripcion='"+ txtdes.getText()+"'";
            datos += ", precio='"+ txtpre.getText()+"'";
            datos += ", cantidad='"+ txtcan.getText()+"'";
            datos += ", id_categoria='"+ cate+"'";
            datos += ", id_proveedor='"+ prov+"'";
            tabla = "producto";
            objcon.modDatos(tabla,campos, datos);
            cargarTabla();
        } catch (SQLException ex) {
            Logger.getLogger(Producto.class.getName()).log(Level.SEVERE, null, ex);
        }
        
    }//GEN-LAST:event_btmodActionPerformed

    private void jMenuItem1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jMenuItem1MouseClicked
       
    }//GEN-LAST:event_jMenuItem1MouseClicked

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        try {
            int f = tbprod.getSelectedRow();
            cod = tbprod.getValueAt(f, 0).toString();
            campos = "`id_producto`= '" + cod +"'";
            tabla = "producto";
            objcon.eliDatos(tabla,campos);
            cargarTabla();
        } catch (SQLException ex) {
            Logger.getLogger(Producto.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Producto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Producto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Producto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Producto.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Producto().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btbuscar;
    private javax.swing.JButton btcrear;
    private javax.swing.JButton btmod;
    private javax.swing.JComboBox<String> comcat;
    private javax.swing.JComboBox<String> compro;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tbprod;
    private javax.swing.JTextField txtcan;
    private javax.swing.JTextField txtdes;
    private javax.swing.JTextField txtpre;
    // End of variables declaration//GEN-END:variables
}
