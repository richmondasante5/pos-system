
package pos.system;

import com.placeholder.PlaceHolder;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;


public class AddBusiness extends javax.swing.JFrame {

    Connection con= null;
    ResultSet rs= null;
    PreparedStatement pst = null;
    public AddBusiness() {
        initComponents();
        date.setVisible(Boolean.FALSE);
        this.setLocationRelativeTo(null);
        regDate();
        Icon();
        con=DBConnectionFactory.getDBConnect();
        
        PlaceHolder holder= new PlaceHolder(addressTxt, "Digital Address...");
    }
    
    private void regDate(){
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
       String regdate=s.format(d);
       date.setText(regdate);
    }

    private void Icon() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("logo.jpeg")));
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel6 = new javax.swing.JPanel();
        jLabel60 = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        saveComp = new javax.swing.JButton();
        addressTxt = new javax.swing.JTextField();
        phoneTxt = new javax.swing.JTextField();
        mailTxt = new javax.swing.JTextField();
        nameTxt = new javax.swing.JTextField();
        jLabel64 = new javax.swing.JLabel();
        location = new javax.swing.JTextField();
        date = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Business Registration Form");
        setMinimumSize(new java.awt.Dimension(440, 334));
        setResizable(false);
        getContentPane().setLayout(null);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "SHOP DATA", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.ABOVE_TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel6.setForeground(new java.awt.Color(255, 255, 255));
        jPanel6.setMinimumSize(new java.awt.Dimension(600, 460));
        jPanel6.setLayout(null);

        jLabel60.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel60.setText("Address");
        jPanel6.add(jLabel60);
        jLabel60.setBounds(20, 70, 110, 30);

        jLabel61.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel61.setText("Phone");
        jPanel6.add(jLabel61);
        jLabel61.setBounds(20, 150, 110, 30);

        jLabel62.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel62.setText("E-mail");
        jPanel6.add(jLabel62);
        jLabel62.setBounds(30, 190, 100, 30);

        jLabel63.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel63.setText("Business Name");
        jPanel6.add(jLabel63);
        jLabel63.setBounds(30, 30, 100, 30);

        saveComp.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        saveComp.setText("Save");
        saveComp.setToolTipText("Save");
        saveComp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveCompActionPerformed(evt);
            }
        });
        jPanel6.add(saveComp);
        saveComp.setBounds(210, 230, 120, 40);

        addressTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                addressTxtKeyPressed(evt);
            }
        });
        jPanel6.add(addressTxt);
        addressTxt.setBounds(140, 70, 270, 30);

        phoneTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                phoneTxtKeyPressed(evt);
            }
        });
        jPanel6.add(phoneTxt);
        phoneTxt.setBounds(140, 150, 270, 30);

        mailTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                mailTxtKeyPressed(evt);
            }
        });
        jPanel6.add(mailTxt);
        mailTxt.setBounds(140, 190, 270, 30);

        nameTxt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                nameTxtKeyPressed(evt);
            }
        });
        jPanel6.add(nameTxt);
        nameTxt.setBounds(140, 30, 270, 30);

        jLabel64.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel64.setText("Location");
        jPanel6.add(jLabel64);
        jLabel64.setBounds(30, 110, 100, 30);

        location.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                locationActionPerformed(evt);
            }
        });
        location.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                locationKeyPressed(evt);
            }
        });
        jPanel6.add(location);
        location.setBounds(140, 110, 270, 30);

        getContentPane().add(jPanel6);
        jPanel6.setBounds(0, 0, 440, 340);

        date.setText("date");
        getContentPane().add(date);
        date.setBounds(10, 280, 70, 20);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void saveCompActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveCompActionPerformed
        compCreate();
    }//GEN-LAST:event_saveCompActionPerformed

    private void phoneTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_phoneTxtKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            compCreate();
        }
    }//GEN-LAST:event_phoneTxtKeyPressed

    private void mailTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_mailTxtKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            compCreate();
        }
    }//GEN-LAST:event_mailTxtKeyPressed

    private void nameTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_nameTxtKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            compCreate();
        }
    }//GEN-LAST:event_nameTxtKeyPressed

    private void addressTxtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_addressTxtKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
           compCreate();
        }
    }//GEN-LAST:event_addressTxtKeyPressed

    private void locationKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_locationKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_locationKeyPressed

    private void locationActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_locationActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_locationActionPerformed

    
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
            java.util.logging.Logger.getLogger(AddBusiness.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(AddBusiness.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(AddBusiness.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(AddBusiness.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new AddBusiness().setVisible(Boolean.TRUE);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField addressTxt;
    private javax.swing.JLabel date;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JTextField location;
    private javax.swing.JTextField mailTxt;
    private javax.swing.JTextField nameTxt;
    private javax.swing.JTextField phoneTxt;
    private javax.swing.JButton saveComp;
    // End of variables declaration//GEN-END:variables

    
    private void compCreate(){
        if("".equals(nameTxt.getText())||"".equals(location.getText())|| "".equals(addressTxt.getText())||
                "".equals(phoneTxt.getText())|| "".equals(mailTxt.getText())){
                JOptionPane.showMessageDialog(null, "Fill all fields");
            }else{
                if (JOptionPane.showConfirmDialog(null,
                "Do you want to continue?", "Really saving?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                    try{
                        String query="insert into settings "
                                + "(company_name, company_address, company_phone, email, RegDate, location) values(?,?,?,?,?,?)";
                        pst=con.prepareStatement(query);
                        pst.setString(1, nameTxt.getText());
                        pst.setString(2, addressTxt.getText());
                        pst.setString(3, phoneTxt.getText());
                        pst.setString(4, mailTxt.getText());
                        pst.setString(5, date.getText());
                        pst.setString(6, location.getText());
                        pst.execute();
                        
                        JOptionPane.showMessageDialog(null, "New company created successfully");
                        AdminRegistration register= new AdminRegistration();
                        register.setVisible(Boolean.TRUE);
                        this.dispose();
                    }catch(HeadlessException | SQLException Ex){

                        JOptionPane.showMessageDialog(null, Ex);
                    }

             }
        }
    }


}
