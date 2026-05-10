
package pos.system;

import com.placeholder.PlaceHolder;
import java.awt.Toolkit;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;


public class PasswordChange extends javax.swing.JFrame {
    Connection con= null;
    ResultSet rs= null;
    PreparedStatement pst = null;
    public PasswordChange() {
        initComponents();
        Icon();
        this.setLocationRelativeTo(null);
        con=DBConnectionFactory.getDBConnect();
        PlaceHolder hold=new PlaceHolder(idfilter, "Enter User ID...");
    }
    
    private void Icon() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("logo.jpeg")));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        position = new javax.swing.JTextField();
        usrcontact = new javax.swing.JTextField();
        name = new javax.swing.JTextField();
        idfilter = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        oldPsd = new javax.swing.JPasswordField();
        jLabel8 = new javax.swing.JLabel();
        newpsdField = new javax.swing.JPasswordField();
        confirm = new javax.swing.JPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Change Password");
        setMinimumSize(new java.awt.Dimension(422, 448));
        setResizable(false);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Password Change", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.ABOVE_TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel1.setLayout(null);

        position.setEditable(false);
        position.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.add(position);
        position.setBounds(110, 180, 250, 30);

        usrcontact.setEditable(false);
        usrcontact.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.add(usrcontact);
        usrcontact.setBounds(110, 140, 250, 30);

        name.setEditable(false);
        name.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.add(name);
        name.setBounds(110, 100, 250, 30);

        idfilter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                idfilterKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                idfilterKeyTyped(evt);
            }
        });
        jPanel1.add(idfilter);
        idfilter.setBounds(110, 60, 250, 30);

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel1.setText("Confirm");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(20, 300, 80, 30);

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("User ID");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(20, 66, 80, 20);

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("Contact");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(20, 136, 80, 30);

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel4.setText("Position");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(20, 176, 80, 30);

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jButton1.setText("Save ");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton1);
        jButton1.setBounds(160, 340, 140, 40);

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("New Password");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(20, 256, 80, 30);

        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel7.setText("Old Password");
        jPanel1.add(jLabel7);
        jLabel7.setBounds(20, 216, 80, 30);
        jPanel1.add(oldPsd);
        oldPsd.setBounds(110, 220, 250, 30);

        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel8.setText("Name");
        jPanel1.add(jLabel8);
        jLabel8.setBounds(20, 96, 80, 30);
        jPanel1.add(newpsdField);
        newpsdField.setBounds(110, 260, 250, 30);
        jPanel1.add(confirm);
        confirm.setBounds(110, 300, 250, 30);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 420, 450);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void idfilterKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_idfilterKeyTyped
        
    }//GEN-LAST:event_idfilterKeyTyped

    private void idfilterKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_idfilterKeyReleased
       try{
            String query="select * from user where userid=?";
            pst=con.prepareStatement(query);
            pst.setString(1, idfilter.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                String Username=rs.getString("fullname");
                String contact=rs.getString("phone");
                String post=rs.getString("position");
               
                name.setText(Username);
                usrcontact.setText(contact);
                position.setText(post);
                
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }//GEN-LAST:event_idfilterKeyReleased

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
       changePsd();
       
    }//GEN-LAST:event_jButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(PasswordChange.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(PasswordChange.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(PasswordChange.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(PasswordChange.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new PasswordChange().setVisible(Boolean.TRUE);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPasswordField confirm;
    private javax.swing.JTextField idfilter;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField name;
    private javax.swing.JPasswordField newpsdField;
    private javax.swing.JPasswordField oldPsd;
    private javax.swing.JTextField position;
    private javax.swing.JTextField usrcontact;
    // End of variables declaration//GEN-END:variables
    
    
    private void changePsd(){
        String oldPassword=String.valueOf(oldPsd.getPassword());
        String newPassword=String.valueOf(newpsdField.getPassword());
        String rePassword=String.valueOf(confirm.getPassword());
                
        if("".equals(oldPassword)|| "".equals(newPassword) ||"".equals(confirm)){
            JOptionPane.showMessageDialog(null, "Fields cannot be empty");
        }else if(!rePassword.matches(newPassword)){
            JOptionPane.showMessageDialog(null, "Password do not match");
        }else if(newPassword.length()<6){
            JOptionPane.showMessageDialog(null, "Password must be more than 5 characters");
        }else{
            try{
                String query="select * from user where userid=?";
                pst=con.prepareStatement(query);
                pst.setString(1, idfilter.getText());
                rs=pst.executeQuery();
                if(rs.next()){
                    String dbOldpass=rs.getString("password");
                    if(!dbOldpass.equals(oldPassword)){
                        JOptionPane.showMessageDialog(null, "Invalid Old Password");
                    }else if(dbOldpass.equals(newPassword)){
                        JOptionPane.showMessageDialog(null, "Old and new password cannot be the same");
                    }else{
                        if (JOptionPane.showConfirmDialog(null,
                            "Do you want to save?", "Really Saving?",
                            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){

                            try{
                                String updateUser="update user set password=? where userid=?";
                                pst=con.prepareStatement(updateUser);
                                pst.setString(1, newPassword);
                                pst.setString(2, idfilter.getText());
                                pst.execute();
                                JOptionPane.showMessageDialog(null, "Password updated successfully");
                                this.dispose();

                            }catch(Exception ex){
                                JOptionPane.showMessageDialog(null, ex);
                            }
                        }
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "Invalid User ID");
                }
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }
   
}
