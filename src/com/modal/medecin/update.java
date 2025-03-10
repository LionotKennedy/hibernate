package com.modal.medecin;

import com.centremedical.dao.MedecinDAO;
import com.centremedical.model.Medecin;
import com.centremedical.util.HibernateUtil;
import components.Form.form_2;
import components.message.updatesuccess;
import java.awt.Color;
import javax.swing.JFrame;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.interpolation.SplineInterpolator;
//import pages.page;

public final class update extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static boolean instant;
    updatesuccess update = new updatesuccess();

    static String recuprer;
    private MedecinDAO medecinDAO;

    public update() {
        initComponents();
        this.medecinDAO = new MedecinDAO(HibernateUtil.getSessionFactory()); // Initialiser ici
        RecuperationData();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loadMedecinData();
        code_Med.setVisible(false);
        instant = false;

    }

    public void RecuperationData() {
        form_2 information = new form_2();
        recuprer = information.GetTableResult();
        System.out.println(recuprer);
    }

    private void loadMedecinData() {
        try {
            Long id = Long.parseLong(recuprer); // Convertir en Long
            Medecin medecin = medecinDAO.getById(id);
            if (medecin != null) {
                nom_Med.setText(medecin.getNom());
                prenom_Med.setText(medecin.getPrenom());
                grade_Med.setText(medecin.getGrade());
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

        contenair = new components.panel.PanelShadow();
        jLabel1 = new javax.swing.JLabel();
        code_Med = new components.controls_2.TextField();
        nom_Med = new components.controls_2.TextField();
        prenom_Med = new components.controls_2.TextField();
        grade_Med = new components.controls_2.TextField();
        UpdateMed = new components.controls.Button();
        annuleMed = new components.controls.ButtonOutLine();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        contenair.setShadowOpacity(1.0F);
        contenair.setShadowSize(3);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Mise à jour medecin");

        code_Med.setLabelText("Code");
        code_Med.setLineColor(new java.awt.Color(153, 0, 153));
        code_Med.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                code_MedActionPerformed(evt);
            }
        });

        nom_Med.setLabelText("Nom");
        nom_Med.setLineColor(new java.awt.Color(153, 0, 153));
        nom_Med.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                nom_MedActionPerformed(evt);
            }
        });

        prenom_Med.setLabelText("Prénom");
        prenom_Med.setLineColor(new java.awt.Color(153, 0, 153));

        grade_Med.setLabelText("Grade");
        grade_Med.setLineColor(new java.awt.Color(153, 0, 153));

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

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/close.jpg"))); // NOI18N
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout contenairLayout = new javax.swing.GroupLayout(contenair);
        contenair.setLayout(contenairLayout);
        contenairLayout.setHorizontalGroup(
            contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contenairLayout.createSequentialGroup()
                .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(contenairLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(contenairLayout.createSequentialGroup()
                        .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(contenairLayout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addComponent(code_Med, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(contenairLayout.createSequentialGroup()
                                .addGap(14, 14, 14)
                                .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(contenairLayout.createSequentialGroup()
                                        .addComponent(annuleMed, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(30, 30, 30)
                                        .addComponent(UpdateMed, javax.swing.GroupLayout.PREFERRED_SIZE, 147, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(prenom_Med, javax.swing.GroupLayout.DEFAULT_SIZE, 328, Short.MAX_VALUE)
                                        .addComponent(grade_Med, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(nom_Med, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                        .addGap(0, 10, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(contenairLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        contenairLayout.setVerticalGroup(
            contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contenairLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(code_Med, javax.swing.GroupLayout.PREFERRED_SIZE, 13, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nom_Med, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(prenom_Med, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(grade_Med, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 92, Short.MAX_VALUE)
                .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(annuleMed, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UpdateMed, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(46, 46, 46))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contenair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contenair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public boolean isInstant() {
        return instant;
    }

    private void nom_MedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nom_MedActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nom_MedActionPerformed

    private void UpdateMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateMedActionPerformed

        String nom = nom_Med.getText();
        String prenom = prenom_Med.getText();
        String grade = grade_Med.getText();

        if (nom.isEmpty()) {
            nom_Med.setHelperText("Veuillez remplir le champ nom.");
            nom_Med.grabFocus();
            nom_Med.setLineColor(Color.red);
        } else if (prenom.isEmpty()) {
            prenom_Med.setHelperText("Veuillez remplir le champ prénom.");
            prenom_Med.grabFocus();
            prenom_Med.setLineColor(Color.red);
        } else if (grade.isEmpty()) {
            grade_Med.setHelperText("Veuillez remplir le champ grade.");
            grade_Med.grabFocus();
            grade_Med.setLineColor(Color.red);
        } else {

            Long id = Long.parseLong(recuprer); // Convertir en Long
            Medecin medecin = medecinDAO.getById(id);
            if (medecin != null) {
                medecin.setNom(nom_Med.getText());
                medecin.setPrenom(prenom_Med.getText());
                medecin.setGrade(grade_Med.getText());
                medecinDAO.update(medecin);
                this.hide();
//                JOptionPane.showMessageDialog(this, "Mise à jour réussie !");
//                javax.swing.JOptionPane.showMessageDialog(this,
//                        "Mise à jour réussie !.",
//                        "Success",
//                        javax.swing.JOptionPane.INFORMATION_MESSAGE);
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

    private void code_MedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_code_MedActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_code_MedActionPerformed

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        instant = true;
        this.dispose();
    }//GEN-LAST:event_jLabel2MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new update().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private components.controls.Button UpdateMed;
    private components.controls.ButtonOutLine annuleMed;
    private components.controls_2.TextField code_Med;
    private components.panel.PanelShadow contenair;
    private components.controls_2.TextField grade_Med;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private components.controls_2.TextField nom_Med;
    private components.controls_2.TextField prenom_Med;
    // End of variables declaration//GEN-END:variables

//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        con = connexionDB.connexion.connex;
////        RecuperationData();
    //    public void RecuperationData() {
//        try {
//            form_2 information = new form_2();
//            information.Recuperation();
//            String recuprer = information.GetTableResult();
//            String request = "SELECT * FROM medecins WHERE codemed ='" + recuprer + "' ";
//            prepare = con.prepareStatement(request);
//            resul = prepare.executeQuery();
//            if (resul.next()) {
//                String A1 = resul.getString("codemed");
//                code_Med.setText(A1);
//
//                String A2 = resul.getString("nom_med");
//                nom_Med.setText(A2);
//                System.out.println(A2);
//
//                String A3 = resul.getString("prenom_med");
//                prenom_Med.setText(A3);
//                System.out.println(A3);
//
//                String A4 = resul.getString("grade_med");
//                grade_Med.setText(A4);
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(update.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//            String A1 = code_Med.getText();
//            String A2 = nom_Med.getText();
//            String A3 = prenom_Med.getText();
//            String A4 = grade_Med.getText();
//            System.out.println(A1);
//            System.out.println(A2);
//            System.out.println(A3);
//            System.out.println(A4);
//
//            String requete = "UPDATE medecins SET nom_med='" + A2 + "', prenom_med='" + A3 + "', grade_med='" + A4 + "' WHERE codemed='" + A1 + "' ";
//            prepare = con.prepareStatement(requete);
//            prepare.execute();
}
