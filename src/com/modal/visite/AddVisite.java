package com.modal.visite;

import com.centremedical.dao.MedecinDAO;
import com.centremedical.dao.PatientDAO;
import com.centremedical.dao.VisiterDAO;
import com.centremedical.model.Visiter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import javax.swing.JFrame;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class AddVisite extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static boolean instant;

    private SessionFactory sessionFactory;

    public AddVisite() {
        initComponents();

        sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
        loadComboBoxes();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        DateVisite.setDateFormatString("yyyy-MM-dd"); // Format SQL
        instant = false;
    }

    private void loadComboBoxes() {
        PatientDAO patientDAO = new PatientDAO(sessionFactory);
        MedecinDAO medecinDAO = new MedecinDAO(sessionFactory);

        List<Long> patientIds = patientDAO.getAllPatientIds();
        List<Long> medecinIds = medecinDAO.getAllMedecinIds();

        // Clear existing items
        MedCombo.removeAllItems();
        PatCombo.removeAllItems();

        // Add empty item as first option
        MedCombo.addItem("");
        PatCombo.addItem("");

        // Add IDs
        for (Long id : medecinIds) {
            MedCombo.addItem(id.toString());
        }

        for (Long id : patientIds) {
            PatCombo.addItem(id.toString());
        }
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

        // Get selected values
        String medecinIdStr = (String) MedCombo.getSelectedItem();
        String patientIdStr = (String) PatCombo.getSelectedItem();
        java.util.Date selectedDate = DateVisite.getDate();

        // Validate inputs
        if (medecinIdStr == null || medecinIdStr.isEmpty()
                || patientIdStr == null || patientIdStr.isEmpty()
                || selectedDate == null) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Please select all required fields",
                    "Validation Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Parse IDs
        Long medecinId = Long.parseLong(medecinIdStr);
        Long patientId = Long.parseLong(patientIdStr);

        // Check if appointment exists
        VisiterDAO visiterDAO = new VisiterDAO(sessionFactory);
        if (visiterDAO.existsAppointment(medecinId, patientId, selectedDate)) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "An appointment already exists for this doctor and patient on the selected date",
                    "Duplicate Appointment",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Create and save new Visiter object
        try {
            Visiter visiter = new Visiter();
            visiter.setMedecin(new MedecinDAO(sessionFactory).getById(medecinId));
            visiter.setPatient(new PatientDAO(sessionFactory).getById(patientId));
//            visiter.setDateVisite(selectedDate);
            visiter.setDate(selectedDate);

            visiterDAO.save(visiter);
            this.hide();
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Appointment saved successfully",
                    "Success",
                    javax.swing.JOptionPane.INFORMATION_MESSAGE);
            instant = true;
            this.dispose();
            // Clear form
            MedCombo.setSelectedIndex(0);
            PatCombo.setSelectedIndex(0);
            DateVisite.setDate(null);

        } catch (Exception e) {
            javax.swing.JOptionPane.showMessageDialog(this,
                    "Error saving appointment: " + e.getMessage(),
                    "Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }

    }//GEN-LAST:event_AjouterVisiteActionPerformed

    private void CancelVisiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelVisiActionPerformed
        instant = true;
        this.dispose();
    }//GEN-LAST:event_CancelVisiActionPerformed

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

//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        con = connexionDB.connexion.connex;
//        CheckValueMedecinComboBox();
//        CheckValuePatientComboBox();
    //        try {
//            Date datevise = DateVisite.getDate();
//            System.out.println(datevise);
//            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//            String dateFormat = sdf.format(DateVisite.getDate());
//            String medecins = MedCombo.getSelectedItem().toString();
//            String patients = PatCombo.getSelectedItem().toString();
//            System.out.println(medecins);
//            System.out.println(patients);
//            System.out.println(dateFormat);
//
//            String verify = "SELECT COUNT(*) FROM visiters WHERE codemed = '" + medecins + "' AND codepat = '" + patients + "' AND date_visite = '" + dateFormat + "' ";
//            prepare = con.prepareStatement(verify);
//            resul = prepare.executeQuery();
//            int count = 0;
//            if (resul.next()) {
//                count = resul.getInt(1);
//            }
//            resul.close();
//            prepare.close();
//            if (count > 0) {
//                JOptionPane.showMessageDialog(null, "La date est deja accupée, choisi une date....");
//            } else {
//                String request = "INSERT INTO visiters (codemed,codepat,date_visite) VALUES ('" + medecins + "','" + patients + "','" + dateFormat + "')";
//
//                prepare = con.prepareStatement(request/*,Statement.RETURN_GENERATED_KEYS*/);
//                prepare.execute();
//                instant = true;
//                this.dispose();
//
//            }
//
//        } catch (SQLException ex) {
//            Logger.getLogger(AddVisite.class.getName()).log(Level.SEVERE, null, ex);
//            JOptionPane.showMessageDialog(null, "La date est deja accupée, choisi une date");
//        }
//    public void CheckValueMedecinComboBox() {
//        try {
//            String request = "SELECT codemed FROM medecins ORDER BY codemed ASC";
//            prepare = con.prepareStatement(request);
//            resul = prepare.executeQuery();
//            while (resul.next()) {
////                MedCombo.addItem(resul.getString("codemed"));
//                MedCombo.addItem(resul.getInt("codemed"));
//            }
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "echec de recuperation");
//        }
//    }
//
//    public void CheckValuePatientComboBox() {
//        try {
//            String request = "SELECT codepat FROM patients ORDER BY codepat ASC";
//            prepare = con.prepareStatement(request);
//            resul = prepare.executeQuery();
//            while (resul.next()) {
//                PatCombo.addItem(resul.getString("codepat"));
//            }
//        } catch (SQLException e) {
//            JOptionPane.showMessageDialog(null, "echec de recuperation");
//        }
//    }
}
