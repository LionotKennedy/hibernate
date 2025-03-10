package com.modal.medecin;

import com.centremedical.dao.MedecinDAO;
import com.centremedical.model.Medecin;
import com.centremedical.util.HibernateUtil;
import components.message.addsuccess;
import java.awt.Color;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFrame;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.interpolation.SplineInterpolator;

public class add extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static boolean instant;
    addsuccess ajouter = new addsuccess();

    public add() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        con = connexionDB.connexion.connex;
        instant = false;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        container = new components.panel.PanelShadow();
        jLabel1 = new javax.swing.JLabel();
        nom_Med = new components.controls_2.TextField();
        prenom_Med = new components.controls_2.TextField();
        grade_Med = new components.controls_2.TextField();
        AddMed = new components.controls.Button();
        annuleMed = new components.controls.ButtonOutLine();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        container.setShadowOpacity(1.0F);
        container.setShadowSize(3);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Ajout medecin");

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

        AddMed.setBackground(new java.awt.Color(153, 0, 153));
        AddMed.setForeground(new java.awt.Color(255, 255, 255));
        AddMed.setText("Enregistrer");
        AddMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AddMedActionPerformed(evt);
            }
        });

        annuleMed.setBackground(new java.awt.Color(153, 0, 153));
        annuleMed.setText("Annuler");
        annuleMed.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                annuleMedActionPerformed(evt);
            }
        });

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/close.jpg"))); // NOI18N
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout containerLayout = new javax.swing.GroupLayout(container);
        container.setLayout(containerLayout);
        containerLayout.setHorizontalGroup(
            containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, containerLayout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addGroup(containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(grade_Med, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(prenom_Med, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(nom_Med, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(containerLayout.createSequentialGroup()
                        .addComponent(annuleMed, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(AddMed, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(14, 14, 14))
            .addGroup(containerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        containerLayout.setVerticalGroup(
            containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(containerLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(nom_Med, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(prenom_Med, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(grade_Med, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
                .addGroup(containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AddMed, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(annuleMed, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(62, 62, 62))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(container, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(container, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

//  *********  ACT MEDECINS *********
    public boolean isInstant() {
        return instant;
    }
//  *********  ENDING ACT *********


    private void nom_MedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_nom_MedActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_nom_MedActionPerformed

//  *********  COMF MEDECINS *********
    private void AddMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AddMedActionPerformed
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
            Medecin med = new Medecin();
            med.setNom(nom_Med.getText());
            med.setPrenom(prenom_Med.getText());
            med.setGrade(grade_Med.getText());
            MedecinDAO controller = new MedecinDAO(HibernateUtil.getSessionFactory());
            controller.save(med);
            this.hide();
//            javax.swing.JOptionPane.showMessageDialog(this,
//                    "Medecin ont été ajouté avec succès.",
//                    "Success",
//                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
//            instant = true;
//            this.dispose();
            ajouter.setVisible(true);
            Animator animator = new Animator(4000); // Durée de l'animation (500ms)
            animator.setInterpolator(new SplineInterpolator(1f, 0f, 1f, 1f)); // Courbe d'interpolation
            animator.addTarget(new TimingTargetAdapter() {
                @Override
                public void timingEvent(float fraction) {
                    // Ici, vous pouvez mettre à jour les propriétés de votre fenêtre
                    // en fonction de l'avancement de l'animation, par exemple :
                    ajouter.setOpacity(1 - fraction); // Diminuer l'opacité de la fenêtre
                }

                @Override
                public void end() {
                    // Fermer la fenêtre après la fin de l'animation
                    ajouter.dispose();
                }
            });

            animator.start();
            instant = true;
            this.dispose();
        }
    }//GEN-LAST:event_AddMedActionPerformed
//  *********  ENDING MEDECINS *********

//  *********  CANCEL MEDECINS *********
    private void annuleMedActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_annuleMedActionPerformed
        instant = true;
        this.dispose();
    }//GEN-LAST:event_annuleMedActionPerformed

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        instant = true;
        this.dispose();
    }//GEN-LAST:event_jLabel2MouseClicked
//  *********  ENDING MEDECINS *********

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new add().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private components.controls.Button AddMed;
    private components.controls.ButtonOutLine annuleMed;
    private components.panel.PanelShadow container;
    private components.controls_2.TextField grade_Med;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private components.controls_2.TextField nom_Med;
    private components.controls_2.TextField prenom_Med;
    // End of variables declaration//GEN-END:variables

//            System.out.println(nom_Med.getText());
//            System.out.println(prenom_Med.getText());
//            System.out.println(grade_Med.getText());
//
//            String request = "INSERT INTO medecins (nom_med,prenom_med,grade_med) VALUES (?,?,?)";
//
//            prepare = con.prepareStatement(request/*,Statement.RETURN_GENERATED_KEYS*/);
//            prepare.setString(1, nom_Med.getText());
//            prepare.setString(2, prenom_Med.getText());
//            prepare.setString(3, grade_Med.getText());
//            prepare.execute();
}
