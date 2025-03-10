package com.modal.patient;

import com.centremedical.dao.PatientDAO;
import com.centremedical.model.Patient;
import com.centremedical.util.HibernateUtil;
import components.Form.form_3;
import components.message.updatesuccess;
import java.awt.Color;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.interpolation.SplineInterpolator;
//import pages.page;

public final class UpdatePat extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;
    public String sexe_pat;

    static String recuprer;
    private PatientDAO patientDAO;

    static boolean instant;
    updatesuccess update = new updatesuccess();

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
        contenair = new components.panel.PanelShadow();
        annuleMed = new components.controls.ButtonOutLine();
        UpdateMed = new components.controls.Button();
        femin_Pat = new components.radio.RadioButtonCustom();
        mascu_Pat = new components.radio.RadioButtonCustom();
        adress_Pat = new components.controls_2.TextField();
        prenom_Pat = new components.controls_2.TextField();
        nom_Pat = new components.controls_2.TextField();
        code_Pat = new components.controls_2.TextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        contenair.setShadowOpacity(1.0F);
        contenair.setShadowSize(3);
        contenair.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        annuleMed.setBackground(new java.awt.Color(153, 0, 153));
        annuleMed.setText("Annuler");
        annuleMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                annuleMedActionPerformed(evt);
            }
        });
        contenair.add(annuleMed, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 450, 136, -1));

        UpdateMed.setBackground(new java.awt.Color(153, 0, 153));
        UpdateMed.setForeground(new java.awt.Color(255, 255, 255));
        UpdateMed.setText("Enregistrer");
        UpdateMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateMedActionPerformed(evt);
            }
        });
        contenair.add(UpdateMed, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 450, 142, -1));

        femin_Pat.setBackground(new java.awt.Color(153, 0, 153));
        Group_pat.add(femin_Pat);
        femin_Pat.setText("Féminin");
        femin_Pat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                femin_PatActionPerformed(evt);
            }
        });
        contenair.add(femin_Pat, new org.netbeans.lib.awtextra.AbsoluteConstraints(218, 363, 96, -1));

        mascu_Pat.setBackground(new java.awt.Color(153, 0, 153));
        Group_pat.add(mascu_Pat);
        mascu_Pat.setText("Masculin");
        mascu_Pat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                mascu_PatActionPerformed(evt);
            }
        });
        contenair.add(mascu_Pat, new org.netbeans.lib.awtextra.AbsoluteConstraints(33, 363, 92, -1));

        adress_Pat.setLabelText("Adresse");
        adress_Pat.setLineColor(new java.awt.Color(153, 0, 153));
        contenair.add(adress_Pat, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 280, 296, -1));

        prenom_Pat.setLabelText("Prénom");
        prenom_Pat.setLineColor(new java.awt.Color(153, 0, 153));
        contenair.add(prenom_Pat, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 296, -1));

        nom_Pat.setLabelText("Nom");
        nom_Pat.setLineColor(new java.awt.Color(153, 0, 153));
        contenair.add(nom_Pat, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 296, -1));

        code_Pat.setLabelText("Code");
        code_Pat.setLineColor(new java.awt.Color(153, 0, 153));
        contenair.add(code_Pat, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 296, 18));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Mise à jour patient");
        contenair.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(18, 57, 296, 39));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/close.jpg"))); // NOI18N
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        contenair.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 29, 25));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contenair, javax.swing.GroupLayout.DEFAULT_SIZE, 355, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(contenair, javax.swing.GroupLayout.PREFERRED_SIZE, 554, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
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
            nom_Pat.setLineColor(Color.red);
        } else if (A2.isEmpty()) {
            prenom_Pat.setHelperText("Veuillez remplir le champ prénom.");
            prenom_Pat.grabFocus();
            prenom_Pat.setLineColor(Color.red);
        } else if (A3.isEmpty()) {
            adress_Pat.setHelperText("Veuillez remplir le champ adresse.");
            adress_Pat.grabFocus();
            adress_Pat.setLineColor(Color.red);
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
                update.setVisible(true);
                Animator animator = new Animator(4000); // Durée de l'animation (500ms)
                animator.setInterpolator(new SplineInterpolator(1f, 0f, 1f, 1f)); // Courbe d'interpolation
                animator.addTarget(new TimingTargetAdapter() {
                    @Override
                    public void timingEvent(float fraction) {
                        // Ici, vous pouvez mettre à jour les propriétés de votre fenêtre
                        // en fonction de l'avancement de l'animation, par exemple :
                        update.setOpacity(1 - fraction); // Diminuer l'opacité de la fenêtre
                    }

                    @Override
                    public void end() {
                        // Fermer la fenêtre après la fin de l'animation
                        update.dispose();
                    }
                });

                animator.start();
                instant = true;
                this.dispose();
            }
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

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        instant = true;
        this.dispose();
    }//GEN-LAST:event_jLabel2MouseClicked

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
    private components.panel.PanelShadow contenair;
    private components.radio.RadioButtonCustom femin_Pat;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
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
