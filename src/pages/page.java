package pages;

import components.Form.form_1;
import components.Form.form_2;
import components.Form.form_3;
import components.Form.form_4;
import components.medecins.Delete;
import components.Patient.Add;
import components.Patient.DeletePat;
import components.Patient.UpdatePat;
import components.Visite.AddVisite;
import components.Visite.DeleteVisite;
import components.Visite.UpdateVisite;
import components.event.EventMenu;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import components.medecins.add;
import components.medecins.update;
import static connexionDB.connexion.connex;
import java.awt.Component;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import net.proteanit.sql.DbUtils;

public final class page extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static String dataProject;
    static String dataProjectPat;
    static String dataProjectVisite;
    static String dataProjectVisite_2;
    static String dataProjectVisite_3;

    public page() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        con = connexionDB.connexion.connex;
        DisplayMed();
        ControlsButton();
        DisplayPat();
        ControlsButtonPat();
        DisplayVisite();
        ControlsButtonVisite();

        EventMenu event = new EventMenu() {
            @Override
            public void selected(int index) {
                if (index == 0) {
                    showForm(new form_1());
                    System.out.println("0");
                } else if (index == 1) {
                    showForm(new form_2());
                     System.out.println("1");
                } else if (index == 2) {
                    showForm(new form_3());
                    System.out.println("2");
                } else if (index == 3) {
                    showForm(new form_4());
                    System.out.println("3");
                }else {
//                    showForm(new form_2());
                    System.out.println("4");
                }
            }
        };
        menu1.initMenu(event);
        showForm(new form_1());
    }

    private void showForm(Component com) {
        contenair.removeAll();
        contenair.add(com);
        contenair.revalidate();
        contenair.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        roundPanel1 = new components.controls.RoundPanel();
        contenair = new javax.swing.JPanel();
        add = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table_Med = new components.Table.Table();
        UpdateMed = new javax.swing.JButton();
        delete_Med = new javax.swing.JButton();
        AddPat = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        Table_Pat = new components.Table.Table();
        UpdatePatbtn = new javax.swing.JButton();
        DeletePat = new javax.swing.JButton();
        AddVisite = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        TableVisiter = new components.Table.Table();
        UpdateVisite = new javax.swing.JButton();
        DeleteVisite = new javax.swing.JButton();
        searchPat = new components.controls_2.TextField();
        header1 = new components.component.Header();
        menu1 = new components.component.Menu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        roundPanel1.setBackground(new java.awt.Color(0, 0, 0));
        roundPanel1.setPreferredSize(new java.awt.Dimension(1371, 730));

        contenair.setLayout(new java.awt.BorderLayout());

        add.setText("Add");
        add.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addActionPerformed(evt);
            }
        });
        contenair.add(add, java.awt.BorderLayout.CENTER);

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

        contenair.add(jScrollPane1, java.awt.BorderLayout.PAGE_START);

        UpdateMed.setText("Update");
        UpdateMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateMedActionPerformed(evt);
            }
        });
        contenair.add(UpdateMed, java.awt.BorderLayout.PAGE_END);

        delete_Med.setText("Delete");
        delete_Med.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete_MedActionPerformed(evt);
            }
        });
        contenair.add(delete_Med, java.awt.BorderLayout.LINE_END);

        AddPat.setText("AddPat");
        AddPat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddPatActionPerformed(evt);
            }
        });
        contenair.add(AddPat, java.awt.BorderLayout.LINE_START);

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
        Table_Pat.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table_PatMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                Table_PatMouseReleased(evt);
            }
        });
        jScrollPane2.setViewportView(Table_Pat);

        contenair.add(jScrollPane2, java.awt.BorderLayout.CENTER);

        UpdatePatbtn.setText("UpdatePat");
        UpdatePatbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdatePatbtnActionPerformed(evt);
            }
        });
        contenair.add(UpdatePatbtn, java.awt.BorderLayout.CENTER);

        DeletePat.setText("DeletePat");
        DeletePat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeletePatActionPerformed(evt);
            }
        });
        contenair.add(DeletePat, java.awt.BorderLayout.CENTER);

        AddVisite.setText("AddVisite");
        AddVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddVisiteActionPerformed(evt);
            }
        });
        contenair.add(AddVisite, java.awt.BorderLayout.CENTER);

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

        contenair.add(jScrollPane3, java.awt.BorderLayout.CENTER);

        UpdateVisite.setText("UpdateVisite");
        UpdateVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateVisiteActionPerformed(evt);
            }
        });
        contenair.add(UpdateVisite, java.awt.BorderLayout.CENTER);

        DeleteVisite.setText("DeletePat");
        DeleteVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                DeleteVisiteActionPerformed(evt);
            }
        });
        contenair.add(DeleteVisite, java.awt.BorderLayout.CENTER);

        searchPat.setLabelText("Recherche");
        searchPat.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                searchPatKeyReleased(evt);
            }
        });
        contenair.add(searchPat, java.awt.BorderLayout.CENTER);

        javax.swing.GroupLayout roundPanel1Layout = new javax.swing.GroupLayout(roundPanel1);
        roundPanel1.setLayout(roundPanel1Layout);
        roundPanel1Layout.setHorizontalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(menu1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(contenair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(header1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        roundPanel1Layout.setVerticalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel1Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(header1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(menu1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(contenair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(roundPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1377, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(roundPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 748, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

//  *********  RECUPERATION MEDECINS *********
    public void ControlsButton() {
        UpdateMed.setEnabled(false);
        delete_Med.setEnabled(false);
    }
//  *********  ENDING MEDECINS *********

//  *********  RECUPERATION MEDECINS *********
    public void Recuperation() {
        try {
            int row = Table_Med.getSelectedRow();
            if (row != -1) { // Vérifier si une ligne est sélectionnée
                page.dataProject = (Table_Med.getModel().getValueAt(row, 0).toString());
                // Reste du code de récupération des données
                String request = "SELECT * FROM medecins WHERE codemed='" + dataProject + "' ";
                prepare = connex.prepareStatement(request);
                resul = prepare.executeQuery();

                if (resul.next()) {
                    String R1 = resul.getString("codemed");
                    System.out.println(R1);
                    String R2 = resul.getString("nom_med");
                    System.out.println(R2);
                    String R3 = resul.getString("prenom_med");
                    System.out.println(R3);
                    String R4 = resul.getString("grade_med");
                    System.out.println(R4);
                }
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
//  *********  ENDING MEDECINS *********

//  *********  RECUPERATION MEDECINS *********
    public String GetTableResult() {
        return dataProject;
    }
//  *********  ENDING MEDECINS *********

//  *********  RECUPERATION PATIENTS *********
    public void RecuperationPat() {
        try {
            int row = Table_Pat.getSelectedRow();
            if (row != -1) { // Vérifier si une ligne est sélectionnée
                page.dataProjectPat = (Table_Pat.getModel().getValueAt(row, 0).toString());
                // Reste du code de récupération des données
                String request = "SELECT * FROM patients WHERE codepat='" + dataProjectPat + "' ";
                prepare = connex.prepareStatement(request);
                resul = prepare.executeQuery();

                if (resul.next()) {
                    String R1 = resul.getString("codepat");
                    System.out.println(R1);
                    String R2 = resul.getString("nom_pat");
                    System.out.println(R2);
                    String R3 = resul.getString("prenom_pat");
                    System.out.println(R3);
                    String R4 = resul.getString("sexe_pat");
                    System.out.println(R4);
                    String R5 = resul.getString("adresse_pat");
                    System.out.println(R5);
                }
            }

        } catch (SQLException e) {
            System.out.println(e);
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

//  *********  RECUPERATION VISITERS *********
    public void RecuperatioVisiters() {
        try {
            int row = TableVisiter.getSelectedRow();
            if (row != -1) { // Vérifier si une ligne est sélectionnée
                page.dataProjectVisite = (TableVisiter.getModel().getValueAt(row, 0).toString());
                page.dataProjectVisite_2 = (TableVisiter.getModel().getValueAt(row, 1).toString());
                page.dataProjectVisite_3 = (TableVisiter.getModel().getValueAt(row, 2).toString());
                // Reste du code de récupération des données
                String request = "SELECT * FROM visiters WHERE codemed='" + dataProjectVisite + "' AND codepat='" + dataProjectVisite_2 + "' AND date_visite='" + dataProjectVisite_3 + "' ";
//                String request2 = "SELECT * FROM visiters WHERE  date_visite='" + dataProjectVisite_3 + "' ";
                prepare = connex.prepareStatement(request);
//                prepare = connex.prepareStatement(request2);
                resul = prepare.executeQuery();

                if (resul.next()) {
                    String R1 = resul.getString("codemed");
                    System.out.println(R1);
                    String R2 = resul.getString("codepat");
                    System.out.println(R2);
                    String R3 = resul.getString("date_visite");
                    System.out.println(R3);
                }
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
//  *********  ENDING VISITERS *********

//  *********  RECUPERATION VISITERS *********
    public String GetTableResultVisite() {
        return dataProjectVisite;
    }
//  *********  ENDING VISITERS *********

//  *********  RECUPERATION VISITERS 2 *********
    public String GetTableResultVisite_2() {
        return dataProjectVisite_2;
    }
//  *********  ENDING VISITERS *********

//  *********  RECUPERATION VISITERS 2 *********
    public String GetTableResultVisite_3() {
        return dataProjectVisite_3;
    }
//  *********  ENDING VISITERS *********

//  *********  RECUPERATION MEDECINS *********
    public void ControlsButtonVisite() {
        UpdateVisite.setEnabled(false);
        DeleteVisite.setEnabled(false);
    }
//  *********  ENDING MEDECINS *********

//  *********  ADD MEDECINS *********
    private void addActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addActionPerformed
        add addModal = new add();
        addModal.setVisible(true);
        addModal.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (addModal.isInstant()) {
                    DisplayMed();
                }
            }
        });
    }//GEN-LAST:event_addActionPerformed
//  *********  ENDING MEDECINS *********

//  *********  CLICK TABLE MEDECINS *********
    private void Table_MedMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_MedMouseClicked
        Recuperation();
    }//GEN-LAST:event_Table_MedMouseClicked
//  *********  ENDING MEDECINS *********

//  *********  TSY IZY TOY MEDECINS *********
    private void Table_MedKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_Table_MedKeyReleased
        UpdateMed.setEnabled(true);
    }//GEN-LAST:event_Table_MedKeyReleased
//  *********  ENDING MEDECINS *********

//  *********  BUTTON ACTIVE MEDECINS *********
    private void Table_MedMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_MedMouseReleased
        UpdateMed.setEnabled(true);
        delete_Med.setEnabled(true);
    }//GEN-LAST:event_Table_MedMouseReleased
//  *********  ENDING MEDECINS *********

//  *********  UPDATE MEDECINS *********
    private void UpdateMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateMedActionPerformed
        update Update_Med = new update();
        Update_Med.setVisible(true);
        Update_Med.addWindowListener(new java.awt.event.WindowAdapter() {
            @Override
            public void windowClosed(java.awt.event.WindowEvent e) {
                if (Update_Med.isInstant()) {
                    DisplayMed();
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
                    DisplayMed();
                    ControlsButton();
                }
            }
        });
    }//GEN-LAST:event_delete_MedActionPerformed
//  *********  ENDING MEDECINS *********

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
//  *********  ENDING MEDECINS *********

//  *********  CLICK TABLE PATIENTS *********
    private void Table_PatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_PatMouseClicked
        RecuperationPat();
    }//GEN-LAST:event_Table_PatMouseClicked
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

//  *********  ACT PATIENTS *********
    private void Table_PatMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table_PatMouseReleased
        UpdatePatbtn.setEnabled(true);
        DeletePat.setEnabled(true);
    }//GEN-LAST:event_Table_PatMouseReleased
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

//  *********  CLICK TABLE VISITE *********
    private void TableVisiterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableVisiterMouseClicked
        RecuperatioVisiters();
    }//GEN-LAST:event_TableVisiterMouseClicked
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

//  *********  CLICK VISITE *********
    private void TableVisiterMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TableVisiterMouseReleased
        UpdateVisite.setEnabled(true);
        DeleteVisite.setEnabled(true);
    }//GEN-LAST:event_TableVisiterMouseReleased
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

//  *********  SEARCH PATIENTS *********
    private void searchPatKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchPatKeyReleased
        try {
            String search = searchPat.getText().trim().toLowerCase();
            System.out.println(search);
            String request = "SELECT codepat AS \"CODE\", nom_pat AS \"NOM\", prenom_pat AS \"PRENOM\", sexe_pat AS \"SEX\", adresse_pat AS \"ADRESSE\" "
                    + "FROM patients "
                    + "WHERE CAST(codepat AS VARCHAR) LIKE ? OR LOWER(nom_pat) LIKE ?";
            prepare = connex.prepareStatement(request);
            prepare.setString(1, "%" + search + "%");
            prepare.setString(2, "%" + search + "%");
            resul = prepare.executeQuery();
            Table_Pat.setModel(DbUtils.resultSetToTableModel(resul));
        } catch (SQLException ex) {
            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_searchPatKeyReleased
//  *********  ENDING PATIENTS *********

//  *********  DISPLAY MEDECINS *********
    public final void DisplayMed() {
        try {
            String request = "SELECT codemed AS \"CODE\",nom_med AS \"NOM\",prenom_med AS \"PRENOM\",grade_med AS \"GRADE\" FROM medecins ORDER BY codemed ASC";
            prepare = connex.prepareStatement(request);
            resul = prepare.executeQuery();
            Table_Med.setModel(DbUtils.resultSetToTableModel(resul));
        } catch (SQLException ex) {
            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
//  *********  ENDING MEDECINS *********

//  *********  DISPLAY PATIENTS *********
    public final void DisplayPat() {
        try {
            String request = "SELECT codepat AS \"CODE\",nom_pat AS \"NOM\",prenom_pat AS \"PRENOM\",sexe_pat AS \"SEX\",adresse_pat AS \"ADRESSE\" FROM patients ORDER BY codepat ASC";
            prepare = connex.prepareStatement(request);
            resul = prepare.executeQuery();
            Table_Pat.setModel(DbUtils.resultSetToTableModel(resul));
        } catch (SQLException ex) {
            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
//  *********  ENDING MEDECINS *********

//  *********  DISPLAY VISITERS *********
    public final void DisplayVisite() {
        try {
            String request = "SELECT codemed AS \"CODE MEDECINS\",codepat AS \"CODE PATIENTS\",date_visite AS \"DATE DE VISITE\" FROM visiters ORDER BY codevis ASC";
            prepare = connex.prepareStatement(request);
            resul = prepare.executeQuery();
            TableVisiter.setModel(DbUtils.resultSetToTableModel(resul));
        } catch (SQLException ex) {
            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
//  *********  ENDING VISITERS *********

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new page().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton AddPat;
    private javax.swing.JButton AddVisite;
    private javax.swing.JButton DeletePat;
    private javax.swing.JButton DeleteVisite;
    private components.Table.Table TableVisiter;
    private components.Table.Table Table_Med;
    private components.Table.Table Table_Pat;
    private javax.swing.JButton UpdateMed;
    private javax.swing.JButton UpdatePatbtn;
    private javax.swing.JButton UpdateVisite;
    private javax.swing.JButton add;
    private javax.swing.JPanel contenair;
    private javax.swing.JButton delete_Med;
    private components.component.Header header1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private components.component.Menu menu1;
    private components.controls.RoundPanel roundPanel1;
    private components.controls_2.TextField searchPat;
    // End of variables declaration//GEN-END:variables
}
