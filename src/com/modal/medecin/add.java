package com.modal.medecin;

import com.centremedical.dao.MedecinDAO;
import com.centremedical.model.Medecin;
import com.centremedical.util.HibernateUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JFrame;

public class add extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static boolean instant;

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

        container = new javax.swing.JPanel();
        nom_Med = new components.controls_2.TextField();
        prenom_Med = new components.controls_2.TextField();
        grade_Med = new components.controls_2.TextField();
        AddMed = new components.controls.Button();
        annuleMed = new components.controls.ButtonOutLine();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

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

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Ajout medecin");

        javax.swing.GroupLayout containerLayout = new javax.swing.GroupLayout(container);
        container.setLayout(containerLayout);
        containerLayout.setHorizontalGroup(
            containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(containerLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nom_Med, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(grade_Med, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(containerLayout.createSequentialGroup()
                        .addGroup(containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, containerLayout.createSequentialGroup()
                                .addComponent(annuleMed, javax.swing.GroupLayout.PREFERRED_SIZE, 159, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(AddMed, javax.swing.GroupLayout.DEFAULT_SIZE, 145, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addComponent(prenom_Med, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
        );
        containerLayout.setVerticalGroup(
            containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(containerLayout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(nom_Med, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(prenom_Med, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(grade_Med, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 104, Short.MAX_VALUE)
                .addGroup(containerLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(AddMed, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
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
//             email.setBackground(Color.PINK);
        } else if (prenom.isEmpty()) {
            prenom_Med.setHelperText("Veuillez remplir le champ prénom.");
            prenom_Med.grabFocus();
        } else if (grade.isEmpty()) {
            grade_Med.setHelperText("Veuillez remplir le champ grade.");
            grade_Med.grabFocus();
        } else {
            Medecin med = new Medecin();
            med.setNom(nom_Med.getText());
            med.setPrenom(prenom_Med.getText());
            med.setGrade(grade_Med.getText());
            MedecinDAO controller = new MedecinDAO(HibernateUtil.getSessionFactory());
            controller.save(med);
            this.hide();
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Medecin ont été ajouté avec succès.",
                    "Success",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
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
    private javax.swing.JPanel container;
    private components.controls_2.TextField grade_Med;
    private javax.swing.JLabel jLabel1;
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
