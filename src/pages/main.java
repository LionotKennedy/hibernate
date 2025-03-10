package pages;

import com.centremedical.dao.UserDAO;
import com.centremedical.model.User;
import com.centremedical.util.HibernateUtil;
import components.message.loginerror;
import connexionDB.connexion;
import java.awt.Color;
import java.awt.HeadlessException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import org.jdesktop.animation.timing.Animator;
import org.jdesktop.animation.timing.TimingTargetAdapter;
import org.jdesktop.animation.timing.interpolation.SplineInterpolator;

public final class main extends javax.swing.JFrame {

    public static Connection con = null;
    public static ResultSet resul = null;
    public static PreparedStatement prepare = null;
    static String dataUserLast;
    static String dataUserName;

//    static String email;
//    static String password;
    private final UserDAO userDAO;
    public User user = null;

    loginerror LOGINERROR = new loginerror();

//    Graphics grphcs;
    public main() {
        initComponents();
        this.userDAO = new UserDAO(HibernateUtil.getSessionFactory());
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    }

    public void ControlControl() {
        Connexion.setBackground(new Color(175, 81, 175));
//        button1.setBackground(new Color(36, 0, 70));
    }

    private void messageError() {
        LOGINERROR.setVisible(true);
        Animator animator = new Animator(5000); // Durée de l'animation (500ms)
        animator.setInterpolator(new SplineInterpolator(1f, 0f, 1f, 1f)); // Courbe d'interpolation
        animator.addTarget(new TimingTargetAdapter() {
            @Override
            public void timingEvent(float fraction) {
                // Ici, vous pouvez mettre à jour les propriétés de votre fenêtre
                // en fonction de l'avancement de l'animation, par exemple :
                LOGINERROR.setOpacity(1 - fraction); // Diminuer l'opacité de la fenêtre
            }

            @Override
            public void end() {
                // Fermer la fenêtre après la fin de l'animation
                LOGINERROR.dispose();
            }
        });

        animator.start();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        background1 = new components.loginComponents.Background();
        content = new javax.swing.JPanel();
        Connexion = new components.controls.Button();
        passwordVar = new components.controls_2.PasswordField();
        emailVar = new components.controls_2.TextField();
        jLabel1 = new javax.swing.JLabel();
        titleBar_21 = new components.swing.titlebar.TitleBar_2();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setUndecorated(true);

        Connexion.setBackground(new java.awt.Color(153, 0, 153));
        Connexion.setBorder(null);
        Connexion.setForeground(new java.awt.Color(255, 255, 255));
        Connexion.setText("CONNECTER");
        Connexion.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Connexion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ConnexionActionPerformed(evt);
            }
        });

        passwordVar.setLabelText("Mot de passe");
        passwordVar.setLineColor(new java.awt.Color(153, 0, 153));

        emailVar.setLabelText("Adresse mail");
        emailVar.setLineColor(new java.awt.Color(153, 0, 153));

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("SE CONNECTER");

        javax.swing.GroupLayout contentLayout = new javax.swing.GroupLayout(content);
        content.setLayout(contentLayout);
        contentLayout.setHorizontalGroup(
            contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentLayout.createSequentialGroup()
                .addGroup(contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(contentLayout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 314, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(contentLayout.createSequentialGroup()
                        .addContainerGap(25, Short.MAX_VALUE)
                        .addGroup(contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(emailVar, javax.swing.GroupLayout.PREFERRED_SIZE, 341, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(passwordVar, javax.swing.GroupLayout.PREFERRED_SIZE, 341, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(25, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, contentLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(Connexion, javax.swing.GroupLayout.PREFERRED_SIZE, 263, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(62, 62, 62))
        );
        contentLayout.setVerticalGroup(
            contentLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(contentLayout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(emailVar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(passwordVar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(Connexion, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(176, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout background1Layout = new javax.swing.GroupLayout(background1);
        background1.setLayout(background1Layout);
        background1Layout.setHorizontalGroup(
            background1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(content, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(background1Layout.createSequentialGroup()
                .addComponent(titleBar_21, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        background1Layout.setVerticalGroup(
            background1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(background1Layout.createSequentialGroup()
                .addComponent(titleBar_21, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(content, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(background1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ConnexionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ConnexionActionPerformed

//        page pagex = new page();
//        pagex.setVisible(true);
//        this.setVisible(false);
        // Get input values
        String email = emailVar.getText().trim();
        String password = new String(passwordVar.getPassword());

        email = emailVar.getText().trim();
        password = new String(passwordVar.getPassword());

        // Basic validation
        if (email.isEmpty()) {
            emailVar.setHelperText("Veuillez remplir le champ email.");
            emailVar.grabFocus();
            emailVar.setLineColor(Color.red);
        } else if (password.isEmpty()) {
            passwordVar.setHelperText("Veuillez remplir le champ mot de passe.");
            passwordVar.grabFocus();
            passwordVar.setLineColor(Color.red);
        } else {

            try {
                // Attempt authentication
//                User user = userDAO.authenticate(email, password);
                user = userDAO.authenticate(email, password);

                if (user != null) {
                    RecuperationData();
                    // Login successful
//                    JOptionPane.showMessageDialog(this,
//                            "Login successful!\nWelcome " + user.getPrenom() + " " + user.getNom(),
//                            "Success",
//                            JOptionPane.INFORMATION_MESSAGE);
                    page pagex = new page();
                    pagex.setVisible(true);
                    this.setVisible(false);

                } else {
                    // Login failed
//                    JOptionPane.showMessageDialog(this,
//                            "Invalid email or password",
//                            "Login Failed",
//                            JOptionPane.ERROR_MESSAGE);
                    messageError();

                    // Clear password field
                    passwordVar.setText("");
                }
            } catch (HeadlessException e) {
                JOptionPane.showMessageDialog(this,
                        "Error during login: " + e.getMessage(),
                        "System Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_ConnexionActionPerformed

    public void RecuperationData() {
//        main.dataUser = user.getPrenom();
//        main.dataUser = "Coucou";
        String test = "Ckicki";
        System.out.println(test);

//        user = userDAO.authenticate(email, password);
//
        if (user != null) {
            main.dataUserName = user.getNom();
            main.dataUserLast = user.getPrenom();
//            main.dataUserName = "Coucou";
//            main.dataUserLast = "Caca";
        }
    }

//  *********  RECUPERATION MEDECINS *********
    public String GetTableResult() {
        return dataUserName;
    }
//  *********  ENDING MEDECINS *********

    //  *********  RECUPERATION MEDECINS *********
    public String GetTableResult_2() {
        return dataUserLast;
    }
//  *********  ENDING MEDECINS *********

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        try {
            connexion.LoadConnexion();
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new main().setVisible(true);
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private components.controls.Button Connexion;
    private components.loginComponents.Background background1;
    private javax.swing.JPanel content;
    private components.controls_2.TextField emailVar;
    private javax.swing.JLabel jLabel1;
    private components.controls_2.PasswordField passwordVar;
    private components.swing.titlebar.TitleBar_2 titleBar_21;
    // End of variables declaration//GEN-END:variables

//        this.setLocationRelativeTo(null);
//        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//        con = connexionDB.connexion.connex;
//        ControlControl();
//        String Email = email.getText();
//        char[] Password = password.getPassword();
//
//        if (Email.isEmpty()) {
//            email.setHelperText("Veuillez remplir le champ email.");
//            email.grabFocus();
////             email.setBackground(Color.PINK);
//        } else if (password.getText().isEmpty()) {
//            password.setHelperText("Veuillez remplir le champ mot de passe.");
//            password.grabFocus();
//        } else {
//            try {
//                String request = "SELECT userid, username, useremail FROM users WHERE useremail = ? AND userpassword = ?";
//                prepare = con.prepareStatement(request);
//                prepare.setString(1, Email);
//                prepare.setString(2, new String(Password));
//                ResultSet result = prepare.executeQuery();
//
//                if (result.next()) {
//                    // Email and password are correct
//                    page pagex = new page();
//                    pagex.setVisible(true);
//                    this.setVisible(false);
//                } else {
//                    // Email or password is incorrect
//                    JOptionPane.showMessageDialog(this, "Email ou mot de passe incorrect.", "Erreur de connexion", JOptionPane.ERROR_MESSAGE);
//                }
//            } catch (SQLException ex) {
//                Logger.getLogger(main.class.getName()).log(Level.SEVERE, null, ex);
//            }
//        }
    //        if (email.isEmpty() || password.isEmpty()) {
//            JOptionPane.showMessageDialog(this,
//                    "Please enter both email and password",
//                    "Validation Error",
//                    JOptionPane.ERROR_MESSAGE);
//            return;
//        }
}
