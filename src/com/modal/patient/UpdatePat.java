package com.modal.patient;

import com.centremedical.dao.PatientDAO;
import com.centremedical.model.Patient;
import com.centremedical.util.HibernateUtil;
import components.Form.form_3;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
//import pages.page;

public final class UpdatePat extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;
    public String sexe_pat;

    static String recuprer;
    private PatientDAO patientDAO;

    static boolean instant;

    public UpdatePat() {
        initComponents();
        this.patientDAO = new PatientDAO(HibernateUtil.getSessionFactory()); // Initialiser ici
        RecuperationData();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loadMedecinData();
        instant = false;
        code_Pat.setVisible(false);
    }

    public void RecuperationData() {
        form_3 information = new form_3();
        recuprer = information.GetTableResultPat();
        System.out.println(recuprer);
    }

    private void loadMedecinData() {
        try {
            Long id = Long.parseLong(recuprer); // Convertir en Long
            Patient patinet = patientDAO.getById(id);
            if (patinet != null) {
                nom_Pat.setText(patinet.getNom());
                prenom_Pat.setText(patinet.getPrenom());
                adress_Pat.setText(patinet.getAdresse());

                System.out.println(patinet.getCodepat());
                System.out.println(patinet.getNom());
                System.out.println(patinet.getPrenom());
                System.out.println(patinet.getSexe());
                System.out.println(patinet.getAdresse());

                String A5 = patinet.getSexe();
                var others = A5;
                if ("Masculin".equals(others)) {
//                    System.out.println('2' + others);
                    mascu_Pat.setSelected(true);
                } else if ("Féminin".equals(others)) {
//                    System.out.println('3' + others);
                    femin_Pat.setSelected(true);
                }

            } else {
                JOptionPane.showMessageDialog(this, "Médecin introuvable", "Erreur", JOptionPane.ERROR_MESSAGE);
                dispose();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID invalide", "Erreur", JOptionPane.ERROR_MESSAGE);
            dispose();
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Group_pat = new javax.swing.ButtonGroup();
        container = new javax.swing.JPanel();
        prenom_Pat = new components.controls_2.TextField();
        adress_Pat = new components.controls_2.TextField();
        UpdateMed = new components.controls.Button();
        annuleMed = new components.controls.ButtonOutLine();
        nom_Pat = new components.controls_2.TextField();
        mascu_Pat = new components.radio.RadioButtonCustom();
        femin_Pat = new components.radio.RadioButtonCustom();
        code_Pat = new components.controls_2.TextField();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        prenom_Pat.setLabelText("Prénom");
        prenom_Pat.setLineColor(new java.awt.Color(153, 0, 153));

        adress_Pat.setLabelText("Adresse");
        adress_Pat.setLineColor(new java.awt.Color(153, 0, 153));

        UpdateMed.setBackground(new java.awt.Color(153, 0, 153));
        UpdateMed.setForeground(new java.awt.Color(255, 255, 255));
        UpdateMed.setText("Enregistrer");
        UpdateMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateMedActionPerformed(evt);
            }
        });

        annuleMed.setBackground(new java.awt.Color(153, 0, 153));
        annuleMed.setText("Annuler");
        annuleMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                annuleMedActionPerformed(evt);
            }
        });

        nom_Pat.setLabelText("Nom");
        nom_Pat.setLineColor(new java.awt.Color(153, 0, 153));

        mascu_Pat.setBackground(new java.awt.Color(153, 0, 153));
        Group_pat.add(mascu_Pat);
        mascu_Pat.setText("Masculin");
        mascu_Pat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mascu_PatActionPerformed(evt);
            }
        });

        femin_Pat.setBackground(new java.awt.Color(153, 0, 153));
        Group_pat.add(femin_Pat);
        femin_Pat.setText("Féminin");
        femin_Pat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                femin_PatActionPerformed(evt);
            }
        });

        code_Pat.setLabelText("Code");
        code_Pat.setLineColor(new java.awt.Color(153, 0, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Mise à jour patient");

        javax.swing.GroupLayout containerLayout = new javax.swing.GroupLayout(container);
        container.setLayout(containerLayout);
        containerLayout.setHorizontalGroup(
            containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, containerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(annuleMed, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(UpdateMed, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(containerLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nom_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(code_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(adress_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(prenom_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, containerLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(mascu_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, 92, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 89, Short.MAX_VALUE)
                .addComponent(femin_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, containerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        containerLayout.setVerticalGroup(
            containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(containerLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(code_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, 18, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(nom_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(prenom_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(adress_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(mascu_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(femin_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 83, Short.MAX_VALUE)
                .addGroup(containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(UpdateMed, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(annuleMed, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(40, 40, 40))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(container, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(container, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public boolean isInstant() {
        return instant;
    }

    private void UpdateMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateMedActionPerformed
        String A1 = nom_Pat.getText();
        String A2 = prenom_Pat.getText();
        String A3 = adress_Pat.getText();
        String A5 = null;

        if (A1.isEmpty()) {
            nom_Pat.setHelperText("Veuillez remplir le champ nom.");
            nom_Pat.grabFocus();
//             email.setBackground(Color.PINK);
        } else if (A2.isEmpty()) {
            prenom_Pat.setHelperText("Veuillez remplir le champ prénom.");
            prenom_Pat.grabFocus();
        } else if (A3.isEmpty()) {
            adress_Pat.setHelperText("Veuillez remplir le champ adresse.");
            adress_Pat.grabFocus();
        } else {
            if (mascu_Pat.isSelected()) {
                A5 = mascu_Pat.getText();
            } else if (femin_Pat.isSelected()) {
                A5 = femin_Pat.getText();
            } else {
                A5 = sexe_pat;
            }
            System.out.println(A1);
            System.out.println(A2);
            System.out.println(A3);
            //            System.out.println(A4);
            System.out.println(A5);
            Long id = Long.parseLong(recuprer); // Convertir en Long
            Patient patient = patientDAO.getById(id);
            if (patient != null) {
                patient.setNom(A1);
                patient.setPrenom(A2);
                patient.setSexe(A5);
                patient.setAdresse(A3);
                patientDAO.update(patient);
                this.hide();
//                JOptionPane.showMessageDialog(this, "Mise à jour réussie !");
                javax.swing.JOptionPane.showMessageDialog(this,
                        "Mise à jour réussie !.",
                        "Success",
                        javax.swing.JOptionPane.INFORMATION_MESSAGE);
                dispose();
            }
            instant = true;
            this.dispose();
        }

    }//GEN-LAST:event_UpdateMedActionPerformed

    private void annuleMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_annuleMedActionPerformed
        instant = true;
        this.dispose();
    }//GEN-LAST:event_annuleMedActionPerformed

    private void mascu_PatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mascu_PatActionPerformed
        sexe_pat = "Masculin";
    }//GEN-LAST:event_mascu_PatActionPerformed

    private void femin_PatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_femin_PatActionPerformed
        sexe_pat = "Féminin";
    }//GEN-LAST:event_femin_PatActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new UpdatePat().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.ButtonGroup Group_pat;
    private components.controls.Button UpdateMed;
    private components.controls_2.TextField adress_Pat;
    private components.controls.ButtonOutLine annuleMed;
    private components.controls_2.TextField code_Pat;
    private javax.swing.JPanel container;
    private components.radio.RadioButtonCustom femin_Pat;
    private javax.swing.JLabel jLabel1;
    private components.radio.RadioButtonCustom mascu_Pat;
    private components.controls_2.TextField nom_Pat;
    private components.controls_2.TextField prenom_Pat;
    // End of variables declaration//GEN-END:variables

    //            String A1 = code_Pat.getText();
//            String A2 = nom_Pat.getText();
//            String A3 = prenom_Pat.getText();
//            String A4 = adress_Pat.getText();
//            String A5 = null;
//
//            if (mascu_Pat.isSelected()) {
//                A5 = mascu_Pat.getText();
//            } else if (femin_Pat.isSelected()) {
//                A5 = femin_Pat.getText();
//            } else {
//                A5 = sexe_pat;
//            }
////            System.out.println(A1);
////            System.out.println(A2);
////            System.out.println(A3);
////            System.out.println(A4);
////            System.out.println(A5);
//
//            String requete = "UPDATE patients SET nom_pat='" + A2 + "', prenom_pat='" + A3 + "', sexe_pat='" + A5 + "', adresse_pat='" + A4 + "' WHERE codepat='" + A1 + "' ";
//            prepare = con.prepareStatement(requete);
//            prepare.execute();
//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        con = connexionDB.connexion.connex;
//        RecuperationData();
//    public void RecuperationData() {
//        try {
//            form_3 information = new form_3();
//            information.ControlsButtonPat();
//            String recuprer = information.GetTableResultPat();
//            String request = "SELECT * FROM patients WHERE codepat ='" + recuprer + "' ";
//            prepare = con.prepareStatement(request);
//            resul = prepare.executeQuery();
//            if (resul.next()) {
//                String A1 = resul.getString("codepat");
//                code_Pat.setText(A1);
//                System.out.println(A1);
//
//                String A2 = resul.getString("nom_pat");
//                nom_Pat.setText(A2);
//                System.out.println(A2);
//
//                String A3 = resul.getString("prenom_pat");
//                prenom_Pat.setText(A3);
//                System.out.println(A3);
//
//                String A4 = resul.getString("adresse_pat");
//                adress_Pat.setText(A4);
//                System.out.println(A4);
//
//                String A5 = resul.getString("sexe_pat");
//                var others = A5;
//                if ("Masculin".equals(others)) {
////                    System.out.println('2' + others);
//                    mascu_Pat.setSelected(true);
//                } else {
////                    System.out.println('3' + others);
//                    femin_Pat.setSelected(true);
//                }
//
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(UpdatePat.class.getName()).log(Level.SEVERE, null, ex);
//        }
//
//    }
}
