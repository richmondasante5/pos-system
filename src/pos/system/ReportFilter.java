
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
import java.awt.Font;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.font.TextAttribute;
import java.io.File;
import java.io.FileOutputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.Timer;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;


public class ReportFilter extends javax.swing.JFrame {
    
    Connection con= null;
    ResultSet rs= null;
    PreparedStatement pst = null;
    public ReportFilter() {
        initComponents();
        FrameIcon();
        Proft.setVisible(Boolean.FALSE);
        amt.setVisible(Boolean.FALSE);
        jLabel4.setVisible(Boolean.FALSE);
        jLabel5.setVisible(Boolean.FALSE);
        date.setVisible(Boolean.FALSE);
        time.setVisible(Boolean.FALSE);
        dateCheck.setVisible(Boolean.FALSE);
        con=DBConnectionFactory.getDBConnect();
        mainDate();
        Center_Render();
        
        tranTbl.setOpaque(false);
        tranTbl.getTableHeader().setBackground(Color.orange);
        
        fromDate.setDate(new Date());
        toDate.setDate(new Date());
        
        
        String stDate=((JTextField)fromDate.getDateEditor().getUiComponent()).getText();
        dateCheck.setText(stDate);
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
        toDate = new com.toedter.calendar.JDateChooser();
        jLabel2 = new javax.swing.JLabel();
        filter = new javax.swing.JLabel();
        PrintLbl = new javax.swing.JLabel();
        date = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        time = new javax.swing.JLabel();
        dateCheck = new javax.swing.JTextField();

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

        amt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        amt.setForeground(new java.awt.Color(153, 153, 153));
        amt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        amt.setText("amt");
        jDesktopPane1.add(amt);
        amt.setBounds(170, 20, 140, 20);

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Total  Amount Received");
        jDesktopPane1.add(jLabel4);
        jLabel4.setBounds(180, 0, 140, 14);

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Total Profit");
        jDesktopPane1.add(jLabel5);
        jLabel5.setBounds(410, 0, 90, 14);

        Proft.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        Proft.setForeground(new java.awt.Color(153, 153, 153));
        Proft.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Proft.setText("prof");
        jDesktopPane1.add(Proft);
        Proft.setBounds(380, 20, 140, 20);

        tblPanel.add(jDesktopPane1);
        jDesktopPane1.setBounds(0, 540, 850, 40);

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel3.setText("From");
        tblPanel.add(jLabel3);
        jLabel3.setBounds(140, 10, 40, 30);

        fromDate.setBackground(new java.awt.Color(255, 255, 255));
        fromDate.setDateFormatString("yyyy-MM-dd");
        fromDate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                fromDateKeyPressed(evt);
            }
        });
        tblPanel.add(fromDate);
        fromDate.setBounds(190, 10, 160, 30);

        toDate.setBackground(new java.awt.Color(255, 255, 255));
        toDate.setDateFormatString("yyyy-MM-dd");
        toDate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                toDateKeyPressed(evt);
            }
        });
        tblPanel.add(toDate);
        toDate.setBounds(380, 10, 160, 30);

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel2.setText("To");
        tblPanel.add(jLabel2);
        jLabel2.setBounds(350, 10, 20, 30);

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
        filter.setBounds(540, 10, 60, 30);

        PrintLbl.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        PrintLbl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/pdf_30px.png"))); // NOI18N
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
        PrintLbl.setBounds(640, 10, 70, 30);

        jPanel1.add(tblPanel);
        tblPanel.setBounds(40, 50, 870, 620);

        date.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        date.setForeground(new java.awt.Color(153, 153, 153));
        date.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        date.setText("date/ time");
        jPanel1.add(date);
        date.setBounds(70, 20, 140, 20);

        jLabel1.setBackground(new java.awt.Color(153, 153, 153));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("REPORT FILTER");
        jPanel1.add(jLabel1);
        jLabel1.setBounds(280, 0, 360, 30);

        time.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        time.setForeground(new java.awt.Color(153, 153, 153));
        time.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        time.setText("time");
        jPanel1.add(time);
        time.setBounds(670, 20, 80, 20);

        dateCheck.setBackground(new java.awt.Color(204, 0, 0));
        dateCheck.setForeground(new java.awt.Color(255, 255, 255));
        dateCheck.setText("dte check");
        jPanel1.add(dateCheck);
        dateCheck.setBounds(790, 20, 90, 22);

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
        String endDate=((JTextField)toDate.getDateEditor().getUiComponent()).getText();
        
        
        //getting year
        char s1=startdate.charAt(0);char s2=startdate.charAt(1);char s3=startdate.charAt(2);char s4=startdate.charAt(3);
        String startYY=s1+""+s2+""+s3+""+s4;
        
        char e1=endDate.charAt(0);char e2=endDate.charAt(1);char e3=endDate.charAt(2);char e4=endDate.charAt(3);
        String endYY=e1+""+e2+""+e3+""+e4;
        
        //Checking year
        int startYear=Integer.parseInt(startYY);
        int endYear=Integer.parseInt(endYY);
        
        //getting start month
        char sm1=startdate.charAt(5);char sm2=startdate.charAt(6);char em1=endDate.charAt(5);char em2=endDate.charAt(6);
        String startMM=sm1+""+sm2; String endMM=em1+""+em2;
        int stMonth=Integer.parseInt(startMM);
        int enMonth=Integer.parseInt(endMM);
        
        //getting day from date
        char sd1=startdate.charAt(8);char sd2=startdate.charAt(9);char ed1=endDate.charAt(8);char ed2=endDate.charAt(9);
        String startDD=sd1+""+sd2; String endDD=ed1+""+ed2;
        int stDay=Integer.parseInt(startDD);
        int enDay=Integer.parseInt(endDD);
        
        
        if("".equals(startdate) || "".equals(endDate)){
            JOptionPane.showMessageDialog(null, "Select date");
        }else if(startdate.equals(endDate)){
            JOptionPane.showMessageDialog(null, "Start and end cannot be the same");
        }else if(startYear > endYear){
            JOptionPane.showMessageDialog(null, "Invalid Period: Check Year");
        }else if((startYear == endYear) && enMonth>stMonth){
            JOptionPane.showMessageDialog(null, "Invalid Period: Check Month");
        }else{
            transactions();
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

    private void toDateKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_toDateKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_toDateKeyPressed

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
            java.util.logging.Logger.getLogger(ReportFilter.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(ReportFilter.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(ReportFilter.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(ReportFilter.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ReportFilter().setVisible(true);
            }
        });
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
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JPanel tblPanel;
    private javax.swing.JLabel time;
    private com.toedter.calendar.JDateChooser toDate;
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
        String endDate=((JTextField)toDate.getDateEditor().getUiComponent()).getText();
        try{
            String query="select count(transaction_id) from sales where date between ? and ?";
            pst=con.prepareStatement(query);
            pst.setString(1, startdate);
            pst.setString(2, endDate);
            rs=pst.executeQuery();
            if(rs.next()){
                String count=rs.getString("count(transaction_id)");
                int allTran=Integer.parseInt(count);
                if(allTran<0){
                    JOptionPane.showMessageDialog(null, "No transaction from "+startdate+"- "+endDate);
                }else{
                    
                    DefaultTableModel dtm = (DefaultTableModel) tranTbl.getModel();
                    int rowcount=allTran;
                    dtm.setRowCount(rowcount);
                    tranTbl.setModel(dtm);
                    int i=0;
                    try{
                        String SQL="select * from sales where date between ? and ?";
                        pst=con.prepareStatement(SQL);
                        pst.setString(1, startdate);
                        pst.setString(2, endDate);
                        rs=pst.executeQuery();
                        while(rs.next()){

                            //Table();
                            //Center_Render();
                            tranTbl.setValueAt(rs.getString("invoice_number"), i, 0);
                            tranTbl.setValueAt(rs.getString("amount")+"0", i, 1);
                            tranTbl.setValueAt(rs.getString("profit")+"0", i, 2);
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
        String endDate=((JTextField)toDate.getDateEditor().getUiComponent()).getText();
        try{
            String query="select sum(amount) from sales where date between ? and ?";
            pst=con.prepareStatement(query);
            pst.setString(1, startdate);
            pst.setString(2, endDate);
            rs=pst.executeQuery();
            if(rs.next()){
                String tot=rs.getString("sum(amount)");
                float totl=Float.valueOf(tot);
                String totalAmt=String.valueOf(totl);
                amt.setText("GHS"+totalAmt);
                jLabel4.setVisible(Boolean.TRUE);
                amt.setVisible(Boolean.TRUE);
                //underlineAmount();
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    //monthly total profit
    private void totalPrf(){
        String startdate=((JTextField)fromDate.getDateEditor().getUiComponent()).getText();
        String endDate=((JTextField)toDate.getDateEditor().getUiComponent()).getText();
        try{
            String query="select sum(profit) from sales where date between ? and ?";
            pst=con.prepareStatement(query);
            pst.setString(1, startdate);
            pst.setString(2, endDate);
            rs=pst.executeQuery();
            if(rs.next()){
                String total=rs.getString("sum(profit)");

                DecimalFormat dec=new DecimalFormat("0.00");
                double tranPrf ;

                if(total.contains(".")){
                    tranPrf=Double.valueOf(total+"000");
                }else{
                    tranPrf=Double.valueOf(total+".000");
                }
                
                
                jLabel5.setVisible(Boolean.TRUE);
                Proft.setText("GHS"+String.valueOf(dec.format(tranPrf)));
                Proft.setVisible(Boolean.TRUE);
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
        String endDate=((JTextField)toDate.getDateEditor().getUiComponent()).getText();
        
        try{
            Document document = new Document(PageSize.A4, 36, 36, 0, 180);
                
            //setting report name
            if(desktop.isDirectory()) {
                PdfWriter.getInstance(document, new FileOutputStream(desktop+"\\"+startdate+" - "+endDate+"_sales_report.pdf"));
            }else{
                PdfWriter.getInstance(document, new FileOutputStream(deskOneDrive+"\\"+startdate+" - "+endDate+"_sales_report.pdf"));
            }
            document.open();
                
            //For showing the date the pdf is saved
            Paragraph printHeader= new Paragraph("\r\n Created on: "+date.getText()+"\r\n \r\n", footerFont);
            printHeader.setAlignment(Element.ALIGN_CENTER);
            document.add(printHeader);

            //setting page heading
            Paragraph header=new Paragraph(Menu.businessname.getText()+"\r\n"+ Menu.businessAddress.getText()+"\r\n"+ 
                    Menu.businessLocation.getText()
                +"\r\n"+Menu.businessPhone.getText()+"\r\n" ,headerFont);
            header.setAlignment(Element.ALIGN_CENTER);
            document.add(header);

            //table description
            Paragraph desc=new Paragraph("\r\n Sales Repport from "+startdate+" to "+endDate+"\r\n \r\n",headerFont);;
            desc.setAlignment(Element.ALIGN_CENTER);
            document.add(desc);
                
            //setting table cell heading
            Paragraph heading= new Paragraph("                          Invoice          Amount (GHS)    Profit (GHS)           User                 Date \r\n \r\n", headerFont);
            heading.setAlignment(Element.ALIGN_LEFT);
            document.add(heading);

            //getting data into table
            try{
                String query="select * from sales where date between ? and ?";
                pst=con.prepareStatement(query);
                pst.setString(1, startdate);
                pst.setString(2, endDate);
                rs=pst.executeQuery();
                while(rs.next()){
                    
                    String periodAmt=rs.getString("amount");
                    String pft=rs.getString("profit");
                    
                    DecimalFormat dec=new DecimalFormat("0.00");
                    double tranAmt, tranPrf ;
                    
                    if(periodAmt.contains(".")){
                        tranAmt=Double.valueOf(periodAmt+"000");
                    }else{
                        tranAmt=Double.valueOf(periodAmt+".000");
                    }

                    if(pft.contains(".")){
                        tranPrf=Double.valueOf(pft+"000");
                    }else{
                        tranPrf=Double.valueOf(pft+".000");
                    }
                    
                    
                    PdfPTable table= new PdfPTable(5);// setting the colums to 
                    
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
                Paragraph profit= new Paragraph("\r\n Total Profit from "+startdate+" to "+endDate+": "+ Proft.getText(), headerFont);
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
