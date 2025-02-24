package components.Visite;

import components.Form.form_4;
import components.controls_2.DateField;
import java.awt.Dimension;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
//import pages.page;

public final class UpdateVisite extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;
    public String codeVisite;

    static boolean instant;

    public UpdateVisite() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        con = connexionDB.connexion.connex;
        RecuperationData();
        RecuperationData2();
        instant = false;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ContenaireVisite = new javax.swing.JPanel();
        MedCombo = new components.combobox.Combobox();
        PatCombo = new components.combobox.Combobox();
        CancelVisi = new components.controls.ButtonOutLine();
        UpdateVisite = new components.controls.Button();
        DateVisite = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        MedCombo.setLabeText("Code du Medecin");

        PatCombo.setLabeText("Code du Patient");

        CancelVisi.setBackground(new java.awt.Color(153, 153, 153));
        CancelVisi.setText("Cancel");
        CancelVisi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelVisiActionPerformed(evt);
            }
        });

        UpdateVisite.setBackground(new java.awt.Color(0, 153, 204));
        UpdateVisite.setText("Ajouter");
        UpdateVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateVisiteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout ContenaireVisiteLayout = new javax.swing.GroupLayout(ContenaireVisite);
        ContenaireVisite.setLayout(ContenaireVisiteLayout);
        ContenaireVisiteLayout.setHorizontalGroup(
            ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenaireVisiteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(MedCombo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PatCombo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(DateVisite, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ContenaireVisiteLayout.createSequentialGroup()
                .addContainerGap(63, Short.MAX_VALUE)
                .addComponent(CancelVisi, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(UpdateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );
        ContenaireVisiteLayout.setVerticalGroup(
            ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenaireVisiteLayout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(MedCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(PatCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(DateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 121, Short.MAX_VALUE)
                .addGroup(ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CancelVisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UpdateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(32, 32, 32))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ContenaireVisite, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ContenaireVisite, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public boolean isInstant() {
        return instant;
    }

    public void RecuperationData() {
        try {
            form_4 information = new form_4();
            information.ControlsButtonVisite();
            String recuprer = information.GetTableResultVisite();
            String recuprer_2 = information.GetTableResultVisite_2();
            System.out.println("Coucou : " + recuprer);
            System.out.println("Coucou 2: " + recuprer_2);
            String request = "SELECT * FROM visiters WHERE codemed ='" + recuprer + "' AND codepat ='" + recuprer_2 + "' ";
            prepare = con.prepareStatement(request);
            resul = prepare.executeQuery();
            if (resul.next()) {

                String A1 = resul.getString("codemed");
                MedCombo.setSelectedItem(A1);
                System.out.println(A1);

                String A2 = resul.getString("codepat");
                PatCombo.setSelectedItem(A2);
                System.out.println(A2);

                Date A3 = resul.getDate("date_visite");
                DateVisite.setDate(A3);
                System.out.println(A3);

                //debut
                try {

//                    String A8 = resul.getString("codemed");
                    /////// code recuperation de donnee (all list) ////////
                    String requeste = "SELECT codemed FROM visiters";
                    prepare = con.prepareStatement(requeste);
                    resul = prepare.executeQuery();
                    DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
                    String selectedValue = A1;

                    model.addElement(selectedValue);

                    while (resul.next()) {
                        String Code1 = resul.getString("codemed");
                        if (!Code1.equals(selectedValue)) {
                            model.addElement(Code1);
                        }
                    }
                    MedCombo.setModel(model); // Définir le modèle dans le JComboBox
                    PatCombo.setModel(model); // Définir le modèle dans le JComboBox
                    /////// ending code /////////

                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "echec de recuperation 0");
                }
                //ending
            }
        } catch (SQLException ex) {
            Logger.getLogger(UpdateVisite.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    public void RecuperationData2() {
        try {
            form_4 information = new form_4();
            information.ControlsButtonVisite();
            String recuprer = information.GetTableResultVisite();
            String recuprer_2 = information.GetTableResultVisite_2();
            String recuprer_3 = information.GetTableResultVisite_3();
            System.out.println("Coucou : " + recuprer);
            System.out.println("Coucou 2: " + recuprer_2);
            System.out.println("Coucou 3: " + recuprer_3);
            String request = "SELECT * FROM visiters WHERE codemed ='" + recuprer + "' AND codepat ='" + recuprer_2 + "' AND date_visite ='" + recuprer_3 + "' ";
            prepare = con.prepareStatement(request);
            resul = prepare.executeQuery();
            if (resul.next()) {

                String A1 = resul.getString("codepat");
                MedCombo.setSelectedItem(A1);
                System.out.println(A1);

                String A2 = resul.getString("codemed");
                PatCombo.setSelectedItem(A2);
                System.out.println(A2);

                Date A3 = resul.getDate("date_visite");
                DateVisite.setDate(A3);
                System.out.println(A3);

                codeVisite = resul.getString("codevis");
//                DateVisite.setDate(codeVisite);
                System.out.println("Code visite : " + codeVisite);

                //debut
                try {

                    /////// code recuperation de donnee (all list) ////////
                    String requeste = "SELECT codepat FROM visiters";
                    prepare = con.prepareStatement(requeste);
                    resul = prepare.executeQuery();
                    DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
                    String selectedValue = A1;

                    model.addElement(selectedValue);

                    while (resul.next()) {
                        String Code1 = resul.getString("codepat");
                        if (!Code1.equals(selectedValue)) {
                            model.addElement(Code1);
                        }
                    }
                    PatCombo.setModel(model); // Définir le modèle dans le JComboBox
                    /////// ending code /////////

                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, "echec de recuperation 1");
                }
                //ending
            }
        } catch (SQLException ex) {
            Logger.getLogger(UpdateVisite.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    private void UpdateVisiteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateVisiteActionPerformed

        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dateFormat = sdf.format(DateVisite.getDate());
            int medecins = Integer.parseInt(MedCombo.getSelectedItem().toString());
            int patients = Integer.parseInt(PatCombo.getSelectedItem().toString());
            int codeVisiteInt = Integer.parseInt(codeVisite); // Assuming codeVisite is a class variable

            // Check if a visit with the same details already exists
            String verify = "SELECT COUNT(*) FROM visiters WHERE codemed = ? AND codepat = ? AND date_visite = ? AND codevis != ?";
            prepare = con.prepareStatement(verify);
            prepare.setInt(1, medecins);
            prepare.setInt(2, patients);
            prepare.setDate(3, java.sql.Date.valueOf(dateFormat));
            prepare.setInt(4, codeVisiteInt);
            resul = prepare.executeQuery();

            int count = 0;
            if (resul.next()) {
                count = resul.getInt(1);
            }
            resul.close();
            prepare.close();

            if (count > 0) {
                JOptionPane.showMessageDialog(null, "Ce rendez-vous existe déjà. Veuillez choisir une autre date ou un autre médecin/patient.");
            } else {
                String requete = "UPDATE visiters SET codemed=?, codepat=?, date_visite=? WHERE codevis=?";
                prepare = con.prepareStatement(requete);
                prepare.setInt(1, medecins);
                prepare.setInt(2, patients);
                prepare.setDate(3, java.sql.Date.valueOf(dateFormat));
                prepare.setInt(4, codeVisiteInt);
                prepare.executeUpdate();

                JOptionPane.showMessageDialog(null, "Le rendez-vous a été mis à jour avec succès.");
                this.dispose();
                instant = true;
            }
        } catch (SQLException ex) {
            Logger.getLogger(UpdateVisite.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Une erreur s'est produite lors de la mise à jour du rendez-vous.");
        } catch (NumberFormatException ex) {
            Logger.getLogger(UpdateVisite.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "Erreur de format : assurez-vous que les codes médecin et patient sont des nombres valides.");
        }


    }//GEN-LAST:event_UpdateVisiteActionPerformed

    private void CancelVisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelVisiActionPerformed
        instant = true;
        this.dispose();
    }//GEN-LAST:event_CancelVisiActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new UpdateVisite().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private components.controls.ButtonOutLine CancelVisi;
    private javax.swing.JPanel ContenaireVisite;
    private com.toedter.calendar.JDateChooser DateVisite;
    private components.combobox.Combobox MedCombo;
    private components.combobox.Combobox PatCombo;
    private components.controls.Button UpdateVisite;
    // End of variables declaration//GEN-END:variables
}
