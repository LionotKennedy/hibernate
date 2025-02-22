package components.Visite;

import com.toedter.calendar.JCalendar;
import components.date.EventDateChooser;
import components.date.SelectedAction;
import components.date.SelectedDate;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public final class AddVisite extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static boolean instant;

    private final JCalendar chDate = new JCalendar();

    public AddVisite() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        con = connexionDB.connexion.connex;
        CheckValueMedecinComboBox();
        CheckValuePatientComboBox();
        instant = false;
//        chDate.setDateFormat(new SimpleDateFormat("yyyy-MM-dd"));
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//        sdf.format(DateVisite.getDate());
//        chDate.setTextField(DateVist);
//        DateVist.setOpaque(false);

//        dateChooser.addEventDateChooser(new EventDateChooser() {
//            @Override
//            public void dateSelected(SelectedAction action, SelectedDate date) {
//                System.out.println(date.getDay() + "-" + date.getMonth() + "-" + date.getYear());
//                if (action.getAction() == SelectedAction.DAY_SELECTED) {
//                    dateChooser.hidePopup();
//                }
//            }
//        });

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ContenaireVisite = new javax.swing.JPanel();
        MedCombo = new components.combobox.Combobox();
        PatCombo = new components.combobox.Combobox();
        CancelVisi = new components.controls.ButtonOutLine();
        AjouterVisite = new components.controls.Button();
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

        AjouterVisite.setBackground(new java.awt.Color(0, 153, 204));
        AjouterVisite.setText("Ajouter");
        AjouterVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AjouterVisiteActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout ContenaireVisiteLayout = new javax.swing.GroupLayout(ContenaireVisite);
        ContenaireVisite.setLayout(ContenaireVisiteLayout);
        ContenaireVisiteLayout.setHorizontalGroup(
            ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenaireVisiteLayout.createSequentialGroup()
                .addContainerGap(58, Short.MAX_VALUE)
                .addComponent(CancelVisi, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(AjouterVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ContenaireVisiteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(MedCombo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PatCombo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(DateVisite, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        ContenaireVisiteLayout.setVerticalGroup(
            ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenaireVisiteLayout.createSequentialGroup()
                .addGap(41, 41, 41)
                .addComponent(MedCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(PatCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51)
                .addComponent(DateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 141, Short.MAX_VALUE)
                .addGroup(ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CancelVisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(AjouterVisite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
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
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(ContenaireVisite, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public boolean isInstant() {
        return instant;
    }

    private void AjouterVisiteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AjouterVisiteActionPerformed
        try {
            Date datevise = DateVisite.getDate();
            System.out.println(datevise);
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String dateFormat = sdf.format(DateVisite.getDate());
            String medecins = MedCombo.getSelectedItem().toString();
            String patients = PatCombo.getSelectedItem().toString();
            System.out.println(medecins);
            System.out.println(patients);
            System.out.println(dateFormat);

            String verify = "SELECT COUNT(*) FROM visiters WHERE codemed = '" + medecins + "' AND codepat = '" + patients + "' AND date_visite = '" + dateFormat + "' ";
            prepare = con.prepareStatement(verify);
            resul = prepare.executeQuery();
            int count = 0;
            if (resul.next()) {
                count = resul.getInt(1);
            }
            resul.close();
            prepare.close();
            if (count > 0) {
                JOptionPane.showMessageDialog(null, "La date est deja accupée, choisi une date....");
            } else {
                String request = "INSERT INTO visiters (codemed,codepat,date_visite) VALUES ('" + medecins + "','" + patients + "','" + dateFormat + "')";

                prepare = con.prepareStatement(request/*,Statement.RETURN_GENERATED_KEYS*/);
                prepare.execute();
                instant = true;
                this.dispose();

            }

        } catch (SQLException ex) {
            Logger.getLogger(AddVisite.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(null, "La date est deja accupée, choisi une date");
        }

    }//GEN-LAST:event_AjouterVisiteActionPerformed

    private void CancelVisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelVisiActionPerformed
        instant = true;
        this.dispose();
    }//GEN-LAST:event_CancelVisiActionPerformed

    public void CheckValueMedecinComboBox() {
        try {
            String request = "SELECT codemed FROM medecins ORDER BY codemed ASC";
            prepare = con.prepareStatement(request);
            resul = prepare.executeQuery();
            while (resul.next()) {
//                MedCombo.addItem(resul.getString("codemed"));
                MedCombo.addItem(resul.getInt("codemed"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "echec de recuperation");
        }
    }

    public void CheckValuePatientComboBox() {
        try {
            String request = "SELECT codepat FROM patients ORDER BY codepat ASC";
            prepare = con.prepareStatement(request);
            resul = prepare.executeQuery();
            while (resul.next()) {
                PatCombo.addItem(resul.getString("codepat"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "echec de recuperation");
        }
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new AddVisite().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private components.controls.Button AjouterVisite;
    private components.controls.ButtonOutLine CancelVisi;
    private javax.swing.JPanel ContenaireVisite;
    private com.toedter.calendar.JDateChooser DateVisite;
    private components.combobox.Combobox MedCombo;
    private components.combobox.Combobox PatCombo;
    // End of variables declaration//GEN-END:variables
}
