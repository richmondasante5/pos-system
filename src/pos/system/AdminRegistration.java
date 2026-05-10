
package pos.system;

import java.awt.Image;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.io.File;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;


public class AdminRegistration extends javax.swing.JFrame {

   Connection con= null;
    ResultSet rs= null;
    PreparedStatement pst = null;
    public AdminRegistration() {
        initComponents();
        this.setLocationRelativeTo(null);
        jPanel9.setVisible(Boolean.FALSE);
        notify.setVisible(Boolean.FALSE);
        Icon();
        con=DBConnectionFactory.getDBConnect();
        idGenerator();
        imgBgPanel.setVisible(Boolean.FALSE);
        upload.setVisible(Boolean.FALSE);
        
    }
    private void Icon() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("logo.jpeg")));
    }
    
     //checking if USERID exists
    private void userID_Check(){
        try{
            String query="select userid from user where userid=?";
            pst=con.prepareStatement(query);
            pst.setString(1, userID.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                idGenerator();
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
            
        }
    
    }

    private void idGenerator(){
        
        //GENERATING AUTOMATIC CODE FOR USER

            String contain="123456789";
            Random rand = new Random();
            StringBuilder sb= new StringBuilder(9);
            for(int i=0; i<=4; i++){
                sb.append(contain.charAt(rand.nextInt(contain.length())));
            }

            String random=sb.toString();
            userID.setText(random);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel14 = new javax.swing.JPanel();
        name = new javax.swing.JTextField();
        userPHONE = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        saveUser = new javax.swing.JButton();
        upload = new javax.swing.JButton();
        userGENDER = new javax.swing.JComboBox<>();
        imgBgPanel = new javax.swing.JPanel();
        photo = new javax.swing.JLabel();
        pasd1 = new javax.swing.JLabel();
        pasd2 = new javax.swing.JLabel();
        conf = new javax.swing.JPasswordField();
        userPASSWORD = new javax.swing.JPasswordField();
        notify = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        userDOB = new com.toedter.calendar.JDateChooser();
        jPanel9 = new javax.swing.JPanel();
        usp = new javax.swing.JTextField();
        PATH = new javax.swing.JTextField();
        userID = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Admin Registration Form");
        setMinimumSize(new java.awt.Dimension(537, 493));
        setResizable(false);
        getContentPane().setLayout(null);

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "ADMINISTRATOR", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.ABOVE_TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel14.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jPanel14MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jPanel14MouseExited(evt);
            }
        });
        jPanel14.setLayout(null);

        name.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nameKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                nameKeyTyped(evt);
            }
        });
        jPanel14.add(name);
        name.setBounds(150, 50, 280, 30);

        userPHONE.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                userPHONEKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                userPHONEKeyTyped(evt);
            }
        });
        jPanel14.add(userPHONE);
        userPHONE.setBounds(150, 170, 280, 30);

        jLabel28.setBackground(new java.awt.Color(255, 255, 255));
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel28.setText("Gender");
        jPanel14.add(jLabel28);
        jLabel28.setBounds(90, 130, 50, 30);

        jLabel29.setBackground(new java.awt.Color(255, 255, 255));
        jLabel29.setForeground(new java.awt.Color(51, 51, 51));
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel29.setText("Phone");
        jPanel14.add(jLabel29);
        jLabel29.setBounds(60, 170, 80, 30);

        jLabel30.setBackground(new java.awt.Color(255, 255, 255));
        jLabel30.setForeground(new java.awt.Color(51, 51, 51));
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel30.setText("Date of Birth");
        jPanel14.add(jLabel30);
        jLabel30.setBounds(40, 90, 100, 30);

        jLabel31.setBackground(new java.awt.Color(255, 255, 255));
        jLabel31.setForeground(new java.awt.Color(51, 51, 51));
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel31.setText("Full Name");
        jPanel14.add(jLabel31);
        jLabel31.setBounds(80, 50, 60, 20);

        saveUser.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        saveUser.setText("Save");
        saveUser.setToolTipText("Save");
        saveUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveUserActionPerformed(evt);
            }
        });
        jPanel14.add(saveUser);
        saveUser.setBounds(240, 320, 120, 40);

        upload.setBackground(new java.awt.Color(204, 204, 204));
        upload.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        upload.setText("Upload Image");
        upload.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                uploadActionPerformed(evt);
            }
        });
        jPanel14.add(upload);
        upload.setBounds(450, 180, 110, 22);

        userGENDER.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));
        userGENDER.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                userGENDERActionPerformed(evt);
            }
        });
        jPanel14.add(userGENDER);
        userGENDER.setBounds(150, 130, 280, 30);

        imgBgPanel.setBackground(new java.awt.Color(204, 204, 204));
        imgBgPanel.setLayout(null);

        photo.setBackground(new java.awt.Color(204, 204, 204));
        photo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        imgBgPanel.add(photo);
        photo.setBounds(0, 0, 80, 130);

        jPanel14.add(imgBgPanel);
        imgBgPanel.setBounds(470, 40, 90, 130);

        pasd1.setBackground(new java.awt.Color(255, 255, 255));
        pasd1.setForeground(new java.awt.Color(51, 51, 51));
        pasd1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pasd1.setText("Confirm");
        jPanel14.add(pasd1);
        pasd1.setBounds(80, 250, 60, 30);

        pasd2.setBackground(new java.awt.Color(255, 255, 255));
        pasd2.setForeground(new java.awt.Color(51, 51, 51));
        pasd2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        pasd2.setText("Password");
        jPanel14.add(pasd2);
        pasd2.setBounds(20, 210, 120, 30);

        conf.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                confMouseMoved(evt);
            }
        });
        conf.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                confMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                confMouseExited(evt);
            }
        });
        conf.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                confKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                confKeyTyped(evt);
            }
        });
        jPanel14.add(conf);
        conf.setBounds(150, 260, 280, 30);

        userPASSWORD.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                userPASSWORDKeyPressed(evt);
            }
        });
        jPanel14.add(userPASSWORD);
        userPASSWORD.setBounds(150, 210, 280, 30);

        notify.setBackground(new java.awt.Color(0, 0, 0));
        notify.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("password must be at ");
        notify.add(jLabel2);
        jLabel2.setBounds(10, 10, 120, 14);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText(" least 6 character");
        notify.add(jLabel1);
        jLabel1.setBounds(10, 30, 120, 14);

        jPanel14.add(notify);
        notify.setBounds(350, 370, 140, 50);
        jPanel14.add(userDOB);
        userDOB.setBounds(150, 90, 280, 30);

        getContentPane().add(jPanel14);
        jPanel14.setBounds(0, 0, 570, 510);

        jPanel9.setBackground(new java.awt.Color(0, 0, 0));
        jPanel9.setLayout(null);

        usp.setEditable(false);
        usp.setBackground(new java.awt.Color(255, 0, 0));
        usp.setForeground(new java.awt.Color(255, 255, 255));
        usp.setText("usp");
        jPanel9.add(usp);
        usp.setBounds(10, 10, 30, 20);

        PATH.setBackground(new java.awt.Color(204, 0, 0));
        PATH.setForeground(new java.awt.Color(255, 255, 255));
        jPanel9.add(PATH);
        PATH.setBounds(50, 10, 30, 20);

        userID.setBackground(new java.awt.Color(255, 0, 0));
        userID.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        userID.setForeground(new java.awt.Color(255, 255, 255));
        userID.setText("userid");
        jPanel9.add(userID);
        userID.setBounds(90, 10, 70, 20);

        getContentPane().add(jPanel9);
        jPanel9.setBounds(10, 380, 180, 40);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void userGENDERActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userGENDERActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_userGENDERActionPerformed

    private void uploadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_uploadActionPerformed
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setCurrentDirectory(new File(System.getProperty("user.home")));
        FileNameExtensionFilter filter = new FileNameExtensionFilter("*.IMAGE", "jpg","gif","png");
        fileChooser.addChoosableFileFilter(filter);
        int result = fileChooser.showSaveDialog(null);
        if(result == JFileChooser.APPROVE_OPTION){
            File selectedFile = fileChooser.getSelectedFile();
            String path = selectedFile.getAbsolutePath();
            photo.setIcon(ResizeImage(path));
            s = path;
            PATH.setText(s);
            
        }else if(result == JFileChooser.CANCEL_OPTION){
            fileChooser.setVisible(Boolean.FALSE);
        }
    }//GEN-LAST:event_uploadActionPerformed

    private void saveUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveUserActionPerformed
        userReg();
    }//GEN-LAST:event_saveUserActionPerformed

    private void userPHONEKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_userPHONEKeyTyped
       char c= evt.getKeyChar();
       if(Character.isLetter(c) && !evt.isAltDown()){
           evt.consume();
       }
    }//GEN-LAST:event_userPHONEKeyTyped

    private void userPHONEKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_userPHONEKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            userReg();
        }
    }//GEN-LAST:event_userPHONEKeyPressed

    private void nameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nameKeyTyped
        char c= evt.getKeyChar();
        if(Character.isLetter(c) || Character.isWhitespace(c)){
        
        }else{
            evt.consume();
        }
    }//GEN-LAST:event_nameKeyTyped

    private void nameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nameKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            userReg();
        }
    }//GEN-LAST:event_nameKeyPressed

    private void userPASSWORDKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_userPASSWORDKeyPressed
       if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            userReg();
        }
    }//GEN-LAST:event_userPASSWORDKeyPressed

    private void confKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_confKeyTyped
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            userReg();
        }
    }//GEN-LAST:event_confKeyTyped

    private void confMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_confMouseMoved
       
    }//GEN-LAST:event_confMouseMoved

    private void confMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_confMouseEntered
         //notify.show();
    }//GEN-LAST:event_confMouseEntered

    private void confMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_confMouseExited
        // notify.hide
    }//GEN-LAST:event_confMouseExited

    private void jPanel14MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel14MouseEntered
         notify.setVisible(Boolean.TRUE);
    }//GEN-LAST:event_jPanel14MouseEntered

    private void jPanel14MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jPanel14MouseExited
        notify.setVisible(Boolean.FALSE);
    }//GEN-LAST:event_jPanel14MouseExited

    private void confKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_confKeyPressed
         if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            userReg();
        }
    }//GEN-LAST:event_confKeyPressed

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
            java.util.logging.Logger.getLogger(AdminRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AdminRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AdminRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AdminRegistration.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AdminRegistration().setVisible(Boolean.TRUE);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField PATH;
    private javax.swing.JPasswordField conf;
    private javax.swing.JPanel imgBgPanel;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JTextField name;
    private javax.swing.JPanel notify;
    private javax.swing.JLabel pasd1;
    private javax.swing.JLabel pasd2;
    private javax.swing.JLabel photo;
    private javax.swing.JButton saveUser;
    private javax.swing.JButton upload;
    private com.toedter.calendar.JDateChooser userDOB;
    private javax.swing.JComboBox<String> userGENDER;
    private javax.swing.JTextField userID;
    private javax.swing.JPasswordField userPASSWORD;
    private javax.swing.JTextField userPHONE;
    private javax.swing.JTextField usp;
    // End of variables declaration//GEN-END:variables
    String s;// 
    
    UserLogin loginUser= new UserLogin();
    private void userReg(){
        if("".equals(name.getText())||"".equals(String.valueOf(userPASSWORD.getPassword()))||
              "".equals(String.valueOf(conf.getPassword())) ||"".equals(userPHONE.getText())
               ){
            JOptionPane.showMessageDialog(null, "Fields cannot be empty");
        }else if("".equals(((JTextField)userDOB.getDateEditor().getUiComponent()).getText())){
            JOptionPane.showMessageDialog(null, "Select date of Birth");
        }else if(String.valueOf(userPASSWORD.getPassword()).length()<6){
            JOptionPane.showMessageDialog(null, "Password must be at least 6 characters");
        }else if(!String.valueOf(userPASSWORD.getPassword()).equals(String.valueOf(conf.getPassword()))){
            JOptionPane.showMessageDialog(null, "Password do not match");
        }else{
        
            if (JOptionPane.showConfirmDialog(null,
                "Do you want to save?", "Really Saving?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                String gen = (String)userGENDER.getSelectedItem();// Item selected for gender
                String post ="Admin";
                
                try{
                    //InputStream is = new FileInputStream(new File(s));
                    String query="insert into user (fullname, dob, phone, position, userid, password, gender) values(?,?,?,?,?,?,?)";
                    pst=con.prepareStatement(query);
                    pst.setString(1, name.getText());
                    pst.setString(2, ((JTextField)userDOB.getDateEditor().getUiComponent()).getText());
                    pst.setString(3, userPHONE.getText());
                    pst.setString(4, post);
                    //pst.setBlob(5,  is);
                    pst.setString(5, userID.getText());
                    pst.setString(6, String.valueOf(conf.getPassword()));
                    pst.setString(7, userGENDER.getSelectedItem().toString());
                    pst.execute();
                    JOptionPane.showMessageDialog(null, "Successful \r\n \r\n User ID: "+ userID.getText());
                    this.dispose();
                    loginUser.setVisible(true);
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
            }
        }
    }
    //Methode To Resize The ImageIcon
    public ImageIcon ResizeImage(String imgPath){
        ImageIcon MyImage = new ImageIcon(imgPath);
        Image img = MyImage.getImage();
        Image newImage = img.getScaledInstance(photo.getWidth(), photo.getHeight(),Image.SCALE_SMOOTH);
        ImageIcon image = new ImageIcon(newImage);
        return image;
    }
}
