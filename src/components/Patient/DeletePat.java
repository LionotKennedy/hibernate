package components.Patient;

import components.Form.form_3;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JFrame;
//import pages.page;

public final class DeletePat extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static boolean instant;

    public DeletePat() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        con = connexionDB.connexion.connex;
        RecuperationData();
        instant = false;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Contenaire = new components.controls.PanelRound();
        annulerSup = new components.controls.ButtonOutLine();
        Comf = new components.controls.ButtonOutLine();
        jLabel1 = new javax.swing.JLabel();
        dataSuppr = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        annulerSup.setBackground(new java.awt.Color(102, 102, 102));
        annulerSup.setText("Cancel");
        annulerSup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                annulerSupActionPerformed(evt);
            }
        });

        Comf.setBackground(new java.awt.Color(204, 0, 0));
        Comf.setText("OK");
        Comf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComfActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Are you sure to delete this data :");

        dataSuppr.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N

        javax.swing.GroupLayout ContenaireLayout = new javax.swing.GroupLayout(Contenaire);
        Contenaire.setLayout(ContenaireLayout);
        ContenaireLayout.setHorizontalGroup(
            ContenaireLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(ContenaireLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(annulerSup, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(Comf, javax.swing.GroupLayout.PREFERRED_SIZE, 84, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(ContenaireLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(dataSuppr, javax.swing.GroupLayout.PREFERRED_SIZE, 86, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );
        ContenaireLayout.setVerticalGroup(
            ContenaireLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, ContenaireLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(ContenaireLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(dataSuppr, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED, 36, Short.MAX_VALUE)
                .addGroup(ContenaireLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(annulerSup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Comf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Contenaire, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(Contenaire, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public boolean isInstant() {
        return instant;
    }

    public void RecuperationData() {
        try {
            form_3 information = new form_3();
            information.ControlsButtonPat();
            String recuprer = information.GetTableResultPat();
            String request = "SELECT * FROM patients WHERE codepat ='" + recuprer + "' ";
            prepare = con.prepareStatement(request);
            resul = prepare.executeQuery();
            if (resul.next()) {
                String A1 = resul.getString("codepat");
                dataSuppr.setText(A1);

            }
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(DeletePat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

    }

    private void annulerSupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_annulerSupActionPerformed
        instant = true;
        this.dispose();
    }//GEN-LAST:event_annulerSupActionPerformed

    private void ComfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComfActionPerformed
        String A1 = dataSuppr.getText();
        System.out.println(A1);
        if (A1.length() != 0) {
            try {
                String request = "DELETE FROM patients WHERE codepat = '" + A1 + "'";
                prepare = con.prepareStatement(request);
                prepare.execute();
                this.hide();
                instant = true;
                this.dispose();
            } catch (SQLException ex) {
                java.util.logging.Logger.getLogger(DeletePat.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        }
    }//GEN-LAST:event_ComfActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new DeletePat().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private components.controls.ButtonOutLine Comf;
    private components.controls.PanelRound Contenaire;
    private components.controls.ButtonOutLine annulerSup;
    private javax.swing.JLabel dataSuppr;
    private javax.swing.JLabel jLabel1;
    // End of variables declaration//GEN-END:variables
}
