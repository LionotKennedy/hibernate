package com.modal.patient;

import com.centremedical.dao.PatientDAO;
import com.centremedical.model.Patient;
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

public class Add extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    public String sex;

    static boolean instant;
    addsuccess ajouter = new addsuccess();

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
        contenair = new components.panel.PanelShadow();
        jLabel1 = new javax.swing.JLabel();
        nom_Pat = new components.controls_2.TextField();
        prenom_Pat = new components.controls_2.TextField();
        adress_Pat = new components.controls_2.TextField();
        home_Radio = new components.radio.RadioButtonCustom();
        femme_radio = new components.radio.RadioButtonCustom();
        add_Patbtn = new components.controls.Button();
        annuler_Patbtn = new components.controls.ButtonOutLine();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        contenair.setShadowOpacity(1.0F);
        contenair.setShadowSize(3);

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

        add_Patbtn.setBackground(new java.awt.Color(153, 0, 153));
        add_Patbtn.setForeground(new java.awt.Color(255, 255, 255));
        add_Patbtn.setText("Enregistrer");
        add_Patbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                add_PatbtnActionPerformed(evt);
            }
        });

        annuler_Patbtn.setBackground(new java.awt.Color(153, 0, 153));
        annuler_Patbtn.setText("Annuler");
        annuler_Patbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                annuler_PatbtnActionPerformed(evt);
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, contenairLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(contenairLayout.createSequentialGroup()
                        .addComponent(annuler_Patbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 136, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(add_Patbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 133, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(contenairLayout.createSequentialGroup()
                        .addComponent(home_Radio, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(femme_radio, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(25, 25, 25))
            .addGroup(contenairLayout.createSequentialGroup()
                .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(contenairLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 321, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                .addComponent(prenom_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, 309, Short.MAX_VALUE)
                                .addComponent(adress_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(nom_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                    .addGroup(contenairLayout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel2)))
                .addContainerGap(22, Short.MAX_VALUE))
        );
        contenairLayout.setVerticalGroup(
            contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contenairLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nom_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(prenom_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(adress_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, 59, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(femme_radio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(home_Radio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(80, 80, 80)
                .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(annuler_Patbtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(add_Patbtn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(40, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(contenair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(contenair, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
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
            nom_Pat.setLineColor(Color.red);
        } else if (prenom.isEmpty()) {
            prenom_Pat.setHelperText("Veuillez remplir le champ prénom.");
            prenom_Pat.grabFocus();
            prenom_Pat.setLineColor(Color.red);
        } else if (grade.isEmpty()) {
            adress_Pat.setHelperText("Veuillez remplir le champ adresse.");
            adress_Pat.grabFocus();
            adress_Pat.setLineColor(Color.red);
        } else {
            Patient pat = new Patient();
            pat.setNom(nom_Pat.getText());
            pat.setPrenom(prenom_Pat.getText());
            pat.setSexe(sex);
            pat.setAdresse(adress_Pat.getText());
            PatientDAO controller = new PatientDAO(HibernateUtil.getSessionFactory());
            controller.save(pat);
            this.hide();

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

    }//GEN-LAST:event_add_PatbtnActionPerformed
//  *********  ENDING PATIENT *********

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        instant = true;
        this.dispose();
    }//GEN-LAST:event_jLabel2MouseClicked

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
    private components.panel.PanelShadow contenair;
    private components.radio.RadioButtonCustom femme_radio;
    private components.radio.RadioButtonCustom home_Radio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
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
