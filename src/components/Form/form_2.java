package components.Form;

import com.centremedical.dao.MedecinDAO;
import com.centremedical.util.HibernateUtil;
import com.modal.medecin.Delete;
import com.modal.medecin.add;
import com.modal.medecin.update;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import net.proteanit.sql.DbUtils;

public final class form_2 extends javax.swing.JPanel {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static String dataProject;

    public form_2() {
        initComponents();
        con = connexionDB.connexion.connex;
//        DisplayMed();
        loadTable();
        ControlsButton();
    }

    //  *********  DISPLAY MEDECINS *********
    public void loadTable() {
        MedecinDAO dao = new MedecinDAO(HibernateUtil.getSessionFactory());
        ResultSet rs = dao.getMedecinsAsResultSet();
        Table_Med.setModel(DbUtils.resultSetToTableModel(rs));
    }
    //  *********  ENDING MEDECINS *********

//  *********  RECUPERATION MEDECINS *********
    public void ControlsButton() {
        UpdateMed.setEnabled(false);
        delete_Med.setEnabled(false);
    }
//  *********  ENDING MEDECINS *********

//  *********  RECUPERATION MEDECINS *********
        private void tableRowClicked(java.awt.event.MouseEvent evt) {
        int selectedRow = Table_Med.getSelectedRow(); // Récupérer l'index de la ligne sélectionnée

        if (selectedRow >= 0) {
            form_2.dataProject = (Table_Med.getModel().getValueAt(selectedRow, 0).toString());
            String codeMed = Table_Med.getValueAt(selectedRow, 0).toString();  // Récupère l'ID (colonne 0)
            String nom = Table_Med.getValueAt(selectedRow, 1).toString();      // Colonne 1 (Nom)
            String prenom = Table_Med.getValueAt(selectedRow, 2).toString();   // Colonne 2 (Prénom)
            String grade = Table_Med.getValueAt(selectedRow, 3).toString();    // Colonne 3 (Grade)
            System.out.println("Code: " + codeMed + ", Nom: " + nom + ", Prénom: " + prenom + ", Grade: " + grade);

        }
    }
//  *********  ENDING MEDECINS *********

//  *********  RECUPERATION MEDECINS *********
    public String GetTableResult() {
        return dataProject;
    }
//  *********  ENDING MEDECINS *********

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelShadow1 = new components.panel.PanelShadow();
        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table_Med = new components.Table.Table();
        add = new javax.swing.JButton();
        UpdateMed = new javax.swing.JButton();
        delete_Med = new javax.swing.JButton();

        panelShadow1.setShadowSize(3);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        Table_Med.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Code", "Nom", "Prénom", "Grade"
            }
        ));
        Table_Med.setFont(new java.awt.Font("Segoe UI", 0, 16)); // NOI18N
        Table_Med.setPreferredScrollableViewportSize(new java.awt.Dimension(450, 568));
        Table_Med.setSelectionBackground(new java.awt.Color(153, 90, 164));
        Table_Med.setShowGrid(false);
        Table_Med.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table_MedMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Table_MedMouseReleased(evt);
            }
        });
        Table_Med.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                Table_MedKeyReleased(evt);
            }
        });
        jScrollPane1.setViewportView(Table_Med);

        add.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/add.png"))); // NOI18N
        add.setBorder(null);
        add.setContentAreaFilled(false);
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });

        UpdateMed.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/edit.png"))); // NOI18N
        UpdateMed.setBorder(null);
        UpdateMed.setContentAreaFilled(false);
        UpdateMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateMedActionPerformed(evt);
            }
        });

        delete_Med.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/delete.png"))); // NOI18N
        delete_Med.setBorder(null);
        delete_Med.setContentAreaFilled(false);
        delete_Med.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete_MedActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(930, 930, 930)
                .addComponent(delete_Med, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(UpdateMed, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                .addGap(10, 10, 10)
                .addComponent(add, javax.swing.GroupLayout.DEFAULT_SIZE, 40, Short.MAX_VALUE)
                .addGap(20, 20, 20))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1)
                .addGap(22, 22, 22))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(delete_Med)
                    .addComponent(UpdateMed)
                    .addComponent(add))
                .addGap(23, 23, 23)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 516, Short.MAX_VALUE)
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
            .addComponent(panelShadow1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelShadow1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

//  *********  CLICK TABLE MEDECINS *********
    private void Table_MedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_MedMouseClicked
        tableRowClicked(evt);
    }//GEN-LAST:event_Table_MedMouseClicked
//  *********  ENDING MEDECINS *********

//  *********  BUTTON ACTIVE MEDECINS *********
    private void Table_MedMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_MedMouseReleased
        UpdateMed.setEnabled(true);
        delete_Med.setEnabled(true);
    }//GEN-LAST:event_Table_MedMouseReleased
//  *********  ENDING MEDECINS *********

//  *********  TSY IZY TOY MEDECINS *********
    private void Table_MedKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Table_MedKeyReleased
        UpdateMed.setEnabled(true);
        delete_Med.setEnabled(true);
    }//GEN-LAST:event_Table_MedKeyReleased
//  *********  ENDING MEDECINS *********

//  *********  ADD MEDECINS *********
    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
        add addModal = new add();
        addModal.setVisible(true);
        addModal.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (addModal.isInstant()) {
//                    DisplayMed();
                    loadTable();
                    ControlsButton();
                }
            }
        });
    }//GEN-LAST:event_addActionPerformed
//  *********  ENDING MEDECINS *********

//  *********  UPDATE MEDECINS *********
    private void UpdateMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateMedActionPerformed
        update Update_Med = new update();
        Update_Med.setVisible(true);
        Update_Med.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (Update_Med.isInstant()) {
//                    DisplayMed();
                    loadTable();
                    ControlsButton();
                }
            }
        });
    }//GEN-LAST:event_UpdateMedActionPerformed
//  *********  ENDING MEDECINS *********

//  *********  DELETE MEDECINS *********
    private void delete_MedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delete_MedActionPerformed
        Delete delete_Med = new Delete();
        delete_Med.setVisible(true);
        delete_Med.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (delete_Med.isInstant()) {
//                    DisplayMed();
                    loadTable();
                    ControlsButton();
                }
            }
        });
    }//GEN-LAST:event_delete_MedActionPerformed
//  *********  ENDING MEDECINS *********


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private components.Table.Table Table_Med;
    private javax.swing.JButton UpdateMed;
    private javax.swing.JButton add;
    private javax.swing.JButton delete_Med;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private components.panel.PanelShadow panelShadow1;
    // End of variables declaration//GEN-END:variables


    
    
    //  *********  DISPLAY MEDECINS *********
//    public final void DisplayMed() {
//        try {
//            String request = "SELECT codemed AS \"CODE\",nom_med AS \"NOM\",prenom_med AS \"PRENOM\",grade_med AS \"GRADE\" FROM medecins ORDER BY codemed ASC";
//            prepare = connex.prepareStatement(request);
//            resul = prepare.executeQuery();
//            Table_Med.setModel(DbUtils.resultSetToTableModel(resul));
//        } catch (SQLException ex) {
//            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//  *********  ENDING MEDECINS *********
    
    
    
    
    
    //    public void Recuperation() {
//        try {
//            int row = Table_Med.getSelectedRow();
//            if (row != -1) { // Vérifier si une ligne est sélectionnée
//                form_2.dataProject = (Table_Med.getModel().getValueAt(row, 0).toString());
//                // Reste du code de récupération des données
//                String request = "SELECT * FROM medecins WHERE codemed='" + dataProject + "' ";
//                prepare = connex.prepareStatement(request);
//                resul = prepare.executeQuery();
//
//                if (resul.next()) {
//                    String R1 = resul.getString("codemed");
//                    System.out.println(R1);
//                    String R2 = resul.getString("nom_med");
//                    System.out.println(R2);
//                    String R3 = resul.getString("prenom_med");
//                    System.out.println(R3);
//                    String R4 = resul.getString("grade_med");
//                    System.out.println(R4);
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//    }
    
}
