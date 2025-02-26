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

        jPanel1 = new javax.swing.JPanel();
        jScrollPane3 = new javax.swing.JScrollPane();
        TableVisiter = new components.Table.Table();
        AddVisite = new javax.swing.JButton();
        UpdateVisite = new javax.swing.JButton();
        DeleteVisite = new javax.swing.JButton();

        jPanel1.setBackground(new java.awt.Color(153, 0, 153));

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
        TableVisiter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TableVisiterMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                TableVisiterMouseReleased(evt);
            }
        });
        jScrollPane3.setViewportView(TableVisiter);

        AddVisite.setText("AddVisite");
        AddVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddVisiteActionPerformed(evt);
            }
        });

        UpdateVisite.setText("UpdateVisite");
        UpdateVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateVisiteActionPerformed(evt);
            }
        });

        DeleteVisite.setText("DeletePat");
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
                .addGap(16, 16, 16)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 727, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 50, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(AddVisite, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(UpdateVisite, javax.swing.GroupLayout.DEFAULT_SIZE, 124, Short.MAX_VALUE))
                    .addComponent(DeleteVisite, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(51, 51, 51))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(80, 80, 80)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 281, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(AddVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(38, 38, 38)
                        .addComponent(UpdateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(41, 41, 41)
                        .addComponent(DeleteVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(221, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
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
