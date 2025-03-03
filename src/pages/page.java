package pages;

import components.Form.form_1;
import components.Form.form_2;
import components.Form.form_3;
import components.Form.form_4;
import components.event.EventMenu;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.awt.Component;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public final class page extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;

    static String dataProject;
    static String dataProjectPat;
    static String dataProjectVisite;
    static String dataProjectVisite_2;
    static String dataProjectVisite_3;

    public page() {
        initComponents();
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        con = connexionDB.connexion.connex;
//        DisplayMed();
//        ControlsButton();
//        ControlsButtonPat();
//        DisplayPat();
//        DisplayVisite();
        ControlsButtonVisite();

        EventMenu event = new EventMenu() {
            @Override
            public void selected(int index) {
                if (index == 0) {
                    showForm(new form_1());
                    System.out.println("0");
                } else if (index == 1) {
                    showForm(new form_2());
                    System.out.println("1");
                } else if (index == 2) {
                    showForm(new form_3());
                    System.out.println("2");
                } else if (index == 3) {
                    showForm(new form_4());
                    System.out.println("3");
                } else {
//                    showForm(new form_2());
                    System.out.println("4");
                    LoginOut();
                }
            }
        };
        menu1.initMenu(event);
        showForm(new form_1());
    }

    private void showForm(Component com) {
        contenair.removeAll();
        contenair.add(com);
        contenair.revalidate();
        contenair.repaint();
    }

    public void LoginOut() {
        if (JOptionPane.showConfirmDialog(null, "Attention vous voulez vraiment quitter ?",
                "Deconnexion", JOptionPane.YES_NO_OPTION) == JOptionPane.OK_OPTION) {
            main Login = new main();
            Login.setVisible(true);
            this.setVisible(false);
        } else {
//            JOptionPane.showMessageDialog(null, "Veullez selectionner l'employe");
            return;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        roundPanel1 = new components.controls.RoundPanel();
        header1 = new components.component.Header();
        menu1 = new components.component.Menu();
        contenair = new components.panel.PanelShadow();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        roundPanel1.setBackground(new java.awt.Color(255, 255, 255));
        roundPanel1.setPreferredSize(new java.awt.Dimension(1371, 730));

        header1.setBackground(new java.awt.Color(255, 255, 255));

        contenair.setLayout(new java.awt.BorderLayout());

        javax.swing.GroupLayout roundPanel1Layout = new javax.swing.GroupLayout(roundPanel1);
        roundPanel1.setLayout(roundPanel1Layout);
        roundPanel1Layout.setHorizontalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(roundPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(menu1, javax.swing.GroupLayout.PREFERRED_SIZE, 196, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(contenair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addComponent(header1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1390, Short.MAX_VALUE)
        );
        roundPanel1Layout.setVerticalGroup(
            roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel1Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(header1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(roundPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(roundPanel1Layout.createSequentialGroup()
                        .addComponent(menu1, javax.swing.GroupLayout.DEFAULT_SIZE, 706, Short.MAX_VALUE)
                        .addGap(8, 8, 8))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, roundPanel1Layout.createSequentialGroup()
                        .addComponent(contenair, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(20, 20, 20))))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(roundPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1390, Short.MAX_VALUE)
                .addGap(0, 0, 0))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(roundPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 776, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

//  *********  RECUPERATION MEDECINS *********
//    public void ControlsButton() {
//        UpdateMed.setEnabled(false);
//        delete_Med.setEnabled(false);
//    }
//  *********  ENDING MEDECINS *********
//  *********  RECUPERATION MEDECINS *********
//    public void Recuperation() {
//        try {
//            int row = Table_Med.getSelectedRow();
//            if (row != -1) { // Vérifier si une ligne est sélectionnée
//                page.dataProject = (Table_Med.getModel().getValueAt(row, 0).toString());
//                // Reste du code de récupération des données
//                String request = "SELECT * FROM medecins WHERE codemed='" + dataProject + "' ";
//                prepare = connex.prepareStatement(request);
//                resul = prepare.executeQuery();
//
//                if (resul.next()) {
//                    String R1 = resul.getString("codemed");
//                    System.out.println(R1);
//                    String R2 = resul.getString("nom_med");
//                    System.out.println(R2);
//                    String R3 = resul.getString("prenom_med");
//                    System.out.println(R3);
//                    String R4 = resul.getString("grade_med");
//                    System.out.println(R4);
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//    }
//  *********  ENDING MEDECINS *********
//  *********  RECUPERATION MEDECINS *********
    public String GetTableResult() {
        return dataProject;
    }
//  *********  ENDING MEDECINS *********

//  *********  RECUPERATION PATIENTS *********
//    public void RecuperationPat() {
//        try {
//            int row = Table_Pat.getSelectedRow();
//            if (row != -1) { // Vérifier si une ligne est sélectionnée
//                page.dataProjectPat = (Table_Pat.getModel().getValueAt(row, 0).toString());
//                // Reste du code de récupération des données
//                String request = "SELECT * FROM patients WHERE codepat='" + dataProjectPat + "' ";
//                prepare = connex.prepareStatement(request);
//                resul = prepare.executeQuery();
//
//                if (resul.next()) {
//                    String R1 = resul.getString("codepat");
//                    System.out.println(R1);
//                    String R2 = resul.getString("nom_pat");
//                    System.out.println(R2);
//                    String R3 = resul.getString("prenom_pat");
//                    System.out.println(R3);
//                    String R4 = resul.getString("sexe_pat");
//                    System.out.println(R4);
//                    String R5 = resul.getString("adresse_pat");
//                    System.out.println(R5);
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//    }
//  *********  ENDING PATIENT *********
//  *********  RECUPERATION PATIENTS *********
    public String GetTableResultPat() {
        return dataProjectPat;
    }
//  *********  ENDING PATIENTS *********

//  *********  RECUPERATION MEDECINS *********
//    public void ControlsButtonPat() {
//        UpdatePatbtn.setEnabled(false);
//        DeletePat.setEnabled(false);
//    }
//  *********  ENDING MEDECINS *********
//  *********  RECUPERATION VISITERS *********
//    public void RecuperatioVisiters() {
//        try {
//            int row = TableVisiter.getSelectedRow();
//            if (row != -1) { // Vérifier si une ligne est sélectionnée
//                page.dataProjectVisite = (TableVisiter.getModel().getValueAt(row, 0).toString());
//                page.dataProjectVisite_2 = (TableVisiter.getModel().getValueAt(row, 1).toString());
//                page.dataProjectVisite_3 = (TableVisiter.getModel().getValueAt(row, 2).toString());
//                // Reste du code de récupération des données
//                String request = "SELECT * FROM visiters WHERE codemed='" + dataProjectVisite + "' AND codepat='" + dataProjectVisite_2 + "' AND date_visite='" + dataProjectVisite_3 + "' ";
////                String request2 = "SELECT * FROM visiters WHERE  date_visite='" + dataProjectVisite_3 + "' ";
//                prepare = connex.prepareStatement(request);
////                prepare = connex.prepareStatement(request2);
//                resul = prepare.executeQuery();
//
//                if (resul.next()) {
//                    String R1 = resul.getString("codemed");
//                    System.out.println(R1);
//                    String R2 = resul.getString("codepat");
//                    System.out.println(R2);
//                    String R3 = resul.getString("date_visite");
//                    System.out.println(R3);
//                }
//            }
//
//        } catch (SQLException e) {
//            System.out.println(e);
//        }
//    }
//  *********  ENDING VISITERS *********
//  *********  RECUPERATION VISITERS *********
    public String GetTableResultVisite() {
        return dataProjectVisite;
    }
//  *********  ENDING VISITERS *********

//  *********  RECUPERATION VISITERS 2 *********
    public String GetTableResultVisite_2() {
        return dataProjectVisite_2;
    }
//  *********  ENDING VISITERS *********

//  *********  RECUPERATION VISITERS 2 *********
    public String GetTableResultVisite_3() {
        return dataProjectVisite_3;
    }
//  *********  ENDING VISITERS *********

//  *********  RECUPERATION MEDECINS *********
    public void ControlsButtonVisite() {
//        UpdateVisite.setEnabled(false);
//        DeleteVisite.setEnabled(false);
    }
//  *********  ENDING MEDECINS *********

///  *********  ENDING PATIENTS *********
//
///  *********  ENDING PATIENTS *********
///  *********  ENDING VISITE *********
///  *********  ENDING VISITE *********
///  *********  ENDING VISITE *********
//  *********  ENDING PATIENTS *********
////  *********  DISPLAY MEDECINS *********
//    public final void DisplayMed() {
//        try {
//            String request = "SELECT codemed AS \"CODE\",nom_med AS \"NOM\",prenom_med AS \"PRENOM\",grade_med AS \"GRADE\" FROM medecins ORDER BY codemed ASC";
//            prepare = connex.prepareStatement(request);
//            resul = prepare.executeQuery();
//            Table_Med.setModel(DbUtils.resultSetToTableModel(resul));
//        } catch (SQLException ex) {
//            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
////  *********  ENDING MEDECINS *********
//  *********  DISPLAY PATIENTS *********
//    public final void DisplayPat() {
//        try {
//            String request = "SELECT codepat AS \"CODE\",nom_pat AS \"NOM\",prenom_pat AS \"PRENOM\",sexe_pat AS \"SEX\",adresse_pat AS \"ADRESSE\" FROM patients ORDER BY codepat ASC";
//            prepare = connex.prepareStatement(request);
//            resul = prepare.executeQuery();
//            Table_Pat.setModel(DbUtils.resultSetToTableModel(resul));
//        } catch (SQLException ex) {
//            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//  *********  ENDING MEDECINS *********
//  *********  DISPLAY VISITERS *********
//    public final void DisplayVisite() {
//        try {
//            String request = "SELECT codemed AS \"CODE MEDECINS\",codepat AS \"CODE PATIENTS\",date_visite AS \"DATE DE VISITE\" FROM visiters ORDER BY codevis ASC";
//            prepare = connex.prepareStatement(request);
//            resul = prepare.executeQuery();
//            TableVisiter.setModel(DbUtils.resultSetToTableModel(resul));
//        } catch (SQLException ex) {
//            Logger.getLogger(page.class.getName()).log(Level.SEVERE, null, ex);
//        }
//    }
//  *********  ENDING VISITERS *********
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new page().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private components.panel.PanelShadow contenair;
    private components.component.Header header1;
    private components.component.Menu menu1;
    private components.controls.RoundPanel roundPanel1;
    // End of variables declaration//GEN-END:variables
}
