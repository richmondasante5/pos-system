
package pos.system;


import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Color;
import java.awt.Cursor;
//import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.awt.print.PageFormat;
import java.awt.print.Printable;
import static java.awt.print.Printable.NO_SUCH_PAGE;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.filechooser.FileSystemView;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;


public class MonthlyReport extends javax.swing.JFrame {

    Connection con= null;
    ResultSet rs= null;
    PreparedStatement pst = null;
    public MonthlyReport() {
        con=DBConnectionFactory.getDBConnect();
        initComponents();
        this.setLocationRelativeTo(null);
        jPanel1.setLayout(null);
        
        mainDate();
      
        jLabel4.setVisible(false);
        jLabel5.setVisible(false);
        tblPanel.setVisible(false);
        amt.setText("");
        Proft.setText("");
        date.setVisible(false);
        AutoCompleteDecorator.decorate(monthCombo);
       Icon();
       con=DBConnectionFactory.getDBConnect();
       company();
       Center_Render();
       
        tranTbl.setOpaque(false);
        tranTbl.getTableHeader().setBackground(Color.orange);
    }
    
    private void mainDate(){
        Format formatter = new SimpleDateFormat("EEEE, dd MMMM, yyyy");
        String today = formatter.format(new Date());
        new Timer(0, (ActionEvent e) -> {
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("hh:mm aa");
        date.setText(today+" "+s.format(d));
        //date.setFont(font.deriveFont(attributes));
        }).start();
    }
    
    //company Details
    private void company(){
        try{
            String sql="select * from settings";
            pst=con.prepareStatement(sql);
            //pst.setString(1, "1");
            rs=pst.executeQuery();
            if(rs.next()){
                String company=rs.getString("company_name");
                String addr=rs.getString("company_address");
                String phone=rs.getString("company_phone");
                String eml=rs.getString("email");
             }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);

        } 
    }
    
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
        monthCombo = new javax.swing.JComboBox<>();
        tblPanel = new javax.swing.JPanel();
        jScrollPane11 = new javax.swing.JScrollPane();
        tranTbl = new javax.swing.JTable();
        jDesktopPane1 = new javax.swing.JDesktopPane();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        Proft = new javax.swing.JLabel();
        amt = new javax.swing.JLabel();
        date = new javax.swing.JLabel();
        filter = new javax.swing.JLabel();
        PrintLbl = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(912, 706));
        setResizable(false);
        getContentPane().setLayout(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(null);

        monthCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select Month", "January", "February", "March", "April", "March", "May", "June", "July", "August", "September", "October", "November", "December" }));
        monthCombo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                monthComboMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                monthComboMouseReleased(evt);
            }
        });
        monthCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                monthComboActionPerformed(evt);
            }
        });
        monthCombo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                monthComboKeyPressed(evt);
            }
        });
        jPanel1.add(monthCombo);
        monthCombo.setBounds(360, 80, 190, 30);

        tblPanel.setBackground(new java.awt.Color(255, 255, 255));
        tblPanel.setLayout(null);

        tranTbl.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        this.hide();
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
        jScrollPane11.setBounds(0, 10, 830, 460);

        jDesktopPane1.setBackground(new java.awt.Color(255, 255, 255));

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Total  Amount Received");
        jDesktopPane1.add(jLabel4);
        jLabel4.setBounds(250, 10, 140, 14);

        jLabel5.setBackground(new java.awt.Color(255, 255, 255));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Total Profit");
        jDesktopPane1.add(jLabel5);
        jLabel5.setBounds(480, 10, 90, 14);

        Proft.setBackground(new java.awt.Color(255, 255, 255));
        Proft.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        Proft.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        Proft.setText("prof");
        jDesktopPane1.add(Proft);
        Proft.setBounds(450, 30, 140, 30);

        amt.setBackground(new java.awt.Color(255, 255, 255));
        amt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        amt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        amt.setText("amt");
        jDesktopPane1.add(amt);
        amt.setBounds(240, 30, 140, 30);

        tblPanel.add(jDesktopPane1);
        jDesktopPane1.setBounds(10, 480, 820, 90);

        jPanel1.add(tblPanel);
        tblPanel.setBounds(40, 130, 840, 610);

        date.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        date.setForeground(new java.awt.Color(153, 153, 153));
        date.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        date.setText("date/ time");
        jPanel1.add(date);
        date.setBounds(730, 80, 80, 20);

        filter.setBackground(new java.awt.Color(255, 255, 255));
        filter.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/Filter_20px use.png"))); // NOI18N
        filter.setText("Filter");
        filter.setToolTipText("Select month to filter transactions");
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
        jPanel1.add(filter);
        filter.setBounds(550, 80, 49, 30);

        PrintLbl.setBackground(new java.awt.Color(255, 255, 255));
        PrintLbl.setText("Save");
        PrintLbl.setToolTipText("Save as PDF");
        PrintLbl.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        PrintLbl.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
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
        jPanel1.add(PrintLbl);
        PrintLbl.setBounds(640, 80, 60, 30);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(null);

        jLabel1.setBackground(new java.awt.Color(153, 153, 153));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("MONTHLY REPORT");
        jPanel2.add(jLabel1);
        jLabel1.setBounds(-20, -10, 910, 30);

        jPanel1.add(jPanel2);
        jPanel2.setBounds(30, 20, 880, 30);

        getContentPane().add(jPanel1);
        jPanel1.setBounds(0, 0, 920, 720);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tranTblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tranTblMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_tranTblMouseMoved

    private void tranTblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tranTblMouseClicked

    }//GEN-LAST:event_tranTblMouseClicked

    private void tranTblMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tranTblMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_tranTblMouseReleased

    private void monthComboMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_monthComboMouseClicked
        String mth=(String)monthCombo.getSelectedItem();
    }//GEN-LAST:event_monthComboMouseClicked

    private void monthComboMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_monthComboMouseReleased
        //counter();        // TODO add your handling code here:
    }//GEN-LAST:event_monthComboMouseReleased

    private void monthComboKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_monthComboKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            counter();
        }
    }//GEN-LAST:event_monthComboKeyPressed

    private void PrintLblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintLblMouseMoved
       PrintLbl.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_PrintLblMouseMoved

    private void PrintLblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintLblMouseClicked
        try{
            String query="select count(transaction_id) from sales where month=?";
            pst=con.prepareStatement(query);
            pst.setString(1, monthCombo.getSelectedItem().toString());
            rs=pst.executeQuery();
            if(rs.next()){
                String cnt=rs.getString("count(transaction_id)");
                int count=Integer.parseInt(cnt);
                if(count>0){
                     monthSave();
                }else{
                    JOptionPane.showMessageDialog(null, "No transaction record to save/print for "+monthCombo.getSelectedItem().toString());
                }
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
        
        
        
        
        
        /*if(tranTbl.getRowCount()<1){
            JOptionPane.showMessageDialog(null, "Nothing to print");
        }else{
            //print();
            monthSave();
        }*/
        
    }//GEN-LAST:event_PrintLblMouseClicked

    private void PrintLblMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintLblMouseEntered
        PrintLbl.setForeground(Color.lightGray);
    }//GEN-LAST:event_PrintLblMouseEntered

    private void PrintLblMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_PrintLblMouseExited
         PrintLbl.setForeground(Color.black);
    }//GEN-LAST:event_PrintLblMouseExited

    private void filterMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_filterMouseExited
        filter.setForeground(Color.black);
    }//GEN-LAST:event_filterMouseExited

    private void filterMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_filterMouseEntered
        filter.setForeground(Color.lightGray);
    }//GEN-LAST:event_filterMouseEntered

    private void filterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_filterMouseClicked
        counter();
    }//GEN-LAST:event_filterMouseClicked

    private void filterMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_filterMouseMoved
       
    }//GEN-LAST:event_filterMouseMoved

    private void monthComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_monthComboActionPerformed
       counter();
    }//GEN-LAST:event_monthComboActionPerformed

   
    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new MonthlyReport().setVisible(true);
            }
        });
    }

    private void Icon() {
       setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("logo.jpeg")));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel PrintLbl;
    private javax.swing.JLabel Proft;
    private javax.swing.JLabel amt;
    private javax.swing.JLabel date;
    private javax.swing.JLabel filter;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane11;
    private javax.swing.JComboBox<String> monthCombo;
    private javax.swing.JPanel tblPanel;
    private javax.swing.JTable tranTbl;
    // End of variables declaration//GEN-END:variables
    
    
    public static Font headerFont=new Font(FontFamily.TIMES_ROMAN,12.0f,Font.BOLD,BaseColor.BLACK);
    public static Font bodyFont=new Font(FontFamily.TIMES_ROMAN,12.0f, Font.NORMAL,BaseColor.BLACK);
    public static Font footerFont=new Font(FontFamily.COURIER,8.0f, Font.ITALIC,BaseColor.GRAY);
    //for the report header and footer
    //for the report header and footer
    //public static String sinaiPdfHading="ESSUMAN VENTURES \r\n BEREKUM MUNICIPAL \r\n BONO REGION \r\n GHANA";
    
    
    //creating default folders
    public static File desktop = new File(System.getProperty("user.home"), "Desktop\\POS\\Main Report");// for non-one drive users
    public static File deskOneDrive = new File(System.getProperty("user.home"), "OneDrive\\Desktop\\POS\\Main Report");// for one drive usr 
    
    private void counter(){
        String tranMonth=(String)monthCombo.getSelectedItem();
        try{
            String query="select count(transaction_id) from sales where month=?";
            pst=con.prepareStatement(query);
            pst.setString(1, tranMonth);
            rs=pst.executeQuery();
            if(rs.next()){
                String count=rs.getString("count(transaction_id)");
                int counter=Integer.parseInt(count);
                if(counter > 0){
                    DefaultTableModel dtm = (DefaultTableModel) tranTbl.getModel();
                    int rowcount=counter;
                    dtm.setRowCount(rowcount);
                    tranTbl.setModel(dtm);
                    int i=0;
                    try{
                        String SQL="select * from sales where month=?";
                        pst=con.prepareStatement(SQL);
                        pst.setString(1, tranMonth);
                        rs=pst.executeQuery();
                        while(rs.next()){
                            Center_Render();
                            
                            String amount=rs.getString("amount");
                            String prf=rs.getString("profit");
                            
                            DecimalFormat dec= new DecimalFormat("0.00");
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
                       
                        
                        /*Font font = txtmonth.getFont();
                        Map attributes = font.getAttributes();
                        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
                        txtmonth.setFont(font.deriveFont(attributes));*/
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(null, ex);
                    }
                }else{
                     JOptionPane.showMessageDialog(null, "No transaction in "+tranMonth);
                }
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    //monthly total Amount
    
    
    private void totalAmt(){
        String details=(String)monthCombo.getSelectedItem();
        try{
            String query="select sum(amount) from sales where month=?";
            pst=con.prepareStatement(query);
            pst.setString(1, details);
            rs=pst.executeQuery();
            if(rs.next()){
                String total=rs.getString("sum(amount)");
                
                DecimalFormat dec= new DecimalFormat("0.00");
                double profit;
                if(total.contains(".")){
                    profit=Double.valueOf(total+"000");
                }else{
                    profit=Double.valueOf(total+".000");
                }
                
                amt.setText("GHS "+String.valueOf(dec.format(profit)));
                jLabel4.setVisible(Boolean.TRUE);
                //underlineAmount();
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    //monthly total profit
    private void totalPrf(){
        String details=(String)monthCombo.getSelectedItem();
        try{
            String query="select sum(profit) from sales where month=?";
            pst=con.prepareStatement(query);
            pst.setString(1, details);
            rs=pst.executeQuery();
            if(rs.next()){
                String total=rs.getString("sum(profit)");
                DecimalFormat dec= new DecimalFormat("0.00");
                double profit;
                if(total.contains(".")){
                    profit=Double.valueOf(total+"000");
                }else{
                    profit=Double.valueOf(total+".000");
                }
                jLabel5.setVisible(Boolean.TRUE);
                Proft.setText("GHS "+String.valueOf(dec.format(profit)));
                underlineAmount();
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
               
                monthCombo.setVisible(Boolean.FALSE);
                
                job.print();
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }else{
        
             
             filter.setVisible(Boolean.TRUE);
             monthCombo.setVisible(Boolean.TRUE);
        }
    }
 //underlining the total profit
    private void underlineAmount() {
       /* Font font = Proft.getFont();
        Map attributes = font.getAttributes();
        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        Proft.setFont(font.deriveFont(attributes));
        
        Font FONT = amt.getFont();
        Map ATTRIBUTE = font.getAttributes();
        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        amt.setFont(font.deriveFont(ATTRIBUTE));*/
    }
    
    
    private void createFolders(){
        File desktop = new File(System.getProperty("user.home"), "Desktop");
        String directoryPath= String.valueOf(desktop+"POS\\Main Report");
        String photoDirectory= String.valueOf(desktop+"POS\\Photos");
        try{  
            //for report folder
            File file = new File(directoryPath);
            if(!file.isDirectory()) {
                String folderName = "POS\\Main Report"; 
                Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(), folderName).toFile().mkdirs(); 
            }

            //for photo folder
            File filePhoto = new File(photoDirectory);

            if(!filePhoto.isDirectory()) {
                String folderName = "MT SINAI\\Photos"; 
                //Paths.get(FileSystemView.getFileSystemView().getHomeDirectory().getAbsolutePath(), folderName).toFile().mkdirs(); 
            }
            
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    
    //saving monthly sales pdf
      private void monthSave(){
        try{
            String month=monthCombo.getSelectedItem().toString();
            
            if("Select Month".equalsIgnoreCase(month)){
                JOptionPane.showMessageDialog(null, "Invalid Month");
            }else{
                Document document = new Document(PageSize.A4, 36, 36, 0, 180);
                
                //setting report name
                if(desktop.isDirectory()) {
                    PdfWriter.getInstance(document, new FileOutputStream(desktop+"\\"+month+"_sales_report.pdf"));
                }else{
                    PdfWriter.getInstance(document, new FileOutputStream(deskOneDrive+"\\"+month+"_sales_report.pdf"));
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
                Paragraph desc=new Paragraph("\r\n Sales Repport for "+month+"\r\n \r\n",headerFont);;
                desc.setAlignment(Element.ALIGN_CENTER);
                document.add(desc);
                
                //setting table cell heading
                Paragraph heading= new Paragraph("                          Invoice          Amount (GHS)    Profit (GHS)           User                 Date \r\n \r\n", headerFont);
                heading.setAlignment(Element.ALIGN_LEFT);
                document.add(heading);
                
                //getting data into table
                try{
                    int i=0;
                   String query="select * from sales where month=?";
                    pst=con.prepareStatement(query);
                    pst.setString(1, month);
                    rs=pst.executeQuery();
                    while(rs.next()){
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
                        Paragraph para2=new Paragraph(String.valueOf(dec.format(tranAmt)), bodyFont);
                        Paragraph para3=new Paragraph(String.valueOf(dec.format(tranPrf)), bodyFont);
                        Paragraph para4=new Paragraph(rs.getString("cashier"), bodyFont);
                        Paragraph para5=new Paragraph(rs.getString("date"), bodyFont);
                        
                        table.addCell(para);
                        table.addCell(para2);
                        table.addCell(para3);
                        table.addCell(para4);
                        table.addCell(para5);
                        document.add(table);
                    }
                    Paragraph profit= new Paragraph("\r\n Total Profit for "+month+": "+Proft.getText(), headerFont);
                    profit.setAlignment(Element.ALIGN_CENTER);
                    document.add(profit);
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
                document.close();//closing all opened documents
                JOptionPane.showMessageDialog(null, "Report saved");
            } 
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
      }
    
    
}