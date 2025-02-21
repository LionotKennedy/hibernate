package components.Patient;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;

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
        nom_Pat = new components.controls_2.TextField();
        prenom_Pat = new components.controls_2.TextField();
        adress_Pat = new components.controls_2.TextField();
        home_Radio = new components.radio.RadioButtonCustom();
        femme_radio = new components.radio.RadioButtonCustom();
        annuler_Patbtn = new components.controls.ButtonOutLine();
        add_Patbtn = new components.controls.Button();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        nom_Pat.setLabelText("Nom");

        prenom_Pat.setLabelText("Prénom");

        adress_Pat.setLabelText("Adresse");

        GroupRadioSex.add(home_Radio);
        home_Radio.setText("Masculin");
        home_Radio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                home_RadioActionPerformed(evt);
            }
        });

        GroupRadioSex.add(femme_radio);
        femme_radio.setText("Féminin");
        femme_radio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                femme_radioActionPerformed(evt);
            }
        });

        annuler_Patbtn.setBackground(new java.awt.Color(153, 153, 153));
        annuler_Patbtn.setText("Cancel");
        annuler_Patbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                annuler_PatbtnActionPerformed(evt);
            }
        });

        add_Patbtn.setBackground(new java.awt.Color(0, 153, 204));
        add_Patbtn.setText("Add");
        add_Patbtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                add_PatbtnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout contenairePatLayout = new javax.swing.GroupLayout(contenairePat);
        contenairePat.setLayout(contenairePatLayout);
        contenairePatLayout.setHorizontalGroup(
            contenairePatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contenairePatLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(contenairePatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(nom_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(prenom_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(adress_Pat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, contenairePatLayout.createSequentialGroup()
                        .addGroup(contenairePatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(contenairePatLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(annuler_Patbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(35, 35, 35)
                                .addComponent(add_Patbtn, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(contenairePatLayout.createSequentialGroup()
                                .addGap(28, 28, 28)
                                .addComponent(home_Radio, javax.swing.GroupLayout.PREFERRED_SIZE, 93, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 81, Short.MAX_VALUE)
                                .addComponent(femme_radio, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(6, 6, 6)))
                .addContainerGap())
        );
        contenairePatLayout.setVerticalGroup(
            contenairePatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contenairePatLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(nom_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(prenom_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(adress_Pat, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addGroup(contenairePatLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(femme_radio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(home_Radio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 81, Short.MAX_VALUE)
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
                .addComponent(contenairePat, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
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
        try {
//            System.out.println(nom_Pat.getText());
//            System.out.println(prenom_Pat.getText());
//            System.out.println(adress_Pat.getText());
//            System.out.println(sex);

            String request = "INSERT INTO patients (nom_pat,prenom_pat,sexe_pat,adresse_pat) VALUES (?,?,?,?)";

            prepare = con.prepareStatement(request/*,Statement.RETURN_GENERATED_KEYS*/);
            prepare.setString(1, nom_Pat.getText());
            prepare.setString(2, prenom_Pat.getText());
            prepare.setString(3, sex);
            prepare.setString(4, adress_Pat.getText());
            prepare.execute();
            instant = true;
            this.dispose();;
        } catch (SQLException ex) {
            Logger.getLogger(Add.class.getName()).log(Level.SEVERE, null, ex);
        }
    }//GEN-LAST:event_add_PatbtnActionPerformed
//  *********  ENDING PATIENT *********

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Add.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Add.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Add.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Add.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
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
    private components.controls_2.TextField nom_Pat;
    private components.controls_2.TextField prenom_Pat;
    // End of variables declaration//GEN-END:variables
}
