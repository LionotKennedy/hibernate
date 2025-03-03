package com.modal.visite;

import com.centremedical.dao.VisiterDAO;
import com.centremedical.model.Visiter;
import com.centremedical.util.HibernateUtil;
import components.Form.form_4;
import components.message.deletesuccess;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.interpolation.SplineInterpolator;
//import pages.page;

public final class DeleteVisite extends javax.swing.JFrame {

    deletesuccess delete = new deletesuccess();

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static String recuprer;
    private VisiterDAO visiterDAO;

    static boolean instant;

    public DeleteVisite() {
        initComponents();

        this.visiterDAO = new VisiterDAO(HibernateUtil.getSessionFactory()); // Initialiser ici
        RecuperationData();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        loadMedecinData();
        instant = false;
    }

    public void RecuperationData() {
        form_4 information = new form_4();
        recuprer = information.GetTableResultVisite();
        System.out.println(recuprer);
    }

    private void loadMedecinData() {
        try {
            Long id = Long.parseLong(recuprer); // Convertir en Long
            Visiter visite = visiterDAO.getById(id);
            if (visite != null) {
                dataSuppr.setText(String.valueOf(visite.getId())); // Correction ici
            } else {
                JOptionPane.showMessageDialog(this, "Visiter introuvable", "Erreur", JOptionPane.ERROR_MESSAGE);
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
        annulerSup = new components.controls.ButtonOutLine();
        Comf = new components.controls.ButtonOutLine();
        jLabel1 = new javax.swing.JLabel();
        dataSuppr = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        contenair.setShadowOpacity(1.0F);
        contenair.setShadowSize(3);
        contenair.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        annulerSup.setBackground(new java.awt.Color(102, 102, 102));
        annulerSup.setText("Cancel");
        annulerSup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                annulerSupActionPerformed(evt);
            }
        });
        contenair.add(annulerSup, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, 190, -1));

        Comf.setBackground(new java.awt.Color(204, 0, 0));
        Comf.setForeground(new java.awt.Color(204, 0, 0));
        Comf.setText("OK");
        Comf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComfActionPerformed(evt);
            }
        });
        contenair.add(Comf, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 220, 180, -1));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText(" Êtes-vous sûr de vouloir supprimer le ? :");
        contenair.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, -1, 36));

        dataSuppr.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        contenair.add(dataSuppr, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 150, 40, 36));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Suppression visite");
        contenair.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 110, 300, -1));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/close.jpg"))); // NOI18N
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });
        contenair.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 28, 28));

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/1.gif"))); // NOI18N
        contenair.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 40, 50, 50));

        getContentPane().add(contenair, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 420, 280));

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
            Visiter visite = visiterDAO.getById(id);
            if (visite != null) {
                // medecin.setNom(txtNom.getText());
                visite.setId(Long.parseLong(dataSuppr.getText())); // Correction ici
                visiterDAO.delete(visite);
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
            new DeleteVisite().setVisible(true);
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
//            form_4 information = new form_4();
//            information.ControlsButtonVisite();
//            String recuprer = information.GetTableResultVisite();
//            String recuprer_2 = information.GetTableResultVisite_2();
//            String recuprer_3 = information.GetTableResultVisite_3();
//            System.out.println("Coucou 1: " + recuprer);
//            System.out.println("Coucou 2: " + recuprer_2);
//            System.out.println("Coucou 3: " + recuprer_3);
////            String request = "SELECT * FROM visiters WHERE codemed ='" + recuprer + "' AND codepat ='" + recuprer_2 + "' AND date_visite ='" + recuprer_3 + "' ";
//            String request = "SELECT codevis,codemed,codepat,date_visite FROM visiters WHERE codemed ='" + recuprer + "' AND codepat ='" + recuprer_2 + "' AND date_visite ='" + recuprer_3 + "' ";
//            prepare = con.prepareStatement(request);
//            resul = prepare.executeQuery();
//            if (resul.next()) {
//                String A1 = resul.getString("codemed");
//                System.out.println("Salut 1 : " + A1);
//                String A2 = resul.getString("codepat");
//                System.out.println("Salut 2 : " + A2);
//                String A3 = resul.getString("date_visite");
//                System.out.println("Salut 3 : " + A3);
//                String A4 = resul.getString("codevis");
//                System.out.println("Salut 4 : " + A4);
//                dataSuppr.setText(A4);
//            }
//
//        } catch (SQLException ex) {
//            Logger.getLogger(DeleteVisite.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
    //        String A1 = dataSuppr.getText();
//        System.out.println(A1);
//        if (A1.length() != 0) {
//            try {
//                String request = "DELETE FROM visiters WHERE codevis = '" + A1 + "'";
//                prepare = con.prepareStatement(request);
//                prepare.execute();
//                this.hide();
//                instant = true;
//                this.dispose();
//            } catch (SQLException ex) {
//                java.util.logging.Logger.getLogger(DeleteVisite.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
//            }
//        }
}
