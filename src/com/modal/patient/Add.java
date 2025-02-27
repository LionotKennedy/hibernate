package com.modal.patient;

import com.centremedical.dao.PatientDAO;
import com.centremedical.model.Patient;
import com.centremedical.util.HibernateUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class Add extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    public String sex;

    static boolean instant;

    public Add() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        con = connexionDB.connexion.connex;
        instant = false;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        GroupRadioSex = new javax.swing.ButtonGroup();
        contenairePat = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        nom_Pat = new components.controls_2.TextField();
        prenom_Pat = new components.controls_2.TextField();
        adress_Pat = new components.controls_2.TextField();
        home_Radio = new components.radio.RadioButtonCustom();
        femme_radio = new components.radio.RadioButtonCustom();
        annuler_Patbtn = new components.controls.ButtonOutLine();
        add_Patbtn = new components.controls.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Ajout patient");

        nom_Pat.setLabelText("Nom");
        nom_Pat.setLineColor(new java.awt.Color(153, 0, 153));

        prenom_Pat.setLabelText("Prénom");
        prenom_Pat.setLineColor(new java.awt.Color(153, 0, 153));

        adress_Pat.setLabelText("Adresse");
        adress_Pat.setLineColor(new java.awt.Color(153, 0, 153));

        home_Radio.setBackground(new java.awt.Color(153, 0, 153));
        GroupRadioSex.add(home_Radio);
        home_Radio.setText("Masculin");
        home_Radio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                home_RadioActionPerformed(evt);
            }
        });

        femme_radio.setBackground(new java.awt.Color(153, 0, 153));
        GroupRadioSex.add(femme_radio);
        femme_radio.setText("Féminin");
        femme_radio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                femme_radioActionPerformed(evt);
            }
        });

        annuler_Patbtn.setBackground(new java.awt.Color(153, 0, 153));
        annuler_Patbtn.setText("Annuler");
        annuler_Patbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                annuler_PatbtnActionPerformed(evt);
            }
        });

        add_Patbtn.setBackground(new java.awt.Color(153, 0, 153));
        add_Patbtn.setForeground(new java.awt.Color(255, 255, 255));
        add_Patbtn.setText("Enregistrer");
        add_Patbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                add_PatbtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout contenairePatLayout = new javax.swing.GroupLayout(contenairePat);
        contenairePat.setLayout(contenairePatLayout);
        contenairePatLayout.setHorizontalGroup(
            contenairePatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(contenairePatLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(contenairePatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(prenom_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(adress_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nom_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(contenairePatLayout.createSequentialGroup()
                        .addGap(11, 11, 11)
                        .addComponent(home_Radio, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
                        .addComponent(femme_radio, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, contenairePatLayout.createSequentialGroup()
                        .addComponent(annuler_Patbtn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(add_Patbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 149, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        contenairePatLayout.setVerticalGroup(
            contenairePatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contenairePatLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(nom_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(prenom_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(adress_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(contenairePatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(home_Radio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(femme_radio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 87, Short.MAX_VALUE)
                .addGroup(contenairePatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(annuler_Patbtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(add_Patbtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(contenairePat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(contenairePat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

//  *********  ACT PATIENTS *********
    public boolean isInstant() {
        return instant;
    }
//  *********  ENDING ACT *********

//  *********  CANCEL PATIENTS *********
    private void annuler_PatbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_annuler_PatbtnActionPerformed
        instant = true;
        this.dispose();
    }//GEN-LAST:event_annuler_PatbtnActionPerformed
//  *********  ENDING PATIENT *********

    private void home_RadioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_home_RadioActionPerformed
        sex = "Masculin";
    }//GEN-LAST:event_home_RadioActionPerformed

    private void femme_radioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_femme_radioActionPerformed
        sex = "Féminin";
    }//GEN-LAST:event_femme_radioActionPerformed

//  *********  COMF PATIENTS *********
    private void add_PatbtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_add_PatbtnActionPerformed

        String nom = nom_Pat.getText();
        String prenom = prenom_Pat.getText();
        String grade = adress_Pat.getText();

        if (nom.isEmpty()) {
            nom_Pat.setHelperText("Veuillez remplir le champ nom.");
            nom_Pat.grabFocus();
//             email.setBackground(Color.PINK);
        } else if (prenom.isEmpty()) {
            prenom_Pat.setHelperText("Veuillez remplir le champ prénom.");
            prenom_Pat.grabFocus();
        } else if (grade.isEmpty()) {
            adress_Pat.setHelperText("Veuillez remplir le champ adresse.");
            adress_Pat.grabFocus();
        } else {
            Patient pat = new Patient();
            pat.setNom(nom_Pat.getText());
            pat.setPrenom(prenom_Pat.getText());
            pat.setSexe(sex);
            pat.setAdresse(adress_Pat.getText());
            PatientDAO controller = new PatientDAO(HibernateUtil.getSessionFactory());
            controller.save(pat);
            this.hide();
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Patient ont été ajouté avec succès.",
                    "Success",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            instant = true;
            this.dispose();
        }
    }//GEN-LAST:event_add_PatbtnActionPerformed
//  *********  ENDING PATIENT *********

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new Add().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup GroupRadioSex;
    private components.controls.Button add_Patbtn;
    private components.controls_2.TextField adress_Pat;
    private components.controls.ButtonOutLine annuler_Patbtn;
    private javax.swing.JPanel contenairePat;
    private components.radio.RadioButtonCustom femme_radio;
    private components.radio.RadioButtonCustom home_Radio;
    private javax.swing.JLabel jLabel1;
    private components.controls_2.TextField nom_Pat;
    private components.controls_2.TextField prenom_Pat;
    // End of variables declaration//GEN-END:variables

//        try {
////            System.out.println(nom_Pat.getText());
////            System.out.println(prenom_Pat.getText());
////            System.out.println(adress_Pat.getText());
////            System.out.println(sex);
//
//            String request = "INSERT INTO patients (nom_pat,prenom_pat,sexe_pat,adresse_pat) VALUES (?,?,?,?)";
//
//            prepare = con.prepareStatement(request/*,Statement.RETURN_GENERATED_KEYS*/);
//            prepare.setString(1, nom_Pat.getText());
//            prepare.setString(2, prenom_Pat.getText());
//            prepare.setString(3, sex);
//            prepare.setString(4, adress_Pat.getText());
//            prepare.execute();
//            instant = true;
//            this.dispose();;
//        } catch (SQLException ex) {
//            Logger.getLogger(Add.class.getName()).log(Level.SEVERE, null, ex);
//        }
}
