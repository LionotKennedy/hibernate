package components.Form;

import com.centremedical.dao.PatientDAO;
import com.centremedical.util.HibernateUtil;
import com.modal.patient.DeletePat;
import com.modal.patient.UpdatePat;
import com.modal.patient.Add;
import static connexionDB.connexion.connex;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.proteanit.sql.DbUtils;
import pages.page;

public final class form_3 extends javax.swing.JPanel {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static String dataProjectPat;

    public form_3() {
        initComponents();
        con = connexionDB.connexion.connex;
        DisplayPat();
        ControlsButtonPat();
    }

//  *********  RECUPERATION PATIENTS *********
    private void tablePatientsRowClicked(java.awt.event.MouseEvent evt) {
        int selectedRow = Table_Pat.getSelectedRow(); // Récupérer l'index de la ligne sélectionnée

        if (selectedRow >= 0) {
            form_3.dataProjectPat = (Table_Pat.getModel().getValueAt(selectedRow, 0).toString());
            String codePat = Table_Pat.getValueAt(selectedRow, 0).toString();  // Récupère l'ID (colonne 0)
            String nom = Table_Pat.getValueAt(selectedRow, 1).toString();      // Colonne 1 (Nom)
            String prenom = Table_Pat.getValueAt(selectedRow, 2).toString();   // Colonne 2 (Prénom)
            String sex = Table_Pat.getValueAt(selectedRow, 3).toString();    // Colonne 3 (Grade)
            String adress = Table_Pat.getValueAt(selectedRow, 3).toString();    // Colonne 3 (Grade)

            System.out.println("Code: " + codePat + ", Nom: " + nom + ", Prénom: " + prenom + ", Sex: " + sex + ", Adresse: " + adress);;
        }
    }
//  *********  ENDING PATIENT *********

//  *********  RECUPERATION PATIENTS *********
    public String GetTableResultPat() {
        return dataProjectPat;
    }
//  *********  ENDING PATIENTS *********

//  *********  RECUPERATION MEDECINS *********
    public void ControlsButtonPat() {
        UpdatePatbtn.setEnabled(false);
        DeletePat.setEnabled(false);
    }
//  *********  ENDING MEDECINS *********

//  *********  DISPLAY PATIENTS *********
    public void DisplayPat() {
        PatientDAO dao = new PatientDAO(HibernateUtil.getSessionFactory());
        ResultSet rs = dao.getPatientsAsResultSet();
        Table_Pat.setModel(DbUtils.resultSetToTableModel(rs));
    }
//  *********  ENDING MEDECINS *********

//  *********  SEARCHING DISPLAY PATIENTS *********
    private void filterPatients(String searchText) {
        PatientDAO dao = new PatientDAO(HibernateUtil.getSessionFactory());
        ResultSet rs;

        if (searchText.isEmpty()) {
            rs = dao.getPatientsAsResultSet(); // Charger tous les patients si le champ est vide
        } else {
            rs = dao.searchPatientsAsResultSet(searchText);
        }

        Table_Pat.setModel(DbUtils.resultSetToTableModel(rs));
    }
//  *********  ENDING MEDECINS *********

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelShadow1 = new components.panel.PanelShadow();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        Table_Pat = new components.Table.Table();
        AddPat = new javax.swing.JButton();
        UpdatePatbtn = new javax.swing.JButton();
        DeletePat = new javax.swing.JButton();
        searchPat = new components.controls_2.TextField();
        jLabel1 = new javax.swing.JLabel();

        panelShadow1.setShadowSize(3);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        Table_Pat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null},
                {null, null, null, null, null}
            },
            new String [] {
                "Code", "Nom", "Prénom", "Sex", "Adresse"
            }
        ));
        Table_Pat.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        Table_Pat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table_PatMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Table_PatMouseReleased(evt);
            }
        });
        jScrollPane2.setViewportView(Table_Pat);

        AddPat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/add.png"))); // NOI18N
        AddPat.setBorder(null);
        AddPat.setContentAreaFilled(false);
        AddPat.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        AddPat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddPatActionPerformed(evt);
            }
        });

        UpdatePatbtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/edit.png"))); // NOI18N
        UpdatePatbtn.setBorder(null);
        UpdatePatbtn.setContentAreaFilled(false);
        UpdatePatbtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        UpdatePatbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdatePatbtnActionPerformed(evt);
            }
        });

        DeletePat.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/delete.png"))); // NOI18N
        DeletePat.setBorder(null);
        DeletePat.setContentAreaFilled(false);
        DeletePat.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        DeletePat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeletePatActionPerformed(evt);
            }
        });

        searchPat.setLabelText("Recherche");
        searchPat.setLineColor(new java.awt.Color(153, 0, 153));
        searchPat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                searchPatKeyReleased(evt);
            }
        });

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/search.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(searchPat, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(380, 380, 380)
                        .addComponent(DeletePat, javax.swing.GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE)
                        .addGap(10, 10, 10)
                        .addComponent(UpdatePatbtn, javax.swing.GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE)
                        .addGap(10, 10, 10)
                        .addComponent(AddPat, javax.swing.GroupLayout.DEFAULT_SIZE, 53, Short.MAX_VALUE)
                        .addGap(35, 35, 35))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2)
                        .addGap(31, 31, 31))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(searchPat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(DeletePat)
                            .addComponent(UpdatePatbtn)
                            .addComponent(AddPat, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(14, 14, 14)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 527, Short.MAX_VALUE)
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

//  *********  CLICK TABLE PATIENTS *********
    private void Table_PatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_PatMouseClicked
        tablePatientsRowClicked(evt);
    }//GEN-LAST:event_Table_PatMouseClicked
//  *********  ENDING PATIENTS *********

//  *********  ACT PATIENTS *********    
    private void Table_PatMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_PatMouseReleased
        UpdatePatbtn.setEnabled(true);
        DeletePat.setEnabled(true);
    }//GEN-LAST:event_Table_PatMouseReleased
//  *********  ENDING PATIENTS *********

//  *********  ADD PATIENT *********
    private void AddPatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddPatActionPerformed
        Add add_pat = new Add();
        add_pat.setVisible(true);
        add_pat.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (add_pat.isInstant()) {
                    DisplayPat();
                }
            }
        });
    }//GEN-LAST:event_AddPatActionPerformed
//  *********  ENDING PATIENTS *********

//  *********  UPDATE PATIENTS *********    
    private void UpdatePatbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdatePatbtnActionPerformed
        UpdatePat updatePat = new UpdatePat();
        updatePat.setVisible(true);
        updatePat.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (updatePat.isInstant()) {
                    DisplayPat();
                    ControlsButtonPat();
                }
            }
        });
    }//GEN-LAST:event_UpdatePatbtnActionPerformed
//  *********  ENDING PATIENTS *********

//  *********  DELETE PATIENTS *********    
    private void DeletePatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_DeletePatActionPerformed
        DeletePat deletepat = new DeletePat();
        deletepat.setVisible(true);
        deletepat.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (deletepat.isInstant()) {
                    DisplayPat();
                    ControlsButtonPat();
                }
            }
        });
    }//GEN-LAST:event_DeletePatActionPerformed
//  *********  ENDING PATIENTS *********

//  *********  SEARCH PATIENTS *********   
    private void searchPatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchPatKeyReleased
        String searchText = searchPat.getText();
        filterPatients(searchText);
    }//GEN-LAST:event_searchPatKeyReleased
//  *********  ENDING PATIENTS *********

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddPat;
    private javax.swing.JButton DeletePat;
    private components.Table.Table Table_Pat;
    private javax.swing.JButton UpdatePatbtn;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane2;
    private components.panel.PanelShadow panelShadow1;
    private components.controls_2.TextField searchPat;
    // End of variables declaration//GEN-END:variables

    //  *********  DISPLAY PATIENTS *********
//    public final void DisplayPat() {
//        try {
//            String request = "SELECT codepat AS \"CODE\",nom_pat AS \"NOM\",prenom_pat AS \"PRENOM\",sexe_pat AS \"SEX\",adresse_pat AS \"ADRESSE\" FROM patients ORDER BY codepat ASC";
//            prepare = connex.prepareStatement(request);
//            resul = prepare.executeQuery();
//            Table_Pat.setModel(DbUtils.resultSetToTableModel(resul));
//        } catch (SQLException ex) {
//            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//        public void RecuperationPat() {
//        try {
//            int row = Table_Pat.getSelectedRow();
//            if (row != -1) { // Vérifier si une ligne est sélectionnée
//                form_3.dataProjectPat = (Table_Pat.getModel().getValueAt(row, 0).toString());
//                // Reste du code de récupération des données
//                String request = "SELECT * FROM patients WHERE codepat='" + dataProjectPat + "' ";
//                prepare = connex.prepareStatement(request);
//                resul = prepare.executeQuery();
//
//                if (resul.next()) {
//                    String R1 = resul.getString("codepat");
//                    System.out.println(R1);
//                    String R2 = resul.getString("nom_pat");
//                    System.out.println(R2);
//                    String R3 = resul.getString("prenom_pat");
//                    System.out.println(R3);
//                    String R4 = resul.getString("sexe_pat");
//                    System.out.println(R4);
//                    String R5 = resul.getString("adresse_pat");
//                    System.out.println(R5);
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//    }
//    
    //        try {
//            String search = searchPat.getText().trim().toLowerCase();
//            System.out.println(search);
//            String request = "SELECT codepat AS \"CODE\", nom_pat AS \"NOM\", prenom_pat AS \"PRENOM\", sexe_pat AS \"SEX\", adresse_pat AS \"ADRESSE\" "
//                    + "FROM patients "
//                    + "WHERE CAST(codepat AS VARCHAR) LIKE ? OR LOWER(nom_pat) LIKE ?";
//            prepare = connex.prepareStatement(request);
//            prepare.setString(1, "%" + search + "%");
//            prepare.setString(2, "%" + search + "%");
//            resul = prepare.executeQuery();
//            Table_Pat.setModel(DbUtils.resultSetToTableModel(resul));
//        } catch (SQLException ex) {
//            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
//        }
}
