package components.Form;

import com.centremedical.dao.VisiterDAO;
import com.centremedical.util.HibernateUtil;
import com.modal.visite.AddVisite;
import com.modal.visite.DeleteVisite;
import com.modal.visite.UpdateVisite;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public final class form_4 extends javax.swing.JPanel {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static String dataProjectVisite;

    public form_4() {
        initComponents();
        con = connexionDB.connexion.connex;
//        DisplayVisite();
        ControlsButtonVisite();
        DisplayVisite();
    }

//  *********  RECUPERATION VISITERS *********
    public String GetTableResultVisite() {
        return dataProjectVisite;
    }
//  *********  ENDING VISITERS *********

//  *********  RECUPERATION MEDECINS *********
    public void ControlsButtonVisite() {
        UpdateVisite.setEnabled(false);
        DeleteVisite.setEnabled(false);
    }
//  *********  ENDING MEDECINS *********

//  *********  DISPLAY VISITERS *********
    public void DisplayVisite() {
        VisiterDAO dao = new VisiterDAO(HibernateUtil.getSessionFactory());
        ResultSet rs = dao.getVisiterAsResultSet();
        TableVisiter.setModel(DbUtils.resultSetToTableModel(rs));
    }
//  *********  ENDING VISITERS *********

    private void RecuperatioVisiters(java.awt.event.MouseEvent evt) {
        int selectedRow = TableVisiter.getSelectedRow(); // Récupérer l'index de la ligne sélectionnée

        if (selectedRow >= 0) {
            form_4.dataProjectVisite = (TableVisiter.getModel().getValueAt(selectedRow, 0).toString());
            String id = TableVisiter.getValueAt(selectedRow, 0).toString();  // Récupère l'ID (colonne 0)
            String codemed = TableVisiter.getValueAt(selectedRow, 1).toString();      // Colonne 1 (Nom)
            String codepat = TableVisiter.getValueAt(selectedRow, 2).toString();   // Colonne 2 (Prénom)
            String date = TableVisiter.getValueAt(selectedRow, 3).toString();    // Colonne 3 (Grade)

            // Afficher les valeurs dans une boîte de dialogue ou dans un champ
            System.out.println("id: " + id + ", codemed: " + codemed + ", codepat: " + codepat + ", date: " + date);

        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelShadow1 = new components.panel.PanelShadow();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        TableVisiter = new components.Table.Table();
        AddVisite = new javax.swing.JButton();
        UpdateVisite = new javax.swing.JButton();
        DeleteVisite = new javax.swing.JButton();

        panelShadow1.setShadowSize(3);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        TableVisiter.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null},
                {null, null, null},
                {null, null, null},
                {null, null, null}
            },
            new String [] {
                "Code Medecins", "Code Patients", "Date de visite"
            }
        ));
        TableVisiter.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        TableVisiter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableVisiterMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                TableVisiterMouseReleased(evt);
            }
        });
        jScrollPane3.setViewportView(TableVisiter);

        AddVisite.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/add.png"))); // NOI18N
        AddVisite.setBorder(null);
        AddVisite.setContentAreaFilled(false);
        AddVisite.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        AddVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddVisiteActionPerformed(evt);
            }
        });

        UpdateVisite.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/edit.png"))); // NOI18N
        UpdateVisite.setBorder(null);
        UpdateVisite.setContentAreaFilled(false);
        UpdateVisite.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        UpdateVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateVisiteActionPerformed(evt);
            }
        });

        DeleteVisite.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/delete.png"))); // NOI18N
        DeleteVisite.setBorder(null);
        DeleteVisite.setContentAreaFilled(false);
        DeleteVisite.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DeleteVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteVisiteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(930, 930, 930)
                .addComponent(DeleteVisite, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(UpdateVisite, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(AddVisite, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                .addGap(32, 32, 32))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jScrollPane3)
                .addGap(28, 28, 28))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(DeleteVisite)
                    .addComponent(UpdateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(AddVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.DEFAULT_SIZE, 514, Short.MAX_VALUE)
                .addGap(27, 27, 27))
        );

        javax.swing.GroupLayout panelShadow1Layout = new javax.swing.GroupLayout(panelShadow1);
        panelShadow1.setLayout(panelShadow1Layout);
        panelShadow1Layout.setHorizontalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        panelShadow1Layout.setVerticalGroup(
            panelShadow1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelShadow1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelShadow1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelShadow1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

//  *********  CLICK TABLE VISITE *********
    private void TableVisiterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableVisiterMouseClicked
        RecuperatioVisiters(evt);
    }//GEN-LAST:event_TableVisiterMouseClicked
//  *********  ENDING VISITE *********

//  *********  CLICK VISITE *********    
    private void TableVisiterMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableVisiterMouseReleased
        UpdateVisite.setEnabled(true);
        DeleteVisite.setEnabled(true);
    }//GEN-LAST:event_TableVisiterMouseReleased
//  *********  ENDING VISITE *********

//  *********  ADD VISITE *********
    private void AddVisiteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddVisiteActionPerformed
        AddVisite addVisite = new AddVisite();
        addVisite.setVisible(true);
        addVisite.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (addVisite.isInstant()) {
                    DisplayVisite();
                }
            }
        });
    }//GEN-LAST:event_AddVisiteActionPerformed
//  *********  ENDING VISITE *********

//  *********  UPDATE VISITE *********   
    private void UpdateVisiteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateVisiteActionPerformed
        UpdateVisite updateVisite = new UpdateVisite();
        updateVisite.setVisible(true);
        updateVisite.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (updateVisite.isInstant()) {
                    DisplayVisite();
                    ControlsButtonVisite();
                }
            }
        });
    }//GEN-LAST:event_UpdateVisiteActionPerformed
//  *********  ENDING VISITE *********

//  *********  DELETE VISITE *********    
    private void DeleteVisiteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeleteVisiteActionPerformed
        DeleteVisite delete_Visi = new DeleteVisite();
        delete_Visi.setVisible(true);
        delete_Visi.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (delete_Visi.isInstant()) {
                    DisplayVisite();
                    ControlsButtonVisite();
                }
            }
        });
    }//GEN-LAST:event_DeleteVisiteActionPerformed
//  *********  ENDING VISITE *********


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddVisite;
    private javax.swing.JButton DeleteVisite;
    private components.Table.Table TableVisiter;
    private javax.swing.JButton UpdateVisite;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane3;
    private components.panel.PanelShadow panelShadow1;
    // End of variables declaration//GEN-END:variables

    //    public void RecuperatioVisiters() {
//        try {
//            int row = TableVisiter.getSelectedRow();
//            if (row != -1) { // Vérifier si une ligne est sélectionnée
//                form_4.dataProjectVisite = (TableVisiter.getModel().getValueAt(row, 0).toString());
//                form_4.dataProjectVisite_2 = (TableVisiter.getModel().getValueAt(row, 1).toString());
//                form_4.dataProjectVisite_3 = (TableVisiter.getModel().getValueAt(row, 2).toString());
//                // Reste du code de récupération des données
//                String request = "SELECT * FROM visiters WHERE codemed='" + dataProjectVisite + "' AND codepat='" + dataProjectVisite_2 + "' AND date_visite='" + dataProjectVisite_3 + "' ";
////                String request2 = "SELECT * FROM visiters WHERE  date_visite='" + dataProjectVisite_3 + "' ";
//                prepare = connex.prepareStatement(request);
////                prepare = connex.prepareStatement(request2);
//                resul = prepare.executeQuery();
//
//                if (resul.next()) {
//                    String R1 = resul.getString("codemed");
//                    System.out.println(R1);
//                    String R2 = resul.getString("codepat");
//                    System.out.println(R2);
//                    String R3 = resul.getString("date_visite");
//                    System.out.println(R3);
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//    }
    // Tu peux aussi afficher ces valeurs dans des `JTextField` si tu en as
    // txtCodeMed.setText(codeMed);
    // txtNom.setText(nom);
    // txtPrenom.setText(prenom);
    // txtGrade.setText(grade);
//  *********  RECUPERATION VISITERS 2 *********
//    public String GetTableResultVisite_2() {
//        return dataProjectVisite_2;
//    }
//  *********  ENDING VISITERS *********
//  *********  RECUPERATION VISITERS 2 *********
//    public String GetTableResultVisite_3() {
//        return dataProjectVisite_3;
//    }
//  *********  ENDING VISITERS *********
    //    public final void DisplayVisite() {
//        try {
//            String request = "SELECT codemed AS \"CODE MEDECINS\",codepat AS \"CODE PATIENTS\",date_visite AS \"DATE DE VISITE\" FROM visiters ORDER BY codevis ASC";
//            prepare = connex.prepareStatement(request);
//            resul = prepare.executeQuery();
//            TableVisiter.setModel(DbUtils.resultSetToTableModel(resul));
//        } catch (SQLException ex) {
//            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
}
