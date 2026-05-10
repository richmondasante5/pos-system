
package pos.system;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import static java.awt.print.Printable.NO_SUCH_PAGE;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;


public class Receipt extends javax.swing.JFrame {

    Connection con= null;
    ResultSet rs= null;
    PreparedStatement pst = null;
    public Receipt() {
        initComponents();
        Icon();
        close();
        this.setLocationRelativeTo(null);
        ordernumber.setVisible(false);
        proLbl.setVisible(false);
        pricelbl.setVisible(false);
        Qtylbl.setVisible(false);
        
        con=DBConnectionFactory.getDBConnect();
        mainDate();
        companyDetails();
        lastTran_Id();
        center();
        
        purchasedTble.setOpaque(false);
        purchasedTble.getTableHeader().setBackground(Color.orange);
    }

    private void mainDate(){
        SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, dd MMMM yyyy hh:mm aa");
        String formattedDate = dateFormat.format(new Date());
        date_time.setText(formattedDate);
    }
    
    private void Icon() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("logo.jpeg")));
    }
    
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
    
    //Adding company details on top of the form
    private void companyDetails(){
        try{
            String query="select * from settings";
            pst=con.prepareStatement(query);
            rs=pst.executeQuery();
            if(rs.next()){
                String name=rs.getString("company_name");
                String address=rs.getString("company_address");
                String phone=rs.getString("company_phone");
                String mail=rs.getString("email");
                
                COMPNAME.setText(name);
                compAdd.setText(address);
                compPhone.setText(phone);
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    
    }
    private void center(){
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment( JLabel.CENTER );
    }
    private void cellRend(){
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment( JLabel.CENTER );
        purchasedTble.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        purchasedTble.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        purchasedTble.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        purchasedTble.setDefaultRenderer(String.class, centerRenderer);
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        invoice = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        COMPNAME = new javax.swing.JLabel();
        compPhone = new javax.swing.JLabel();
        compAdd = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        purchasedTble = new javax.swing.JTable();
        balMain = new javax.swing.JLabel();
        amountRec = new javax.swing.JLabel();
        totalAmountLbl = new javax.swing.JLabel();
        date_time = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        pricelbl = new javax.swing.JLabel();
        Qtylbl = new javax.swing.JLabel();
        proLbl = new javax.swing.JLabel();
        print = new javax.swing.JButton();
        ordernumber = new javax.swing.JLabel();
        back = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(336, 630));
        setResizable(false);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(null);

        jLabel2.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        jLabel2.setText("************************************************");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(10, 540, 340, 10);

        invoice.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        invoice.setForeground(new java.awt.Color(153, 153, 153));
        invoice.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        invoice.setText("Invoice");
        invoice.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(invoice);
        invoice.setBounds(0, 100, 350, 20);

        jLabel4.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Thank you!");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(10, 550, 330, 20);

        COMPNAME.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        COMPNAME.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        COMPNAME.setText("Name");
        jPanel1.add(COMPNAME);
        COMPNAME.setBounds(0, 20, 350, 17);

        compPhone.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        compPhone.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        compPhone.setText("Phone");
        compPhone.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(compPhone);
        compPhone.setBounds(0, 60, 350, 20);

        compAdd.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        compAdd.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        compAdd.setText("Address");
        compAdd.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(compAdd);
        compAdd.setBounds(0, 40, 350, 20);

        purchasedTble.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        purchasedTble.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product", "Price", "Qty"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        purchasedTble.setEnabled(false);
        purchasedTble.setGridColor(new java.awt.Color(255, 255, 255));
        purchasedTble.setOpaque(false);
        purchasedTble.setSelectionBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setViewportView(purchasedTble);
        if (purchasedTble.getColumnModel().getColumnCount() > 0) {
            purchasedTble.getColumnModel().getColumn(0).setResizable(false);
            purchasedTble.getColumnModel().getColumn(0).setPreferredWidth(150);
            purchasedTble.getColumnModel().getColumn(1).setResizable(false);
            purchasedTble.getColumnModel().getColumn(1).setPreferredWidth(50);
            purchasedTble.getColumnModel().getColumn(2).setResizable(false);
        }

        jPanel1.add(jScrollPane1);
        jScrollPane1.setBounds(10, 160, 340, 310);

        balMain.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        balMain.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        balMain.setText("Bal");
        jPanel1.add(balMain);
        balMain.setBounds(0, 520, 340, 20);

        amountRec.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        amountRec.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        amountRec.setText("Paid");
        jPanel1.add(amountRec);
        amountRec.setBounds(0, 500, 340, 20);

        totalAmountLbl.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        totalAmountLbl.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        totalAmountLbl.setText("Total Amount");
        jPanel1.add(totalAmountLbl);
        totalAmountLbl.setBounds(0, 480, 340, 17);

        date_time.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        date_time.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        date_time.setText("time");
        date_time.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jPanel1.add(date_time);
        date_time.setBounds(0, 80, 350, 20);

        jLabel3.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        jLabel3.setText("..............................................................................");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(0, 120, 350, 20);

        pricelbl.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        pricelbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        pricelbl.setText("Price(GHS)");
        jPanel1.add(pricelbl);
        pricelbl.setBounds(170, 140, 80, 20);

        Qtylbl.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        Qtylbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Qtylbl.setText("Qty");
        jPanel1.add(Qtylbl);
        Qtylbl.setBounds(250, 140, 80, 20);

        proLbl.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        proLbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        proLbl.setText("Product");
        proLbl.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel1.add(proLbl);
        proLbl.setBounds(20, 140, 130, 20);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(-10, 20, 350, 620);

        print.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        print.setText("Print");
        print.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printActionPerformed(evt);
            }
        });
        getContentPane().add(print);
        print.setBounds(240, 0, 90, 20);

        ordernumber.setFont(new java.awt.Font("Monospaced", 0, 12)); // NOI18N
        ordernumber.setText("order Num");
        getContentPane().add(ordernumber);
        ordernumber.setBounds(160, 0, 70, 17);

        back.setFont(new java.awt.Font("Segoe UI", 1, 10)); // NOI18N
        back.setText("Back");
        back.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                backActionPerformed(evt);
            }
        });
        getContentPane().add(back);
        back.setBounds(0, 0, 80, 20);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void printActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printActionPerformed
        center();
        proLbl.setVisible(true);
        pricelbl.setVisible(true);
        Qtylbl.setVisible(true);
        this.dispose();
        print();
    }//GEN-LAST:event_printActionPerformed

    private void backActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_backActionPerformed
        
    }//GEN-LAST:event_backActionPerformed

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
            java.util.logging.Logger.getLogger(Receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Receipt.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Receipt().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel COMPNAME;
    private javax.swing.JLabel Qtylbl;
    private javax.swing.JLabel amountRec;
    private javax.swing.JButton back;
    private javax.swing.JLabel balMain;
    private javax.swing.JLabel compAdd;
    private javax.swing.JLabel compPhone;
    private javax.swing.JLabel date_time;
    private javax.swing.JLabel invoice;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel ordernumber;
    private javax.swing.JLabel pricelbl;
    private javax.swing.JButton print;
    private javax.swing.JLabel proLbl;
    private javax.swing.JTable purchasedTble;
    private javax.swing.JLabel totalAmountLbl;
    // End of variables declaration//GEN-END:variables
    //getting the last id in the transaction list
    private void lastTran_Id(){
         try{
             String query="select max(transaction_id) from salesholder";
             pst=con.prepareStatement(query);
             rs=pst.executeQuery();
             if(rs.next()){
                 String id=rs.getString("max(transaction_id)");
                 
                 //Selecting the order number/invoice num
                 try{
                    String query2="select order_num from salesholder where transaction_id=?";
                    pst=con.prepareStatement(query2);
                    pst.setString(1, id);
                    rs=pst.executeQuery();
                    if(rs.next()){
                        String invNum=rs.getString("order_num");
                        invoice.setText("Invoice No: "+invNum+"   Cashier: "+Menu.showUser.getText());
                        ordernumber.setText(invNum);
                        purchsedItems();
                        totalCost();
                    }
                 }catch(Exception ex){
                     JOptionPane.showMessageDialog(null, ex);
                 }
             }
         }catch(Exception ex){
             JOptionPane.showMessageDialog(null, ex);
         }
    }
    
    
    
    //inserting the purchsed products into the table provided
    private void purchsedItems(){
        try{
            String counter="select count(transaction_id) from salesholder where order_num=?";
            pst=con.prepareStatement(counter);
            pst.setString(1, ordernumber.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                String count=rs.getString("count(transaction_id)");
                int total=Integer.parseInt(count);// for table model row count
                
                //increasing rowCount in the of the table model
                DefaultTableModel dtm = (DefaultTableModel) purchasedTble.getModel();
                int rowcount=total;
                dtm.setRowCount(rowcount); 
                purchasedTble.setModel(dtm);
                
                //inserting bought values into the table
                int i=0;
                try{
                    String query="select * from salesholder where order_num=?";
                    pst=con.prepareStatement(query);
                    pst.setString(1, ordernumber.getText());
                    rs=pst.executeQuery();
                    while(rs.next()){
                        cellRend();
                        purchasedTble.setValueAt(rs.getString("productname"), i, 0);
                        purchasedTble.setValueAt(rs.getString("selling_price"), i, 1);
                        purchasedTble.setValueAt(rs.getString("quantity"), i, 2);
                        i++;
                    }
                     totalCost();
                   
                    
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    
    }
    
    
    //displaying the total cost
    private void totalCost(){
        try{
            String query="select * from sales where invoice_number=?";
            pst=con.prepareStatement(query);
            pst.setString(1, ordernumber.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                String total=rs.getString("amount");
                String bal=rs.getString("balance");
                
                //working the amount paid
                double amtRec=Double.parseDouble(total);
                String tot1=String.valueOf(total);
                float TOTAL=Float.valueOf(tot1);
                
                
                
                double amtBal=Double.parseDouble(bal);
                double amtpay=amtRec+amtBal;
                String amtToStr=String.valueOf(amtpay);
                float amount=Float.valueOf(amtToStr);
                String amountPaid=String.valueOf(amount);
                
                totalAmountLbl.setText("Total amount.................. GHS "+TOTAL+"0");
                amountRec.setText("Amount Received.............. GHS "+amountPaid+"0");
                balMain.setText("Balance........................ GHS "+bal+"0");
            }
           
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    
    
    
    //displaying the total amount paid by customer
    private void amountPaid(){
        try{
            String paid="select max(paid) from salesholder where order_num=?";
            pst=con.prepareStatement(paid);
            pst.setString(1, date_time.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                String totalAmt= rs.getString("max(paid)");
                 float bal1=Float.valueOf(totalAmt);
                //amountRec.setText("Paid: "+bal1);
            }
           
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
                
    }
    
    //displaying balance after payment
    private void balance(){
        try{
            String paid="select max(balance) from salesholder where order_num=?";
            pst=con.prepareStatement(paid);
            pst.setString(1, date_time.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                String totalAmt= rs.getString("max(balance)");
                float bal1=Float.valueOf(totalAmt);
                
              // balMain.setText("Balnace: "+bal1);
            }
           
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
                
    }
    
    private void print(){
    
        PrinterJob job= PrinterJob.getPrinterJob();
        job.setJobName("Print Data");
        job.setPrintable(new Printable() {
            public int print(Graphics pg, PageFormat pf, int pageNum)
                throws PrinterException {
                if(pageNum>0){
                    return NO_SUCH_PAGE;
                }

                Graphics2D g2 = (Graphics2D)pg;
                g2.translate(pf.getImageableX(), pf.getImageableY());
                g2.scale(0.5, 0.5);
                jPanel1.paint(g2);
                return Printable.PAGE_EXISTS;
            }
            
        });
        boolean ok=job.printDialog();
        if(ok){
            try{
                job.print();
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }

}
