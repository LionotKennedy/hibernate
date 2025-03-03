package com.modal.patient;

import com.centremedical.dao.PatientDAO;
import com.centremedical.model.Patient;
import com.centremedical.util.HibernateUtil;
import components.Form.form_3;
import components.message.deletesuccess;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.interpolation.SplineInterpolator;
//import pages.page;

public final class DeletePat extends javax.swing.JFrame {

    deletesuccess delete = new deletesuccess();

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static boolean instant;

    static String recuprer;
    private PatientDAO patientDAO;

    public DeletePat() {
        initComponents();

        this.patientDAO = new PatientDAO(HibernateUtil.getSessionFactory()); // Initialiser ici
        RecuperationData();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loadMedecinData();
        instant = false;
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
                dataSuppr.setText(String.valueOf(patinet.getCodepat())); // Correction ici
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
        dataSuppr = new javax.swing.JLabel();
        annulerSup = new components.controls.ButtonOutLine();
        Comf = new components.controls.ButtonOutLine();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        contenair.setShadowOpacity(1.0F);
        contenair.setShadowSize(3);
        contenair.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText(" Êtes-vous sûr de vouloir supprimer le ? :");
        contenair.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 130, -1, 36));

        dataSuppr.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        contenair.add(dataSuppr, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 130, 30, 36));

        annulerSup.setBackground(new java.awt.Color(102, 102, 102));
        annulerSup.setText("Cancel");
        annulerSup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                annulerSupActionPerformed(evt);
            }
        });
        contenair.add(annulerSup, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 180, -1));

        Comf.setBackground(new java.awt.Color(204, 0, 0));
        Comf.setForeground(new java.awt.Color(255, 0, 0));
        Comf.setText("OK");
        Comf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComfActionPerformed(evt);
            }
        });
        contenair.add(Comf, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 210, 170, -1));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/close.jpg"))); // NOI18N
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        contenair.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 28, 28));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Suppression patient");
        contenair.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 300, -1));

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/1.gif"))); // NOI18N
        contenair.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 30, 50, 50));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(contenair, javax.swing.GroupLayout.PREFERRED_SIZE, 423, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(contenair, javax.swing.GroupLayout.DEFAULT_SIZE, 281, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public boolean isInstant() {
        return instant;
    }

    private void annulerSupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_annulerSupActionPerformed
        instant = true;
        this.dispose();
    }//GEN-LAST:event_annulerSupActionPerformed

    private void ComfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComfActionPerformed
        try {
            Long id = Long.parseLong(recuprer); // Convertir en Long
            Patient patient = patientDAO.getById(id);
            if (patient != null) {
                // medecin.setNom(txtNom.getText());
                patient.setCodepat(Long.parseLong(dataSuppr.getText())); // Correction ici
                patientDAO.delete(patient);
                this.hide();

                delete.setVisible(true);
                Animator animator = new Animator(4000); // Durée de l'animation (500ms)
                animator.setInterpolator(new SplineInterpolator(1f, 0f, 1f, 1f)); // Courbe d'interpolation
                animator.addTarget(new TimingTargetAdapter() {
                    @Override
                    public void timingEvent(float fraction) {
                        // Ici, vous pouvez mettre à jour les propriétés de votre fenêtre
                        // en fonction de l'avancement de l'animation, par exemple :
                        delete.setOpacity(1 - fraction); // Diminuer l'opacité de la fenêtre
                    }

                    @Override
                    public void end() {
                        // Fermer la fenêtre après la fin de l'animation
                        delete.dispose();
                    }
                });

                animator.start();
                instant = true;
                this.dispose();
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID invalide", "Erreur", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_ComfActionPerformed

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        instant = true;
        this.dispose();
    }//GEN-LAST:event_jLabel2MouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new DeletePat().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private components.controls.ButtonOutLine Comf;
    private components.controls.ButtonOutLine annulerSup;
    private components.panel.PanelShadow contenair;
    private javax.swing.JLabel dataSuppr;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    // End of variables declaration//GEN-END:variables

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
//                dataSuppr.setText(A1);
//
//            }
//        } catch (SQLException ex) {
//            java.util.logging.Logger.getLogger(DeletePat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//        }
//
//    }
    //        String A1 = dataSuppr.getText();
//        System.out.println(A1);
//        if (A1.length() != 0) {
//            try {
//                String request = "DELETE FROM patients WHERE codepat = '" + A1 + "'";
//                prepare = con.prepareStatement(request);
//                prepare.execute();
//                this.hide();
//                instant = true;
//                this.dispose();
//            } catch (SQLException ex) {
//                java.util.logging.Logger.getLogger(DeletePat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//            }
//        }
}
