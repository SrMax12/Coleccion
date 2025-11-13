package Presentacion;

import Dominio.*;
import java.awt.event.KeyEvent;
import javax.swing.table.DefaultTableModel;
import javax.swing.JOptionPane;

public class Formulario extends javax.swing.JFrame {
    
    private void ActualizarTabla(){
        DefaultTableModel model= (DefaultTableModel) this.Tabla.getModel();
        model.setRowCount(0);
        
        int Fila = 0;
        for (Mascotas Mascota :Lista.getMascotas()) {
            model.addRow(new Object[]{Mascota.getEdad(), 
            Mascota.getNombre(), Mascota.getSexo(), "Eliminar"});
            
            model.setValueAt("Eliminar", Fila, 3);
            Fila++;
        }
    }

   private Mascotas Mascota;
   private Lista Lista;
    
    public Formulario() {
        initComponents();
        this.Mascota=Mascota;
        ActualizarTabla();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Variables = new javax.swing.JTabbedPane();
        Registar = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        Nick = new javax.swing.JTextField();
        Eda = new javax.swing.JTextField();
        Genero = new javax.swing.JTextField();
        Bot_Registrar = new javax.swing.JButton();
        Lista_ = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel4.setText("Nombre");

        jLabel5.setText("Edad");

        jLabel6.setText("Sexo");

        Nick.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                NickActionPerformed(evt);
            }
        });

        Eda.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                EdaActionPerformed(evt);
            }
        });

        Genero.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GeneroActionPerformed(evt);
            }
        });

        Bot_Registrar.setText("Registrar a la mascota");
        Bot_Registrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Bot_RegistrarActionPerformed(evt);
            }
        });
        Bot_Registrar.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                Bot_RegistrarKeyPressed(evt);
            }
        });

        javax.swing.GroupLayout RegistarLayout = new javax.swing.GroupLayout(Registar);
        Registar.setLayout(RegistarLayout);
        RegistarLayout.setHorizontalGroup(
            RegistarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RegistarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(RegistarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(RegistarLayout.createSequentialGroup()
                        .addComponent(jLabel5)
                        .addGap(18, 18, 18)
                        .addComponent(Eda, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(RegistarLayout.createSequentialGroup()
                        .addComponent(jLabel6)
                        .addGap(18, 18, 18)
                        .addComponent(Genero, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(RegistarLayout.createSequentialGroup()
                        .addComponent(jLabel4)
                        .addGap(18, 18, 18)
                        .addComponent(Nick, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, RegistarLayout.createSequentialGroup()
                .addContainerGap(190, Short.MAX_VALUE)
                .addComponent(Bot_Registrar)
                .addGap(86, 86, 86))
        );
        RegistarLayout.setVerticalGroup(
            RegistarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(RegistarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(RegistarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel4)
                    .addComponent(Nick, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(RegistarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(Eda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(RegistarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel6)
                    .addComponent(Genero, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(62, 62, 62)
                .addComponent(Bot_Registrar)
                .addContainerGap(126, Short.MAX_VALUE))
        );

        Variables.addTab("Registrar Mascota", Registar);

        Tabla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Nombre", "Edad", "Sexo", "Eliminar"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        Tabla.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TablaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(Tabla);
        if (Tabla.getColumnModel().getColumnCount() > 0) {
            Tabla.getColumnModel().getColumn(0).setResizable(false);
            Tabla.getColumnModel().getColumn(1).setResizable(false);
            Tabla.getColumnModel().getColumn(2).setResizable(false);
            Tabla.getColumnModel().getColumn(3).setResizable(false);
        }

        javax.swing.GroupLayout Lista_Layout = new javax.swing.GroupLayout(Lista_);
        Lista_.setLayout(Lista_Layout);
        Lista_Layout.setHorizontalGroup(
            Lista_Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 421, Short.MAX_VALUE)
        );
        Lista_Layout.setVerticalGroup(
            Lista_Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 319, Short.MAX_VALUE)
        );

        Variables.addTab("Lista de Mascota", Lista_);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Variables)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Variables)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void NickActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_NickActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_NickActionPerformed

    private void EdaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EdaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_EdaActionPerformed

    private void Bot_RegistrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Bot_RegistrarActionPerformed
        String Nombre = Nick.getText();
        String Sexo = Genero.getText();
        int Edad = Integer.parseInt(Eda.getText());
        
        Mascotas NuevaMascota = new Mascotas(Nombre, Edad, Sexo);
        this.Lista.AgregarMascota(NuevaMascota);
        
        JOptionPane.showConfirmDialog(this, 
                "Mascota ingresada correctamente", 
                "Nueva Mascota",JOptionPane.INFORMATION_MESSAGE);
        
      ActualizarTabla();
      
      this.Nick.setText("");
      this.Eda.setText("");
      this.Genero.setText("");
    }//GEN-LAST:event_Bot_RegistrarActionPerformed

    private void GeneroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GeneroActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_GeneroActionPerformed

    private void Bot_RegistrarKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Bot_RegistrarKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            Aceptar();
        }

    }//GEN-LAST:event_Bot_RegistrarKeyPressed

    private void TablaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablaMouseClicked
        int Fila = Tabla.getSelectedRow();
        int Columna = Tabla.getSelectedColumn();
        
        if(Columna == 3){
            int Opcion = JOptionPane.showConfirmDialog(this,"Seguro deaseas elimianr el elemento?",
                    "Eliminar", JOptionPane.YES_NO_OPTION);
            if (Opcion == JOptionPane.YES_NO_OPTION){
                this.Lista.EliminarMascota(Fila);
                this.ActualizarTabla();
            }
        }
    }//GEN-LAST:event_TablaMouseClicked

    private void Aceptar(){
        if(!Nick.getText().equals("") && !Eda.getText().equals("") && !Genero.getText().equals("")){
        String Nombre= Nick.getText(); 
         int Edad = Integer.parseInt(Eda.getText());
         String Sexo = Genero.getSelectedText();
      
        Mascotas NuevaMascota= new Mascotas (Nombre, Edad, Sexo);
        this.Lista.AgregarMascota(NuevaMascota);
      
      JOptionPane.showMessageDialog(this,
              "Cliente ingresado correctamente", 
              "Nuevo Cliente", 
              JOptionPane.INFORMATION_MESSAGE);
      
      
      
    }else{
      JOptionPane.showMessageDialog(this,
              "Campo Vacio", 
              "Ingrese la informacion en el campo vacio", 
              JOptionPane.INFORMATION_MESSAGE);        
    }
}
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
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Formulario.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Formulario().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Bot_Registrar;
    private javax.swing.JTextField Eda;
    private javax.swing.JTextField Genero;
    private javax.swing.JPanel Lista_;
    private javax.swing.JTextField Nick;
    private javax.swing.JPanel Registar;
    private javax.swing.JTable Tabla;
    private javax.swing.JTabbedPane Variables;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
