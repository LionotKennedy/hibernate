package com.modal.visite;

import com.centremedical.dao.MedecinDAO;
import com.centremedical.dao.PatientDAO;
import com.centremedical.dao.VisiterDAO;
import com.centremedical.model.Visiter;
import com.centremedical.util.HibernateUtil;
import components.Form.form_4;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
//import pages.page;

public final class UpdateVisite extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;
    public String codeVisite;

    static String recuprer;
    private VisiterDAO visiterDAO;
    private MedecinDAO medecinDAO;
    private PatientDAO patientDAO;
    private Visiter currentVisiter;

    static boolean instant;

    public UpdateVisite() {
        initComponents();
        this.visiterDAO = new VisiterDAO(HibernateUtil.getSessionFactory());
        this.medecinDAO = new MedecinDAO(HibernateUtil.getSessionFactory());
        this.patientDAO = new PatientDAO(HibernateUtil.getSessionFactory());
        // Set date format
        DateVisite.setDateFormatString("yyyy-MM-dd");

        RecuperationData();
        loadComboBoxes();
        loadVisiterData();

        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        instant = false;
    }

    public void RecuperationData() {
        form_4 information = new form_4();
        recuprer = information.GetTableResultVisite();
        System.out.println(recuprer);
    }

    private void loadComboBoxes() {
        List<Long> medecinIds = medecinDAO.getAllMedecinIds();
        List<Long> patientIds = patientDAO.getAllPatientIds();

        // Clear existing items
        MedCombo.removeAllItems();
        PatCombo.removeAllItems();

        // Add all IDs
        for (Long id : medecinIds) {
            MedCombo.addItem(id.toString());
        }

        for (Long id : patientIds) {
            PatCombo.addItem(id.toString());
        }
    }

    private void loadVisiterData() {
        try {
            // Parse the ID from recuprer
            Long visiterId = Long.parseLong(recuprer);
            currentVisiter = visiterDAO.getById(visiterId);

            if (currentVisiter != null) {
                // Use getCodemed() and getCodepat() instead of getId()
                MedCombo.setSelectedItem(currentVisiter.getMedecin().getCodemed().toString());
                PatCombo.setSelectedItem(currentVisiter.getPatient().getCodepat().toString());

                // Set date
                DateVisite.setDate(currentVisiter.getDate());
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading appointment data: Invalid ID",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error loading appointment data: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ContenaireVisite = new javax.swing.JPanel();
        CancelVisi = new components.controls.ButtonOutLine();
        UpdateVisite = new components.controls.Button();
        DateVisite = new com.toedter.calendar.JDateChooser();
        MedCombo = new components.combobox.Combobox();
        PatCombo = new components.combobox.Combobox();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        CancelVisi.setBackground(new java.awt.Color(153, 0, 153));
        CancelVisi.setText("Annuler");
        CancelVisi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelVisiActionPerformed(evt);
            }
        });

        UpdateVisite.setBackground(new java.awt.Color(153, 0, 153));
        UpdateVisite.setForeground(new java.awt.Color(255, 255, 255));
        UpdateVisite.setText("Enregistrer");
        UpdateVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateVisiteActionPerformed(evt);
            }
        });

        MedCombo.setLabeText("Code du Medecin");
        MedCombo.setLineColor(new java.awt.Color(153, 0, 153));

        PatCombo.setLabeText("Code du Patient");
        PatCombo.setLineColor(new java.awt.Color(153, 0, 153));

        javax.swing.GroupLayout ContenaireVisiteLayout = new javax.swing.GroupLayout(ContenaireVisite);
        ContenaireVisite.setLayout(ContenaireVisiteLayout);
        ContenaireVisiteLayout.setHorizontalGroup(
            ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenaireVisiteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ContenaireVisiteLayout.createSequentialGroup()
                        .addComponent(CancelVisi, javax.swing.GroupLayout.DEFAULT_SIZE, 141, Short.MAX_VALUE)
                        .addGap(12, 12, 12)
                        .addComponent(UpdateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(DateVisite, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(MedCombo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PatCombo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        ContenaireVisiteLayout.setVerticalGroup(
            ContenaireVisiteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenaireVisiteLayout.createSequentialGroup()
                .addGap(43, 43, 43)
                .addComponent(MedCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36)
                .addComponent(PatCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(DateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 146, Short.MAX_VALUE)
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

    private void UpdateVisiteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_UpdateVisiteActionPerformed

        try {
            // Get selected values
            String medecinIdStr = (String) MedCombo.getSelectedItem();
            String patientIdStr = (String) PatCombo.getSelectedItem();
            java.util.Date selectedDate = DateVisite.getDate();

            // Validate inputs
            if (medecinIdStr == null || medecinIdStr.isEmpty()
                    || patientIdStr == null || patientIdStr.isEmpty()
                    || selectedDate == null) {
                JOptionPane.showMessageDialog(this,
                        "Please select all required fields",
                        "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Parse IDs
            Long medecinId = Long.parseLong(medecinIdStr);
            Long patientId = Long.parseLong(patientIdStr);
            Long currentVisiterId = Long.parseLong(recuprer);

            // Check if appointment exists (excluding current appointment)
            if (visiterDAO.existsAppointment_2(medecinId, patientId, selectedDate, currentVisiterId)) {
                JOptionPane.showMessageDialog(this,
                        "An appointment already exists for this doctor and patient on the selected date",
                        "Duplicate Appointment",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Update the current visiter object
            currentVisiter.setMedecin(medecinDAO.getById(medecinId));
            currentVisiter.setPatient(patientDAO.getById(patientId));
            currentVisiter.setDate(selectedDate);

            // Save changes
            visiterDAO.update(currentVisiter);

            this.hide();
            JOptionPane.showMessageDialog(this,
                    "Appointment updated successfully",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE);
            instant = true;

            // Close the form
            this.dispose();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error updating appointment: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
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

    //        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        con = connexionDB.connexion.connex;
//        RecuperationData();
//        RecuperationData2();
//    public void RecuperationData() {
//        try {
//            form_4 information = new form_4();
//            information.ControlsButtonVisite();
//            String recuprer = information.GetTableResultVisite();
//            String recuprer_2 = information.GetTableResultVisite_2();
//            System.out.println("Coucou : " + recuprer);
//            System.out.println("Coucou 2: " + recuprer_2);
//            String request = "SELECT * FROM visiters WHERE codemed ='" + recuprer + "' AND codepat ='" + recuprer_2 + "' ";
//            prepare = con.prepareStatement(request);
//            resul = prepare.executeQuery();
//            if (resul.next()) {
//
//                String A1 = resul.getString("codemed");
//                MedCombo.setSelectedItem(A1);
//                System.out.println(A1);
//
//                String A2 = resul.getString("codepat");
//                PatCombo.setSelectedItem(A2);
//                System.out.println(A2);
//
//                Date A3 = resul.getDate("date_visite");
//                DateVisite.setDate(A3);
//                System.out.println(A3);
//
//                //debut
//                try {
//
////                    String A8 = resul.getString("codemed");
//                    /////// code recuperation de donnee (all list) ////////
//                    String requeste = "SELECT codemed FROM visiters";
//                    prepare = con.prepareStatement(requeste);
//                    resul = prepare.executeQuery();
//                    DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
//                    String selectedValue = A1;
//
//                    model.addElement(selectedValue);
//
//                    while (resul.next()) {
//                        String Code1 = resul.getString("codemed");
//                        if (!Code1.equals(selectedValue)) {
//                            model.addElement(Code1);
//                        }
//                    }
//                    MedCombo.setModel(model); // Définir le modèle dans le JComboBox
//                    PatCombo.setModel(model); // Définir le modèle dans le JComboBox
//                    /////// ending code /////////
//
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "echec de recuperation 0");
//                }
//                //ending
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(UpdateVisite.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//    public void RecuperationData2() {
//        try {
//            form_4 information = new form_4();
//            information.ControlsButtonVisite();
//            String recuprer = information.GetTableResultVisite();
//            String recuprer_2 = information.GetTableResultVisite_2();
//            String recuprer_3 = information.GetTableResultVisite_3();
//            System.out.println("Coucou : " + recuprer);
//            System.out.println("Coucou 2: " + recuprer_2);
//            System.out.println("Coucou 3: " + recuprer_3);
//            String request = "SELECT * FROM visiters WHERE codemed ='" + recuprer + "' AND codepat ='" + recuprer_2 + "' AND date_visite ='" + recuprer_3 + "' ";
//            prepare = con.prepareStatement(request);
//            resul = prepare.executeQuery();
//            if (resul.next()) {
//
//                String A1 = resul.getString("codepat");
//                MedCombo.setSelectedItem(A1);
//                System.out.println(A1);
//
//                String A2 = resul.getString("codemed");
//                PatCombo.setSelectedItem(A2);
//                System.out.println(A2);
//
//                Date A3 = resul.getDate("date_visite");
//                DateVisite.setDate(A3);
//                System.out.println(A3);
//
//                codeVisite = resul.getString("codevis");
////                DateVisite.setDate(codeVisite);
//                System.out.println("Code visite : " + codeVisite);
//
//                //debut
//                try {
//
//                    /////// code recuperation de donnee (all list) ////////
//                    String requeste = "SELECT codepat FROM visiters";
//                    prepare = con.prepareStatement(requeste);
//                    resul = prepare.executeQuery();
//                    DefaultComboBoxModel<String> model = new DefaultComboBoxModel<>();
//                    String selectedValue = A1;
//
//                    model.addElement(selectedValue);
//
//                    while (resul.next()) {
//                        String Code1 = resul.getString("codepat");
//                        if (!Code1.equals(selectedValue)) {
//                            model.addElement(Code1);
//                        }
//                    }
//                    PatCombo.setModel(model); // Définir le modèle dans le JComboBox
//                    /////// ending code /////////
//
//                } catch (SQLException e) {
//                    JOptionPane.showMessageDialog(null, "echec de recuperation 1");
//                }
//                //ending
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(UpdateVisite.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//        try {
//            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//            String dateFormat = sdf.format(DateVisite.getDate());
//            int medecins = Integer.parseInt(MedCombo.getSelectedItem().toString());
//            int patients = Integer.parseInt(PatCombo.getSelectedItem().toString());
//            int codeVisiteInt = Integer.parseInt(codeVisite); // Assuming codeVisite is a class variable
//
//            // Check if a visit with the same details already exists
//            String verify = "SELECT COUNT(*) FROM visiters WHERE codemed = ? AND codepat = ? AND date_visite = ? AND codevis != ?";
//            prepare = con.prepareStatement(verify);
//            prepare.setInt(1, medecins);
//            prepare.setInt(2, patients);
//            prepare.setDate(3, java.sql.Date.valueOf(dateFormat));
//            prepare.setInt(4, codeVisiteInt);
//            resul = prepare.executeQuery();
//
//            int count = 0;
//            if (resul.next()) {
//                count = resul.getInt(1);
//            }
//            resul.close();
//            prepare.close();
//
//            if (count > 0) {
//                JOptionPane.showMessageDialog(null, "Ce rendez-vous existe déjà. Veuillez choisir une autre date ou un autre médecin/patient.");
//            } else {
//                String requete = "UPDATE visiters SET codemed=?, codepat=?, date_visite=? WHERE codevis=?";
//                prepare = con.prepareStatement(requete);
//                prepare.setInt(1, medecins);
//                prepare.setInt(2, patients);
//                prepare.setDate(3, java.sql.Date.valueOf(dateFormat));
//                prepare.setInt(4, codeVisiteInt);
//                prepare.executeUpdate();
//
//                JOptionPane.showMessageDialog(null, "Le rendez-vous a été mis à jour avec succès.");
//                this.dispose();
//                instant = true;
//            }
//        } catch (SQLException ex) {
//            Logger.getLogger(UpdateVisite.class.getName()).log(Level.SEVERE, null, ex);
//            JOptionPane.showMessageDialog(null, "Une erreur s'est produite lors de la mise à jour du rendez-vous.");
//        } catch (NumberFormatException ex) {
//            Logger.getLogger(UpdateVisite.class.getName()).log(Level.SEVERE, null, ex);
//            JOptionPane.showMessageDialog(null, "Erreur de format : assurez-vous que les codes médecin et patient sont des nombres valides.");
//        }
}
