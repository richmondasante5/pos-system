
package pos.system;

import java.awt.Cursor;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import static javax.swing.JFrame.EXIT_ON_CLOSE;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import static javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE;


public class UserLogin extends javax.swing.JFrame {
    Connection con;
    ResultSet rs;
    PreparedStatement pst;
  
    public UserLogin() {
        con=DBConnectionFactory.getDBConnect();
        initComponents();
        Icon();
        showDate();
        showTime();
        close();
        jPanel4.setVisible(Boolean.FALSE);
        sys_check();
    }

    private void Icon() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("logo.jpeg")));
    }
    
    private void mainDate(){
        Format formatter = new SimpleDateFormat("EEEE, dd MMMM, yyyy");
        String today = formatter.format(new Date());
        //date_Time.setText(today);
        //System.out.println("Today : " + today);
    
    }
    
    //date and time
    final void showDate() {
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
       date.setText(s.format(d));
       
    }

    final void showTime() {
        new Timer(0, (ActionEvent e) -> {
            Date d = new Date();
            SimpleDateFormat s = new SimpleDateFormat("hh:mm aa");
           time.setText(s.format(d));
        }).start();
    }
    // for window close click evt
    private void close(){
        this.addWindowListener(new java.awt.event.WindowAdapter() {
        @Override
        public void windowClosing(java.awt.event.WindowEvent windowEvent) {
            if (JOptionPane.showConfirmDialog(null, 
                "Closing this window?", "Close Window?", 
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                setDefaultCloseOperation(EXIT_ON_CLOSE);
            }else{
                setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
            }
        }
    });
    
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        loginBtn = new javax.swing.JButton();
        my_user_id = new javax.swing.JTextField();
        forgot = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        password = new javax.swing.JPasswordField();
        jLabel3 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        time = new javax.swing.JLabel();
        date = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("User Login Form");
        setMinimumSize(new java.awt.Dimension(642, 379));
        setResizable(false);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(null);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(null);

        jLabel11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/dash_img.jpg"))); // NOI18N
        jPanel3.add(jLabel11);
        jLabel11.setBounds(0, -20, 260, 300);

        jPanel1.add(jPanel3);
        jPanel3.setBounds(0, 100, 270, 270);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, new java.awt.Color(204, 204, 204), new java.awt.Color(204, 204, 204), new java.awt.Color(204, 204, 204), new java.awt.Color(204, 204, 204)));
        jPanel2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jPanel2KeyPressed(evt);
            }
        });
        jPanel2.setLayout(null);

        loginBtn.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        loginBtn.setText("Login");
        loginBtn.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                loginBtnMouseMoved(evt);
            }
        });
        loginBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                loginBtnActionPerformed(evt);
            }
        });
        jPanel2.add(loginBtn);
        loginBtn.setBounds(140, 180, 150, 40);

        my_user_id.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        my_user_id.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                my_user_idKeyPressed(evt);
            }
        });
        jPanel2.add(my_user_id);
        my_user_id.setBounds(90, 80, 240, 30);

        forgot.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        forgot.setText("Forgot Password");
        forgot.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                forgotMouseMoved(evt);
            }
        });
        forgot.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                forgotMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                forgotMouseExited(evt);
            }
        });
        forgot.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                forgotActionPerformed(evt);
            }
        });
        jPanel2.add(forgot);
        forgot.setBounds(130, 240, 180, 30);

        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/Lock_25px.png"))); // NOI18N
        jPanel2.add(jLabel6);
        jLabel6.setBounds(180, 40, 40, 30);

        password.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                passwordActionPerformed(evt);
            }
        });
        password.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                passwordKeyPressed(evt);
            }
        });
        jPanel2.add(password);
        password.setBounds(90, 130, 240, 30);

        jLabel3.setBackground(new java.awt.Color(153, 153, 153));
        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("Password");
        jLabel3.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel2.add(jLabel3);
        jLabel3.setBounds(0, 130, 80, 30);

        jLabel5.setBackground(new java.awt.Color(153, 153, 153));
        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel5.setText("User ID");
        jLabel5.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel2.add(jLabel5);
        jLabel5.setBounds(10, 80, 70, 30);

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Login using your Username and Password");
        jPanel2.add(jLabel4);
        jLabel4.setBounds(0, 10, 370, 20);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(null);

        jLabel8.setBackground(new java.awt.Color(255, 204, 51));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(102, 102, 102));
        jLabel8.setText("See Admin for ");
        jPanel4.add(jLabel8);
        jLabel8.setBounds(10, 10, 80, 20);

        jLabel1.setBackground(new java.awt.Color(255, 204, 51));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(102, 102, 102));
        jLabel1.setText("password reset");
        jPanel4.add(jLabel1);
        jLabel1.setBounds(10, 30, 80, 20);

        jPanel2.add(jPanel4);
        jPanel4.setBounds(240, 280, 110, 60);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(270, 0, 370, 360);

        time.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        time.setForeground(new java.awt.Color(51, 51, 51));
        time.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        time.setText("Time");
        jPanel1.add(time);
        time.setBounds(140, 0, 140, 22);

        date.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        date.setForeground(new java.awt.Color(51, 51, 51));
        date.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        date.setText("Date");
        jPanel1.add(date);
        date.setBounds(0, 0, 160, 30);

        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/logo small.jpeg"))); // NOI18N
        jPanel1.add(jLabel7);
        jLabel7.setBounds(0, 0, 270, 110);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 650, 380);

        setSize(new java.awt.Dimension(658, 418));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void loginBtnMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_loginBtnMouseMoved
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_loginBtnMouseMoved

    private void loginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginBtnActionPerformed
        if("".equals(my_user_id.getText())|| "".equals(String.valueOf(password.getPassword()))){
            JOptionPane.showMessageDialog(null, "Enter user ID and password");
        }else{
            login();
        }
    }//GEN-LAST:event_loginBtnActionPerformed

    private void my_user_idKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_my_user_idKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            if("".equals(my_user_id.getText())|| "".equals(String.valueOf(password.getPassword()))){
                JOptionPane.showMessageDialog(null, "Enter user ID and password");
            }else{
                login();
            }
        }
    }//GEN-LAST:event_my_user_idKeyPressed

    private void forgotMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_forgotMouseMoved
        forgot.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_forgotMouseMoved

    private void forgotMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_forgotMouseEntered
        jPanel4.setVisible(Boolean.TRUE);
    }//GEN-LAST:event_forgotMouseEntered

    private void forgotMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_forgotMouseExited
        jPanel4.setVisible(Boolean.FALSE);
    }//GEN-LAST:event_forgotMouseExited

    private void forgotActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_forgotActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_forgotActionPerformed

    private void passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_passwordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_passwordActionPerformed

    private void passwordKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_passwordKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            if("".equals(my_user_id.getText()) || "".equals(String.valueOf(password.getPassword()))){
                JOptionPane.showMessageDialog(null, "Enter username and password");
            }else{
                login();
            }

        }
    }//GEN-LAST:event_passwordKeyPressed

    private void jPanel2KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jPanel2KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel2KeyPressed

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
            java.util.logging.Logger.getLogger(UserLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(UserLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(UserLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(UserLogin.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new UserLogin().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel date;
    private javax.swing.JButton forgot;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JButton loginBtn;
    public static javax.swing.JTextField my_user_id;
    private javax.swing.JPasswordField password;
    private javax.swing.JLabel time;
    // End of variables declaration//GEN-END:variables
    
    Menu def= new Menu();
    
    private void login(){
       try{
           String myPass=String.valueOf(password.getPassword());
           String query="select * from user where userid=?";
           pst=con.prepareStatement(query);
           pst.setString(1, my_user_id.getText());
           rs=pst.executeQuery();
           if(rs.next()){
               
               String mypassword=rs.getString("password");
               
               if(!mypassword.equals(myPass) || mypassword.length()!=myPass.length()){
                   JOptionPane.showMessageDialog(null, "Invald User ID or Password");
               }else{
                    def.setVisible(Boolean.TRUE);
                    this.dispose();
                    Menu.showUser.setText(rs.getString("fullname"));
                    Menu.user_id.setText(rs.getString("userid"));
                   
                    if(!"Admin".equalsIgnoreCase(rs.getString("position"))){
                       Menu.home_lbl.setVisible(false);
                       Menu.dash_Label.setVisible(false);
                       Menu.product_Label.setVisible(false);
                       Menu.sales_rtp.setVisible(false);
                       Menu.sup_Label.setVisible(false);
                       Menu.custLabel.setVisible(false);
                       Menu.users_Label.setVisible(false);
                       Menu.settings_Label.setVisible(false);
                   }
               }
           }else{
               JOptionPane.showMessageDialog(null, "Invald User ID or Password");
           }
       }catch(Exception ex){
           
       }
    }
    
    
    private void sys_check(){
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
        String current_date=String.valueOf(s.format(d));
        
        char m0=current_date.charAt(5); char m1=current_date.charAt(6);
        String month=String.valueOf(m0+""+String.valueOf(m1));
        int expMonth=Integer.parseInt(month);
        
        if(expMonth==07){
            loginBtn.setEnabled(false);
            my_user_id.setEnabled(false);
            password.setEditable(false);
        }

    }
    
}
