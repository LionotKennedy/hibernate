package com.modal.visite;

import com.centremedical.dao.MedecinDAO;
import com.centremedical.dao.PatientDAO;
import com.centremedical.dao.VisiterDAO;
import com.centremedical.model.Visiter;
import components.message.adderror1;
import components.message.adderror2;
import components.message.addsuccess;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import javax.swing.JFrame;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.interpolation.SplineInterpolator;

public final class AddVisite extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static boolean instant;
    addsuccess ajouter = new addsuccess();
    adderror1 error1 = new adderror1();
    adderror2 error2 = new adderror2();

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

        contenair = new components.panel.PanelShadow();
        MedCombo = new components.combobox.Combobox();
        PatCombo = new components.combobox.Combobox();
        DateVisite = new com.toedter.calendar.JDateChooser();
        CancelVisi = new components.controls.ButtonOutLine();
        AjouterVisite = new components.controls.Button();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        contenair.setShadowOpacity(1.0F);
        contenair.setShadowSize(3);

        MedCombo.setLabeText("Code du Medecin");
        MedCombo.setLineColor(new java.awt.Color(153, 0, 153));

        PatCombo.setLabeText("Code du Patient");
        PatCombo.setLineColor(new java.awt.Color(153, 0, 153));

        CancelVisi.setBackground(new java.awt.Color(153, 0, 153));
        CancelVisi.setText("Annuler");
        CancelVisi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CancelVisiActionPerformed(evt);
            }
        });

        AjouterVisite.setBackground(new java.awt.Color(153, 0, 153));
        AjouterVisite.setForeground(new java.awt.Color(255, 255, 255));
        AjouterVisite.setText("Enregstrer");
        AjouterVisite.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                AjouterVisiteActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Ajout visite");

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
            .addGroup(contenairLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(contenairLayout.createSequentialGroup()
                        .addGap(8, 8, 8)
                        .addComponent(CancelVisi, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(AjouterVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 293, Short.MAX_VALUE)
                        .addComponent(MedCombo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(PatCombo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(DateVisite, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(16, 16, 16))
        );
        contenairLayout.setVerticalGroup(
            contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contenairLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(MedCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(PatCombo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(DateVisite, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(44, 44, 44)
                .addGroup(contenairLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CancelVisi, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(AjouterVisite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(81, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(contenair, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(contenair, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(27, Short.MAX_VALUE))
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
//            javax.swing.JOptionPane.showMessageDialog(this,
//                    //                    "Please select all required fields",
//                    "Veuillez remplir le champ nom.",
//                    "Validation Error",
//                    javax.swing.JOptionPane.ERROR_MESSAGE);
            messageError1();
            return;
        }

        // Parse IDs
        Long medecinId = Long.parseLong(medecinIdStr);
        Long patientId = Long.parseLong(patientIdStr);

        // Check if appointment exists
        VisiterDAO visiterDAO = new VisiterDAO(sessionFactory);
        if (visiterDAO.existsAppointment(medecinId, patientId, selectedDate)) {
//            javax.swing.JOptionPane.showMessageDialog(this,
//                    "An appointment already exists for this doctor and patient on the selected date",
//                    "Duplicate Appointment",
//                    javax.swing.JOptionPane.ERROR_MESSAGE);
            messageError2();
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

    private void jLabel2MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel2MouseClicked
        instant = true;
        this.dispose();
    }//GEN-LAST:event_jLabel2MouseClicked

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
    private com.toedter.calendar.JDateChooser DateVisite;
    private components.combobox.Combobox MedCombo;
    private components.combobox.Combobox PatCombo;
    private components.panel.PanelShadow contenair;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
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
