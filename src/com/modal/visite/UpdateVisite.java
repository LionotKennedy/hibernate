package com.modal.visite;

import com.centremedical.dao.MedecinDAO;
import com.centremedical.dao.PatientDAO;
import com.centremedical.dao.VisiterDAO;
import com.centremedical.model.Visiter;
import com.centremedical.util.HibernateUtil;
import components.Form.form_4;
import components.message.adderror1;
import components.message.adderror2;
import components.message.updatesuccess;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.interpolation.SplineInterpolator;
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
    updatesuccess update = new updatesuccess();
    adderror1 error1 = new adderror1();
    adderror2 error2 = new adderror2();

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

    private void messageError1() {
        error1.setVisible(true);
        Animator animator = new Animator(5000); // Durée de l'animation (500ms)
        animator.setInterpolator(new SplineInterpolator(1f, 0f, 1f, 1f)); // Courbe d'interpolation
        animator.addTarget(new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {
                // Ici, vous pouvez mettre à jour les propriétés de votre fenêtre
                // en fonction de l'avancement de l'animation, par exemple :
                error1.setOpacity(1 - fraction); // Diminuer l'opacité de la fenêtre
            }

            @Override
            public void end() {
                // Fermer la fenêtre après la fin de l'animation
                error1.dispose();
            }
        });

        animator.start();
    }

    private void messageError2() {
        error2.setVisible(true);
        Animator animator = new Animator(5000); // Durée de l'animation (500ms)
        animator.setInterpolator(new SplineInterpolator(1f, 0f, 1f, 1f)); // Courbe d'interpolation
        animator.addTarget(new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {
                // Ici, vous pouvez mettre à jour les propriétés de votre fenêtre
                // en fonction de l'avancement de l'animation, par exemple :
                error2.setOpacity(1 - fraction); // Diminuer l'opacité de la fenêtre
            }

            @Override
            public void end() {
                // Fermer la fenêtre après la fin de l'animation
                error2.dispose();
            }
        });

        animator.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        conteneair = new components.panel.PanelShadow();
        MedCombo = new components.combobox.Combobox();
        PatCombo = new components.combobox.Combobox();
        DateVisite = new com.toedter.calendar.JDateChooser();
        UpdateVisite = new components.controls.Button();
        CancelVisi = new components.controls.ButtonOutLine();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        conteneair.setShadowOpacity(1.0F);
        conteneair.setShadowSize(3);

        MedCombo.setLabeText("Code du Medecin");
        MedCombo.setLineColor(new java.awt.Color(153, 0, 153));

        PatCombo.setLabeText("Code du Patient");
        PatCombo.setLineColor(new java.awt.Color(153, 0, 153));

        UpdateVisite.setBackground(new java.awt.Color(153, 0, 153));
        UpdateVisite.setForeground(new java.awt.Color(255, 255, 255));
        UpdateVisite.setText("Enregistrer");
        UpdateVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                UpdateVisiteActionPerformed(evt);
            }
        });

        CancelVisi.setBackground(new java.awt.Color(153, 0, 153));
        CancelVisi.setText("Annuler");
        CancelVisi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelVisiActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Mise à jour visite");

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/components/icon/close.jpg"))); // NOI18N
        jLabel2.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel2.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel2MouseClicked(evt);
            }
        });

        javax.swing.GroupLayout conteneairLayout = new javax.swing.GroupLayout(conteneair);
        conteneair.setLayout(conteneairLayout);
        conteneairLayout.setHorizontalGroup(
            conteneairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(conteneairLayout.createSequentialGroup()
                .addGroup(conteneairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(conteneairLayout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(conteneairLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 296, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(conteneairLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(MedCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(conteneairLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(PatCombo, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(conteneairLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(DateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(conteneairLayout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(CancelVisi, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(9, 9, 9)
                        .addComponent(UpdateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        conteneairLayout.setVerticalGroup(
            conteneairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(conteneairLayout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(31, 31, 31)
                .addComponent(MedCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(PatCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(DateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(80, 80, 80)
                .addGroup(conteneairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(CancelVisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(UpdateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(69, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(conteneair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(conteneair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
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
//                JOptionPane.showMessageDialog(this,
//                        "Please select all required fields",
//                        "Validation Error",
//                        JOptionPane.ERROR_MESSAGE);
                messageError1();
                return;
            }

            // Parse IDs
            Long medecinId = Long.parseLong(medecinIdStr);
            Long patientId = Long.parseLong(patientIdStr);
            Long currentVisiterId = Long.parseLong(recuprer);

            // Check if appointment exists (excluding current appointment)
            if (visiterDAO.existsAppointment_2(medecinId, patientId, selectedDate, currentVisiterId)) {
//                JOptionPane.showMessageDialog(this,
//                        "An appointment already exists for this doctor and patient on the selected date",
//                        "Duplicate Appointment",
//                        JOptionPane.ERROR_MESSAGE);
                messageError2();
                return;
            }

            // Update the current visiter object
            currentVisiter.setMedecin(medecinDAO.getById(medecinId));
            currentVisiter.setPatient(patientDAO.getById(patientId));
            currentVisiter.setDate(selectedDate);

            // Save changes
            visiterDAO.update(currentVisiter);

            this.hide();
            update.setVisible(true);
            Animator animator = new Animator(4000); // Durée de l'animation (500ms)
            animator.setInterpolator(new SplineInterpolator(1f, 0f, 1f, 1f)); // Courbe d'interpolation
            animator.addTarget(new TimingTargetAdapter() {
                @Override
                public void timingEvent(float fraction) {
                    // Ici, vous pouvez mettre à jour les propriétés de votre fenêtre
                    // en fonction de l'avancement de l'animation, par exemple :
                    update.setOpacity(1 - fraction); // Diminuer l'opacité de la fenêtre
                }

                @Override
                public void end() {
                    // Fermer la fenêtre après la fin de l'animation
                    update.dispose();
                }
            });

            animator.start();
            instant = true;
            this.dispose();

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

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        instant = true;
        this.dispose();
    }//GEN-LAST:event_jLabel2MouseClicked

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
    private com.toedter.calendar.JDateChooser DateVisite;
    private components.combobox.Combobox MedCombo;
    private components.combobox.Combobox PatCombo;
    private components.controls.Button UpdateVisite;
    private components.panel.PanelShadow conteneair;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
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
