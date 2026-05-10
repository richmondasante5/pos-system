
package pos.system;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;


public class DailyReport extends javax.swing.JFrame {
    
    Connection con= null;
    ResultSet rs= null;
    PreparedStatement pst = null;
    public DailyReport() {
        initComponents();
        FrameIcon();
        Proft.setVisible(false);
        amt.setVisible(false);
        jLabel4.setVisible(false);
        jLabel5.setVisible(false);
        jPanel2.setVisible(false);
        
        tranTbl.setOpaque(false);
        tranTbl.getTableHeader().setBackground(Color.orange);
        
        con=DBConnectionFactory.getDBConnect();
        mainDate();
        Center_Render();
        
        fromDate.setDate(new Date());
        String stDate=((JTextField)fromDate.getDateEditor().getUiComponent()).getText();
        dateCheck.setText(stDate);
        
        dailySales();
    }
    
    
    private void mainDate(){
        Format formatter = new SimpleDateFormat("EEEE, dd MMMM, yyyy");
        String today = formatter.format(new Date());
        new Timer(0, (ActionEvent e) -> {
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("hh:mm aa");
        date.setText(today);
        
        time.setText(s.format(d));
        }).start();
    }
    
    private void FrameIcon(){
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("logo.jpeg")));
    }
    
    //company Details
   
    
    private void Center_Render(){
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment( JLabel.CENTER );
        tranTbl.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
        tranTbl.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        tranTbl.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
        tranTbl.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
        tranTbl.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
        tranTbl.setDefaultRenderer(String.class, centerRenderer);
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        tblPanel = new javax.swing.JPanel();
        jScrollPane11 = new javax.swing.JScrollPane();
        tranTbl = new javax.swing.JTable();
        jDesktopPane1 = new javax.swing.JDesktopPane();
        amt = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        Proft = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        fromDate = new com.toedter.calendar.JDateChooser();
        filter = new javax.swing.JLabel();
        PrintLbl = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        time = new javax.swing.JLabel();
        dateCheck = new javax.swing.JTextField();
        date = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(932, 668));
        setResizable(false);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(null);

        tblPanel.setBackground(new java.awt.Color(255, 255, 255));
        tblPanel.setLayout(null);

        tranTbl.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        tranTbl.setForeground(new java.awt.Color(51, 51, 51));
        tranTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Invoice No.", "Amount (GHS)", "Profit (GHS)", "Cashier", "Date"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tranTbl.setAlignmentX(50.0F);
        tranTbl.setAlignmentY(20.0F);
        tranTbl.setEnabled(false);
        tranTbl.setGridColor(new java.awt.Color(255, 255, 255));
        tranTbl.setOpaque(false);
        tranTbl.setRowHeight(30);
        tranTbl.setRowMargin(15);
        tranTbl.setRowSelectionAllowed(false);
        tranTbl.setSelectionBackground(new java.awt.Color(102, 102, 255));
        tranTbl.getTableHeader().setReorderingAllowed(false);
        tranTbl.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                tranTblMouseMoved(evt);
            }
        });
        tranTbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tranTblMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                tranTblMouseReleased(evt);
            }
        });
        jScrollPane11.setViewportView(tranTbl);
        if (tranTbl.getColumnModel().getColumnCount() > 0) {
            tranTbl.getColumnModel().getColumn(0).setResizable(false);
            tranTbl.getColumnModel().getColumn(1).setResizable(false);
            tranTbl.getColumnModel().getColumn(2).setResizable(false);
            tranTbl.getColumnModel().getColumn(3).setResizable(false);
            tranTbl.getColumnModel().getColumn(4).setResizable(false);
        }

        tblPanel.add(jScrollPane11);
        jScrollPane11.setBounds(10, 60, 850, 470);

        jDesktopPane1.setBackground(new java.awt.Color(255, 255, 255));

        amt.setBackground(new java.awt.Color(255, 255, 255));
        amt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        amt.setText("amt");
        jDesktopPane1.add(amt);
        amt.setBounds(290, 20, 140, 20);

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Total  Amount Received");
        jDesktopPane1.add(jLabel4);
        jLabel4.setBounds(300, 0, 140, 14);

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Total Profit");
        jDesktopPane1.add(jLabel5);
        jLabel5.setBounds(530, 0, 90, 14);

        Proft.setBackground(new java.awt.Color(255, 255, 255));
        Proft.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Proft.setText("prof");
        jDesktopPane1.add(Proft);
        Proft.setBounds(500, 20, 140, 20);

        tblPanel.add(jDesktopPane1);
        jDesktopPane1.setBounds(0, 540, 850, 40);

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("Select Date");
        tblPanel.add(jLabel3);
        jLabel3.setBounds(150, 10, 80, 30);

        fromDate.setBackground(new java.awt.Color(255, 255, 255));
        fromDate.setDateFormatString("yyyy-MM-dd");
        fromDate.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                fromDateMouseClicked(evt);
            }
        });
        fromDate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                fromDateKeyPressed(evt);
            }
        });
        tblPanel.add(fromDate);
        fromDate.setBounds(240, 10, 200, 30);

        filter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/Filter_20px use.png"))); // NOI18N
        filter.setText("Filter");
        filter.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        filter.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                filterMouseMoved(evt);
            }
        });
        filter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                filterMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                filterMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                filterMouseExited(evt);
            }
        });
        tblPanel.add(filter);
        filter.setBounds(440, 10, 60, 30);

        PrintLbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PrintLbl.setText("Save");
        PrintLbl.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PrintLbl.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                PrintLblMouseMoved(evt);
            }
        });
        PrintLbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                PrintLblMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                PrintLblMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                PrintLblMouseExited(evt);
            }
        });
        tblPanel.add(PrintLbl);
        PrintLbl.setBounds(510, 10, 70, 30);

        jPanel1.add(tblPanel);
        tblPanel.setBounds(40, 50, 870, 620);

        jLabel1.setBackground(new java.awt.Color(153, 153, 153));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("REPORT PER DAY");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(280, 0, 360, 30);

        jPanel2.setBackground(new java.awt.Color(204, 0, 0));
        jPanel2.setLayout(null);

        time.setBackground(new java.awt.Color(255, 255, 255));
        time.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        time.setForeground(new java.awt.Color(255, 255, 255));
        time.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        time.setText("date/ time");
        jPanel2.add(time);
        time.setBounds(110, 10, 60, 20);
        jPanel2.add(dateCheck);
        dateCheck.setBounds(190, 10, 70, 22);

        date.setBackground(new java.awt.Color(255, 255, 255));
        date.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        date.setForeground(new java.awt.Color(255, 255, 255));
        date.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        date.setText("date/ time");
        jPanel2.add(date);
        date.setBounds(10, 10, 60, 20);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(650, 10, 270, 40);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 950, 750);

        setSize(new java.awt.Dimension(948, 707));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void PrintLblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintLblMouseMoved
        PrintLbl.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_PrintLblMouseMoved

    private void PrintLblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintLblMouseClicked
       if(tranTbl.getRowCount()<=0){
            JOptionPane.showMessageDialog(null, "Nothing to save/print");
        }else{
            //print();
            saveQuery();
        }
    }//GEN-LAST:event_PrintLblMouseClicked

    private void PrintLblMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintLblMouseEntered
        PrintLbl.setForeground(Color.gray);
    }//GEN-LAST:event_PrintLblMouseEntered

    private void PrintLblMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintLblMouseExited
        PrintLbl.setForeground(Color.black);
    }//GEN-LAST:event_PrintLblMouseExited

    private void tranTblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tranTblMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_tranTblMouseMoved

    private void tranTblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tranTblMouseClicked

    }//GEN-LAST:event_tranTblMouseClicked

    private void tranTblMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tranTblMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_tranTblMouseReleased

    private void filterMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_filterMouseMoved
        filter.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_filterMouseMoved

    private void filterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_filterMouseClicked
        String startdate=((JTextField)fromDate.getDateEditor().getUiComponent()).getText();
        
        if("".equals(startdate)){
            JOptionPane.showMessageDialog(null, "Select date");
        }else{
            try{
                String query="select count(transaction_id) from sales where date=?";
                pst=con.prepareStatement(query);
                pst.setString(1, startdate);
                rs=pst.executeQuery();
                if(rs.next()){
                    String cnt=rs.getString("count(transaction_id)");
                    int counter=Integer.parseInt(cnt);
                    if(counter>0){
                      transactions();
                    }else{
                        JOptionPane.showMessageDialog(null, "No transaction data for "+startdate);
                    }
                }
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
        
       
    }//GEN-LAST:event_filterMouseClicked

    private void filterMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_filterMouseEntered
        filter.setForeground(Color.gray);
    }//GEN-LAST:event_filterMouseEntered

    private void filterMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_filterMouseExited
        filter.setForeground(Color.black);
    }//GEN-LAST:event_filterMouseExited

    private void fromDateKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_fromDateKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_fromDateKeyPressed

    private void fromDateMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_fromDateMouseClicked
        transactions();
    }//GEN-LAST:event_fromDateMouseClicked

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
            java.util.logging.Logger.getLogger(DailyReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(DailyReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(DailyReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(DailyReport.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new DailyReport().setVisible(true);
            }
        });
    }
    
    private void dailySales(){
        String today=dateCheck.getText();
        
        try{
            String query="select count(transaction_id) from sales where date=?";
            pst=con.prepareStatement(query);
            pst.setString(1, today);
            rs=pst.executeQuery();
            if(rs.next()){
               String cnt=rs.getString("count(transaction_id)");
               int count=Integer.parseInt(cnt);
                if(count>0){
                   DefaultTableModel dtm = (DefaultTableModel) tranTbl.getModel();
                   int rowcount=count;
                   dtm.setRowCount(rowcount);
                   tranTbl.setModel(dtm);
                   try{
                       int i=0;
                       String sqlQuery="select * from sales where date=?";
                       pst=con.prepareStatement(sqlQuery);
                       pst.setString(1, today);
                       rs=pst.executeQuery();
                       while(rs.next()){
                            Center_Render();
                            
                            DecimalFormat dec= new DecimalFormat("0.00");
                            
                            String amount=rs.getString("amount");
                            String prf=rs.getString("profit");
                            
                            double tranAmt, tranPrf ;

                            if(amount.contains(".")){
                                tranAmt=Double.valueOf(amount+"000");
                            }else{
                                tranAmt=Double.valueOf(amount+".000");
                            }
                            
                            if(prf.contains(".")){
                                tranPrf=Double.valueOf(prf+"000");
                            }else{
                                tranPrf=Double.valueOf(prf+".000");
                            }
                            
                            
                            tranTbl.setValueAt(rs.getString("invoice_number"), i, 0);
                            tranTbl.setValueAt(String.valueOf(dec.format(tranAmt)), i, 1);
                            tranTbl.setValueAt(String.valueOf(dec.format(tranPrf)), i, 2);
                            tranTbl.setValueAt(rs.getString("cashier"), i, 3);
                            tranTbl.setValueAt(rs.getString("date"), i, 4);
                            i++;
                       }
                        totalAmt();
                        totalPrf();
                   }catch(Exception ex){
                       JOptionPane.showMessageDialog(null, ex);
                   }
               }
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel PrintLbl;
    private javax.swing.JLabel Proft;
    private javax.swing.JLabel amt;
    private javax.swing.JLabel date;
    private javax.swing.JTextField dateCheck;
    private javax.swing.JLabel filter;
    private com.toedter.calendar.JDateChooser fromDate;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JPanel tblPanel;
    private javax.swing.JLabel time;
    private javax.swing.JTable tranTbl;
    // End of variables declaration//GEN-END:variables

    public static com.itextpdf.text.Font headerFont=new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.TIMES_ROMAN,12.0f,com.itextpdf.text.Font.BOLD,BaseColor.BLACK);
    public static com.itextpdf.text.Font bodyFont=new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.TIMES_ROMAN,12.0f, com.itextpdf.text.Font.NORMAL,BaseColor.BLACK);
    public static com.itextpdf.text.Font footerFont=new com.itextpdf.text.Font(com.itextpdf.text.Font.FontFamily.COURIER,8.0f, com.itextpdf.text.Font.ITALIC,BaseColor.GRAY);
    //for the report header and footer
    //for the report header and footer
   
    //creating default folders
    public static File desktop = new File(System.getProperty("user.home"), "Desktop\\POS\\Main Report");// for non-one drive users
    public static File deskOneDrive = new File(System.getProperty("user.home"), "OneDrive\\Desktop\\POS\\Main Report");// for one drive usr 
   
    
    DecimalFormat df=new DecimalFormat("#.##");
    private void transactions(){
        String startdate=((JTextField)fromDate.getDateEditor().getUiComponent()).getText();
       
        try{
            String query="select count(transaction_id) from sales where date=?";
            pst=con.prepareStatement(query);
            pst.setString(1, startdate);
            rs=pst.executeQuery();
            if(rs.next()){
                String count=rs.getString("count(transaction_id)");
                int allTran=Integer.parseInt(count);
                if(allTran<0){
                    JOptionPane.showMessageDialog(null, "No Record to show");
                }else{
                    
                    DefaultTableModel dtm = (DefaultTableModel) tranTbl.getModel();
                    int rowcount=allTran;
                    dtm.setRowCount(rowcount);
                    tranTbl.setModel(dtm);
                    int i=0;
                    try{
                        String SQL="select * from sales where date=?";
                        pst=con.prepareStatement(SQL);
                        pst.setString(1, startdate);
                        rs=pst.executeQuery();
                        while(rs.next()){
                            //Table();
                            Center_Render();
                            
                            DecimalFormat dec= new DecimalFormat("0.00");
                            
                            String amount=rs.getString("amount");
                            String prf=rs.getString("profit");
                            
                            double tranAmt, tranPrf ;

                            if(amount.contains(".")){
                                tranAmt=Double.valueOf(amount+"000");
                            }else{
                                tranAmt=Double.valueOf(amount+".000");
                            }
                            
                            if(prf.contains(".")){
                                tranPrf=Double.valueOf(prf+"000");
                            }else{
                                tranPrf=Double.valueOf(prf+".000");
                            }
                            
                            tranTbl.setValueAt(rs.getString("invoice_number"), i, 0);
                            tranTbl.setValueAt(String.valueOf(dec.format(tranAmt)), i, 1);
                            tranTbl.setValueAt(String.valueOf(dec.format(tranPrf)), i, 2);
                            tranTbl.setValueAt(rs.getString("cashier"), i, 3);
                            tranTbl.setValueAt(rs.getString("date"), i, 4);
                            i++;
                        }
                        tblPanel.setVisible(Boolean.TRUE);
                        totalAmt();
                        totalPrf();
                      
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(null, ex);
                    }
                }
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    //monthly total Amount
    private void totalAmt(){
        String startdate=((JTextField)fromDate.getDateEditor().getUiComponent()).getText();
        try{
            String query="select sum(amount) from sales where date=?";
            pst=con.prepareStatement(query);
            pst.setString(1, startdate);
            rs=pst.executeQuery();
            if(rs.next()){
                String total=rs.getString("sum(amount)");
                double sumAmt;
                
                String totalAmt=String.valueOf(total);
                
                DecimalFormat dec= new DecimalFormat("0.00");
                
                if(totalAmt.contains(".")){
                    sumAmt=Double.valueOf(totalAmt+"000");
                }else{
                    sumAmt=Double.valueOf(totalAmt+".000");
                }
                amt.setText("GHS "+String.valueOf(dec.format(sumAmt)));
                jLabel4.setVisible(true);
                amt.setVisible(true);
                //underlineAmount();
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    //monthly total profit
    private void totalPrf(){
        String startdate=((JTextField)fromDate.getDateEditor().getUiComponent()).getText();
        try{
            String query="select sum(profit) from sales where date=?";
            pst=con.prepareStatement(query);
            pst.setString(1, startdate);
            rs=pst.executeQuery();
            if(rs.next()){
                String total=rs.getString("sum(profit)");
                double sumAmt;
                
                String totalAmt=String.valueOf(total);
                
                DecimalFormat dec= new DecimalFormat("0.00");
                
                if(totalAmt.contains(".")){
                    sumAmt=Double.valueOf(totalAmt+"000");
                }else{
                    sumAmt=Double.valueOf(totalAmt+".000");
                }
                
              
                jLabel5.setVisible(Boolean.TRUE);
                Proft.setText("GHS "+String.valueOf(dec.format(sumAmt)));
                
                Proft.setVisible(true);
                //underlineAmount();
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    /*private void print(){
        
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
                fromDate.hide();
                toDate.hide();
                
                job.print();
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }else{
             filter.show();
             
        }
    }*/

 /*underlining the total profit
    private void underlineAmount() {
        Font font = Proft.getFont();
        Map attributes = font.getAttributes();
        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        Proft.setFont(font.deriveFont(attributes));
        
        Font FONT = amt.getFont();
        Map ATTRIBUTE = font.getAttributes();
        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        amt.setFont(font.deriveFont(ATTRIBUTE));
    }*/

    
    //saving report for period query
    private void saveQuery(){
        String startdate=((JTextField)fromDate.getDateEditor().getUiComponent()).getText();
        
        try{
            Document document = new Document(PageSize.A4, 36, 36, 0, 180);
                
            //setting report name
            if(desktop.isDirectory()) {
                PdfWriter.getInstance(document, new FileOutputStream(desktop+"\\"+startdate+"_sales_report.pdf"));
            }else{
                PdfWriter.getInstance(document, new FileOutputStream(deskOneDrive+"\\"+startdate+"_sales_report.pdf"));
            }
            document.open();
                
            //For showing the date the pdf is saved
            Paragraph printHeader= new Paragraph("\r\n Created on: "+date.getText()+" "+time.getText()+"\r\n \r\n", footerFont);
            printHeader.setAlignment(Element.ALIGN_CENTER);
            document.add(printHeader);

            //setting page heading
            Paragraph header=new Paragraph(Menu.businessname.getText()+"\r\n"+ Menu.businessAddress.getText()+"\r\n"+ Menu.businessLocation.getText()
                +"\r\n"+Menu.businessPhone.getText()+"\r\n" ,headerFont);
            header.setAlignment(Element.ALIGN_CENTER);
            document.add(header);

            //table description
            Paragraph desc=new Paragraph("\r\n Sales Repport for "+startdate+"\r\n \r\n",headerFont);;
            desc.setAlignment(Element.ALIGN_CENTER);
            document.add(desc);
                
            //setting table cell heading
            Paragraph heading= new Paragraph("                          Invoice          Amount (GHS)    Profit (GHS)           User                 Date \r\n \r\n", headerFont);
            heading.setAlignment(Element.ALIGN_LEFT);
            document.add(heading);

            //getting data into table
            try{
                String query="select * from sales where date=?";
                pst=con.prepareStatement(query);
                pst.setString(1, startdate);
                rs=pst.executeQuery();
                while(rs.next()){
                    String pft=rs.getString("profit");
                    PdfPTable table= new PdfPTable(5);// setting the colums to 
                    
                    DecimalFormat dec= new DecimalFormat("0.00");
                            
                    String amount=rs.getString("amount");
                    String prf=rs.getString("profit");

                    double tranAmt, tranPrf ;

                    if(amount.contains(".")){
                        tranAmt=Double.valueOf(amount+"000");
                    }else{
                        tranAmt=Double.valueOf(amount+".000");
                    }

                    if(prf.contains(".")){
                        tranPrf=Double.valueOf(prf+"000");
                    }else{
                        tranPrf=Double.valueOf(prf+".000");
                    }
                    
                    
                    
                    Paragraph para=new Paragraph(rs.getString("invoice_number"),bodyFont);
                    Paragraph para2=new Paragraph(String.valueOf(dec.format(tranAmt)),bodyFont);
                    Paragraph para3=new Paragraph(String.valueOf(dec.format(tranPrf)),bodyFont);
                    Paragraph para4=new Paragraph(rs.getString("cashier"),bodyFont);
                    Paragraph para5=new Paragraph(rs.getString("date"),bodyFont);

                    table.addCell(para);
                    table.addCell(para2);
                    table.addCell(para3);
                    table.addCell(para4);
                    table.addCell(para5);
                    document.add(table);
                }
                Paragraph profit= new Paragraph("\r\n Total Profit for "+startdate+": "+Proft.getText(), headerFont);
                profit.setAlignment(Element.ALIGN_CENTER);
                document.add(profit);
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
            document.close();//closing all opened documents
            JOptionPane.showMessageDialog(null, "Report saved");
             
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }

}
