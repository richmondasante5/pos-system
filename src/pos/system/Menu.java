
package pos.system;

import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Font;
//import com.lowagie.text.Document;

import com.placeholder.PlaceHolder;
//import com.sun.xml.internal.txw2.Document;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DecimalFormat;
import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Random;
import static javax.swing.JFrame.EXIT_ON_CLOSE;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.Timer;
import static javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE;
import javax.swing.filechooser.FileSystemView;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
//import javax.swing.text.Document;
import org.jdesktop.swingx.autocomplete.AutoCompleteDecorator;
import static pos.system.DailyReport.headerFont;
//import org.w3c.dom.Document;

/**
 *
 * @author asant
 */
public final class Menu extends javax.swing.JFrame {
    Connection con=null;
    ResultSet rs=null;
    PreparedStatement pst = null;
    public Menu() {
        initComponents();
        con=DBConnectionFactory.getDBConnect();
        Icon();
        mainDate();
        showDate();
        showTime();
        center();
        hide_components();
        business_data();
        catShow();
        get_productCode();
        products();
        addToCombo();//adding products to combo in sales 
        addprod_filter();
        totalCust();
        customers();
        productCode();//generating order number from product
        allTransactions();
        totalSuppliers();
        allUsers();
        idGenerator();  
        close();//closing the window
        comboEvt();
        createFolders();
        tranDate.setDate(new Date());
        
        
   
        createFolders();
        tranDate.setDate(new Date());
        
        
        
        PlaceHolder cat= new PlaceHolder(cartName, "Enter Category Name...");
        PlaceHolder customer= new PlaceHolder(custName, "Enter Customer Name");
        PlaceHolder emp= new PlaceHolder(empsearch, "Search Employee");
        PlaceHolder customerName= new PlaceHolder(custName, "Enter customer Name");
        PlaceHolder findProd= new PlaceHolder(search, "Search product");
        PlaceHolder findCust= new PlaceHolder(custSearch, "Search customer");
        PlaceHolder srch= new PlaceHolder(filter, "Filter transaction");
        PlaceHolder supl= new PlaceHolder(supSearch, "Search Supplier");
        
        AutoCompleteDecorator.decorate(userGENDER);
        AutoCompleteDecorator.decorate(userPOSITION);
        AutoCompleteDecorator.decorate(salesCombo);
        AutoCompleteDecorator.decorate(printCombo);
        AutoCompleteDecorator.decorate(sumaryCombo);
        AutoCompleteDecorator.decorate(categories);
        AutoCompleteDecorator.decorate(prodcat_combo);
        AutoCompleteDecorator.decorate(salesCombo);
        AutoCompleteDecorator.decorate(prod_filter);
        
       
        product_Tbl.getTableHeader().setOpaque(false);
        product_Tbl.getTableHeader().setBackground(Color.orange);
        
        reportTbl.getTableHeader().setOpaque(false);
        reportTbl.getTableHeader().setBackground(Color.orange);
        
        reportTracerTbl.getTableHeader().setOpaque(false);
        reportTracerTbl.getTableHeader().setBackground(Color.yellow);
        
        usersTbl.getTableHeader().setOpaque(false);
        usersTbl.getTableHeader().setBackground(Color.orange);
        
        suppliers_TBL.getTableHeader().setOpaque(false);
        suppliers_TBL.getTableHeader().setBackground(Color.orange);
        
        custTbl.getTableHeader().setOpaque(false);
        custTbl.getTableHeader().setBackground(Color.orange);
        
        salesTbl.getTableHeader().setOpaque(false);
        salesTbl.getTableHeader().setBackground(Color.orange);
        

        
    }
    
    
    private void hide_components(){
        date.setVisible(false);
        user_id.setVisible(false);
        cashPanel.setVisible(false);
        amtDescri.setVisible(false);
        invDate.setVisible(false);
        jLabel75.setVisible(false);
        lblInvoive.setVisible(false);
        jPanel29.setVisible(false);
        jPanel5.setVisible(false);
        supPhone.setVisible(false);
        notifySmall.setVisible(false);
        proNotify.setVisible(false);
        CC.setVisible(false);
        viewMonth.setVisible(false);
        CODE.setVisible(false);
        tranID.setVisible(false);
        supPhone.setVisible(false);
        totAmtLbl.setVisible(false);
        totProfitLbl.setVisible(false);
        jPanel9.setVisible(false);
        userID.setVisible(false);
        jPanel6.setVisible(false);
    }
    
    private void Icon() {
        setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("logo.jpeg")));
    }
    //creating company name
    private void business_data(){
        try{
            String sql="select * from settings";
            pst=con.prepareStatement(sql);
            rs=pst.executeQuery();
            if(rs.next()){
                compname.setText(rs.getString("company_name"));
                businessname.setText(rs.getString("company_name"));
                businessAddress.setText(rs.getString("company_address"));
                businessLocation.setText(rs.getString("location"));
                businessPhone.setText(rs.getString("company_phone"));
                businessMail.setText(rs.getString("email"));
                
                this.setTitle(compname.getText()+" Point of Sales System");
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);

        } 
    }
    private void mainDate(){
        Format formatter = new SimpleDateFormat("EEEE, dd MMMM, yyyy");
        String today = formatter.format(new Date());
        date_Time.setText(today);
        //System.out.println("Today : " + today);
    
    }
    
    //date and time
    void showDate() {
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
       date.setText(s.format(d));
       
    }

    void showTime() {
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
    
    //centering the header items of every table
    private void center(){
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment( JLabel.CENTER );
    }
    
    private void comboEvt(){
        String item=(String)salesCombo.getSelectedItem();
        if(salesCombo.getSelectedIndex()>1){
             try{
                 addSales();
             }catch(Exception ex){
                 JOptionPane.showMessageDialog(null, ex);
             }
         }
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
    
    
    
     private void checkCat(){
        try{
           if(!"".equalsIgnoreCase(cartName.getText())|| "Enter Category Name".equalsIgnoreCase(cartName.getText())){
               String query="select name from category where name like?";
               pst=con.prepareStatement(query);
               pst.setString(1, '%'+cartName.getText()+'%');
               rs=pst.executeQuery();
               if(rs.next()){
                   JOptionPane.showMessageDialog(null, "Category already exist");
               }else{
                   categories.removeAllItems();
                   addCart();
                   cartName.setText("");
               }
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
     
     
    private void addCart(){
       if("".equals(cartName.getText())|| "Enter Category Name...".equalsIgnoreCase(cartName.getText())){
           JOptionPane.showMessageDialog(null, "Enter category name");
       }else{
            if (JOptionPane.showConfirmDialog(null, 
                "Saving Category?", "New Category?", 
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                try{
                    String prod_categ=cartName.getText().toLowerCase().substring(0, 1).toUpperCase() + cartName.getText().substring(1);
                    String query="insert into category(name) values(?)";
                    pst=con.prepareStatement(query);
                    pst.setString(1, prod_categ);
                    pst.execute();
                    JOptionPane.showMessageDialog(null, "New category added");
                    catShow();
                    PlaceHolder cat= new PlaceHolder(cartName, "Enter Category Name...");
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
            }
        }
    }
   
    public void catShow(){
       try{
            String query="select * from category order by name ASC";
            pst=con.prepareStatement(query);
            rs=pst.executeQuery();
            
            while(rs.next()){
               String cat=rs.getString("name");
               categories.addItem(cat);
               //prodcat_combo.removeAllItems();
               prodcat_combo.addItem(cat);
            }
        }catch(SQLException ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    
    
  
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        topnav = new javax.swing.JPanel();
        welcomeUser1 = new javax.swing.JLabel();
        showUser = new javax.swing.JLabel();
        user_id = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        date_Time = new javax.swing.JLabel();
        date = new javax.swing.JTextField();
        time = new javax.swing.JLabel();
        compname = new javax.swing.JLabel();
        sidebar = new javax.swing.JPanel();
        product_Label = new javax.swing.JLabel();
        prod_Label = new javax.swing.JLabel();
        sell_Label = new javax.swing.JLabel();
        sup_Label = new javax.swing.JLabel();
        custLabel = new javax.swing.JLabel();
        dash_Label = new javax.swing.JLabel();
        sales_rtp = new javax.swing.JLabel();
        jLabel64 = new javax.swing.JLabel();
        users_Label = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        settings_Label = new javax.swing.JLabel();
        userac_Lbl = new javax.swing.JLabel();
        logout_Label = new javax.swing.JLabel();
        home_lbl = new javax.swing.JLabel();
        cardpanel = new javax.swing.JPanel();
        home = new javax.swing.JPanel();
        jPanel30 = new javax.swing.JPanel();
        jLabel57 = new javax.swing.JLabel();
        jLabel58 = new javax.swing.JLabel();
        jLabel74 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        dashboard = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jPanel27 = new javax.swing.JPanel();
        jPanel24 = new javax.swing.JPanel();
        jDesktopPane2 = new javax.swing.JDesktopPane();
        jPanel15 = new javax.swing.JPanel();
        jPanel25 = new javax.swing.JPanel();
        jPanel26 = new javax.swing.JPanel();
        monthlyRpt = new javax.swing.JLabel();
        dash_Filter = new javax.swing.JLabel();
        notify = new javax.swing.JLabel();
        stock = new javax.swing.JLabel();
        notifySmall = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        exp_red = new javax.swing.JLabel();
        lowstock1 = new javax.swing.JLabel();
        jLabel55 = new javax.swing.JLabel();
        totalProduct1 = new javax.swing.JLabel();
        proNotify = new javax.swing.JLabel();
        CC = new javax.swing.JLabel();
        viewMonth = new javax.swing.JLabel();
        jLabel67 = new javax.swing.JLabel();
        jLabel78 = new javax.swing.JLabel();
        jPanel28 = new javax.swing.JPanel();
        sumaryCombo = new javax.swing.JComboBox<>();
        expierd_notify = new javax.swing.JLabel();
        stock_notify = new javax.swing.JLabel();
        totalpro_notify = new javax.swing.JLabel();
        products = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        prodname = new javax.swing.JTextField();
        expDate = new com.toedter.calendar.JDateChooser();
        sellPx = new javax.swing.JTextField();
        proQty = new javax.swing.JSpinner();
        minQty = new javax.swing.JSpinner();
        supp = new javax.swing.JTextField();
        proSave = new javax.swing.JButton();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel49 = new javax.swing.JLabel();
        jLabel50 = new javax.swing.JLabel();
        jLabel51 = new javax.swing.JLabel();
        prodcat_combo = new javax.swing.JComboBox<>();
        jLabel59 = new javax.swing.JLabel();
        jScrollPane12 = new javax.swing.JScrollPane();
        description = new javax.swing.JTextArea();
        jLabel48 = new javax.swing.JLabel();
        costPx = new javax.swing.JTextField();
        jScrollPane4 = new javax.swing.JScrollPane();
        product_Tbl = new javax.swing.JTable();
        jPanel19 = new javax.swing.JPanel();
        search = new javax.swing.JTextField();
        jButton5 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel42 = new javax.swing.JLabel();
        jLabel37 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        notifyPanel = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        totalProduct = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        exp = new javax.swing.JLabel();
        lowstock = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();
        jPanel29 = new javax.swing.JPanel();
        jLabel40 = new javax.swing.JLabel();
        updateCode = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        newProductCode = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        jLabel76 = new javax.swing.JLabel();
        prod_filter = new javax.swing.JComboBox<>();
        sell_product = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        CODE = new javax.swing.JTextField();
        tranID = new javax.swing.JTextField();
        addProdButton = new javax.swing.JButton();
        qtySpinner = new javax.swing.JSpinner();
        salesCombo = new javax.swing.JComboBox<>();
        save = new javax.swing.JButton();
        delete = new javax.swing.JButton();
        cashPanel = new javax.swing.JPanel();
        cashPd = new javax.swing.JTextField();
        custName = new javax.swing.JTextField();
        okBtn = new javax.swing.JButton();
        totalProdCost = new javax.swing.JTextField();
        jLabel34 = new javax.swing.JLabel();
        jScrollPane10 = new javax.swing.JScrollPane();
        salesTbl = new javax.swing.JTable();
        jLabel70 = new javax.swing.JLabel();
        salesReport = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jLabel71 = new javax.swing.JLabel();
        invDate = new javax.swing.JLabel();
        printCombo = new javax.swing.JComboBox<>();
        jPanel20 = new javax.swing.JPanel();
        filter = new javax.swing.JTextField();
        tranDate = new com.toedter.calendar.JDateChooser();
        searchBtn = new javax.swing.JButton();
        jScrollPane5 = new javax.swing.JScrollPane();
        reportTbl = new javax.swing.JTable();
        TotAmt = new javax.swing.JLabel();
        TotProfit = new javax.swing.JLabel();
        jLabel72 = new javax.swing.JLabel();
        amtDescri = new javax.swing.JLabel();
        jLabel73 = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        reportTracerTbl = new javax.swing.JTable();
        lblInvoive = new javax.swing.JLabel();
        totProfitLbl = new javax.swing.JLabel();
        totAmtLbl = new javax.swing.JLabel();
        jLabel75 = new javax.swing.JLabel();
        jButton6 = new javax.swing.JButton();
        invoiceNum = new javax.swing.JLabel();
        users = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        userNAME = new javax.swing.JTextField();
        userPHONE = new javax.swing.JTextField();
        jLabel28 = new javax.swing.JLabel();
        jLabel29 = new javax.swing.JLabel();
        jLabel30 = new javax.swing.JLabel();
        jLabel31 = new javax.swing.JLabel();
        saveUser = new javax.swing.JButton();
        jLabel32 = new javax.swing.JLabel();
        userPOSITION = new javax.swing.JComboBox<>();
        userGENDER = new javax.swing.JComboBox<>();
        userDOB = new com.toedter.calendar.JDateChooser();
        jButton4 = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();
        jPanel16 = new javax.swing.JPanel();
        photo = new javax.swing.JLabel();
        jButton14 = new javax.swing.JButton();
        jPanel11 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jPanel9 = new javax.swing.JPanel();
        usp = new javax.swing.JTextField();
        path = new javax.swing.JTextField();
        userID = new javax.swing.JTextField();
        uidHide = new javax.swing.JPanel();
        tableID = new javax.swing.JLabel();
        jLabel65 = new javax.swing.JLabel();
        jPanel12 = new javax.swing.JPanel();
        empsearch = new javax.swing.JTextField();
        delUser = new javax.swing.JButton();
        jScrollPane13 = new javax.swing.JScrollPane();
        usersTbl = new javax.swing.JTable();
        warningPanel = new javax.swing.JPanel();
        suppliers = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        fullname = new javax.swing.JTextField();
        address = new javax.swing.JTextField();
        contact = new javax.swing.JTextField();
        contPerson = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        note = new javax.swing.JTextArea();
        jButton12 = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        jLabel27 = new javax.swing.JLabel();
        total = new javax.swing.JTextField();
        supSearch = new javax.swing.JTextField();
        jButton11 = new javax.swing.JButton();
        jScrollPane9 = new javax.swing.JScrollPane();
        suppliers_TBL = new javax.swing.JTable();
        jPanel8 = new javax.swing.JPanel();
        suppName = new javax.swing.JTextField();
        supAddress = new javax.swing.JTextField();
        totalAmt = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        saveSupp = new javax.swing.JButton();
        jLabel21 = new javax.swing.JLabel();
        cotPerson = new javax.swing.JTextField();
        supContact = new javax.swing.JTextField();
        jLabel22 = new javax.swing.JLabel();
        suppNotes = new javax.swing.JTextField();
        jButton7 = new javax.swing.JButton();
        jPanel13 = new javax.swing.JPanel();
        jLabel33 = new javax.swing.JLabel();
        totSup = new javax.swing.JTextField();
        supPhone = new javax.swing.JTextField();
        customers = new javax.swing.JPanel();
        jPanel21 = new javax.swing.JPanel();
        jScrollPane8 = new javax.swing.JScrollPane();
        custTbl = new javax.swing.JTable();
        custSearch = new javax.swing.JTextField();
        removeCUST = new javax.swing.JButton();
        jPanel22 = new javax.swing.JPanel();
        custname = new javax.swing.JTextField();
        custAddress = new javax.swing.JTextField();
        custProduct = new javax.swing.JTextField();
        jLabel38 = new javax.swing.JLabel();
        jLabel39 = new javax.swing.JLabel();
        jLabel41 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel52 = new javax.swing.JLabel();
        custContact = new javax.swing.JTextField();
        jLabel53 = new javax.swing.JLabel();
        jScrollPane6 = new javax.swing.JScrollPane();
        custNote = new javax.swing.JTextArea();
        custAmt = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        payDate = new com.toedter.calendar.JDateChooser();
        saveCust = new javax.swing.JButton();
        jLabel77 = new javax.swing.JLabel();
        jPanel23 = new javax.swing.JPanel();
        jLabel54 = new javax.swing.JLabel();
        custPhone = new javax.swing.JTextField();
        totalCust = new javax.swing.JTextField();
        settings = new javax.swing.JPanel();
        jPanel35 = new javax.swing.JPanel();
        setting_card = new javax.swing.JPanel();
        bus_data = new javax.swing.JPanel();
        jLabel60 = new javax.swing.JLabel();
        jLabel61 = new javax.swing.JLabel();
        jLabel62 = new javax.swing.JLabel();
        jLabel63 = new javax.swing.JLabel();
        saveComp = new javax.swing.JButton();
        businessAddress = new javax.swing.JTextField();
        businessPhone = new javax.swing.JTextField();
        businessLocation = new javax.swing.JTextField();
        businessname = new javax.swing.JTextField();
        jLabel69 = new javax.swing.JLabel();
        jLabel66 = new javax.swing.JLabel();
        businessMail = new javax.swing.JTextField();
        prodCategory = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        categories = new javax.swing.JComboBox<>();
        jButton2 = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        cartName = new javax.swing.JTextField();
        loginBtn = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        catBtn = new javax.swing.JButton();
        buzData = new javax.swing.JButton();
        jLabel68 = new javax.swing.JLabel();
        frameBg = new javax.swing.JPanel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Point of Sales System");
        setBackground(new java.awt.Color(0, 0, 0));
        setIconImages(null);
        setMinimumSize(new java.awt.Dimension(1310, 650));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        topnav.setBackground(new java.awt.Color(26, 76, 128));
        topnav.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        topnav.setLayout(null);

        welcomeUser1.setBackground(new java.awt.Color(255, 255, 255));
        welcomeUser1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        welcomeUser1.setForeground(new java.awt.Color(255, 255, 255));
        welcomeUser1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        topnav.add(welcomeUser1);
        welcomeUser1.setBounds(1130, 10, 40, 50);

        showUser.setForeground(new java.awt.Color(255, 255, 255));
        showUser.setText("User");
        topnav.add(showUser);
        showUser.setBounds(990, 10, 230, 40);

        user_id.setForeground(new java.awt.Color(255, 255, 255));
        user_id.setText("User ID");
        topnav.add(user_id);
        user_id.setBounds(840, 10, 80, 40);

        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/user_30px.png"))); // NOI18N
        topnav.add(jLabel2);
        jLabel2.setBounds(950, 10, 30, 40);

        date_Time.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        date_Time.setForeground(new java.awt.Color(255, 255, 255));
        date_Time.setText("jLabel54");
        topnav.add(date_Time);
        date_Time.setBounds(20, 10, 400, 40);

        date.setBackground(new java.awt.Color(0, 153, 153));
        date.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        date.setForeground(new java.awt.Color(255, 255, 255));
        date.setText("date");
        topnav.add(date);
        date.setBounds(290, 20, 90, 20);

        time.setFont(new java.awt.Font("Segoe UI", 0, 24)); // NOI18N
        time.setForeground(new java.awt.Color(255, 255, 255));
        time.setText("time");
        topnav.add(time);
        time.setBounds(460, 10, 120, 30);

        compname.setBackground(new java.awt.Color(255, 255, 255));
        compname.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        compname.setForeground(new java.awt.Color(255, 255, 255));
        compname.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        compname.setText("Company Name");
        topnav.add(compname);
        compname.setBounds(600, 10, 310, 30);

        getContentPane().add(topnav, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1670, 60));

        sidebar.setBackground(new java.awt.Color(26, 76, 128));
        sidebar.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        sidebar.setMinimumSize(new java.awt.Dimension(150, 715));
        sidebar.setPreferredSize(new java.awt.Dimension(165, 715));

        product_Label.setForeground(new java.awt.Color(255, 255, 255));
        product_Label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/product_25px.png"))); // NOI18N
        product_Label.setText("Products");
        product_Label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        product_Label.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                product_LabelMouseMoved(evt);
            }
        });
        product_Label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                product_LabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                product_LabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                product_LabelMouseExited(evt);
            }
        });

        prod_Label.setForeground(new java.awt.Color(255, 255, 255));
        prod_Label.setText("Visitors");
        prod_Label.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                prod_LabelMouseMoved(evt);
            }
        });
        prod_Label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                prod_LabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                prod_LabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                prod_LabelMouseExited(evt);
            }
        });

        sell_Label.setForeground(new java.awt.Color(255, 255, 255));
        sell_Label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/sell_25px.png"))); // NOI18N
        sell_Label.setText("Sell Product");
        sell_Label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        sell_Label.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                sell_LabelMouseMoved(evt);
            }
        });
        sell_Label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                sell_LabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                sell_LabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                sell_LabelMouseExited(evt);
            }
        });

        sup_Label.setForeground(new java.awt.Color(255, 255, 255));
        sup_Label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/supplier_25px.png"))); // NOI18N
        sup_Label.setText("Suppliers");
        sup_Label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        sup_Label.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                sup_LabelMouseMoved(evt);
            }
        });
        sup_Label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                sup_LabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                sup_LabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                sup_LabelMouseExited(evt);
            }
        });

        custLabel.setForeground(new java.awt.Color(255, 255, 255));
        custLabel.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/attract_customers_25px.png"))); // NOI18N
        custLabel.setText("Customers");
        custLabel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        custLabel.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                custLabelMouseMoved(evt);
            }
        });
        custLabel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                custLabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                custLabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                custLabelMouseExited(evt);
            }
        });

        dash_Label.setForeground(new java.awt.Color(255, 255, 255));
        dash_Label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/Dashboard_25px.png"))); // NOI18N
        dash_Label.setText("Dashboard");
        dash_Label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        dash_Label.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                dash_LabelMouseMoved(evt);
            }
        });
        dash_Label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dash_LabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dash_LabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dash_LabelMouseExited(evt);
            }
        });

        sales_rtp.setForeground(new java.awt.Color(255, 255, 255));
        sales_rtp.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/Combo Chart_25px white.png"))); // NOI18N
        sales_rtp.setText("Sales Report");
        sales_rtp.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        sales_rtp.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                sales_rtpMouseMoved(evt);
            }
        });
        sales_rtp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                sales_rtpMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                sales_rtpMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                sales_rtpMouseExited(evt);
            }
        });

        jLabel64.setBackground(new java.awt.Color(0, 153, 153));
        jLabel64.setForeground(new java.awt.Color(255, 255, 255));
        jLabel64.setText("Logout");
        jLabel64.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel64MouseClicked(evt);
            }
        });

        users_Label.setForeground(new java.awt.Color(255, 255, 255));
        users_Label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/users_25px.png"))); // NOI18N
        users_Label.setText("Users");
        users_Label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        users_Label.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                users_LabelMouseMoved(evt);
            }
        });
        users_Label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                users_LabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                users_LabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                users_LabelMouseExited(evt);
            }
        });

        jLabel36.setBackground(new java.awt.Color(0, 102, 102));
        jLabel36.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel36.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel36.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel36MouseClicked(evt);
            }
        });

        settings_Label.setBackground(new java.awt.Color(0, 153, 153));
        settings_Label.setForeground(new java.awt.Color(255, 255, 255));
        settings_Label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/settings_25px.png"))); // NOI18N
        settings_Label.setText("Settings");
        settings_Label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        settings_Label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                settings_LabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                settings_LabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                settings_LabelMouseExited(evt);
            }
        });

        userac_Lbl.setBackground(new java.awt.Color(0, 153, 153));
        userac_Lbl.setForeground(new java.awt.Color(255, 255, 255));
        userac_Lbl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/security_configuration_25px.png"))); // NOI18N
        userac_Lbl.setText("User Account");
        userac_Lbl.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        userac_Lbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                userac_LblMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                userac_LblMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                userac_LblMouseExited(evt);
            }
        });

        logout_Label.setBackground(new java.awt.Color(0, 153, 153));
        logout_Label.setForeground(new java.awt.Color(255, 255, 255));
        logout_Label.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/Logout_25px.png"))); // NOI18N
        logout_Label.setText("Logout");
        logout_Label.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        logout_Label.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                logout_LabelMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                logout_LabelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                logout_LabelMouseExited(evt);
            }
        });

        home_lbl.setForeground(new java.awt.Color(255, 255, 255));
        home_lbl.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/Home_25px.png"))); // NOI18N
        home_lbl.setText("Home");
        home_lbl.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        home_lbl.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                home_lblMouseMoved(evt);
            }
        });
        home_lbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                home_lblMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                home_lblMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                home_lblMouseExited(evt);
            }
        });

        javax.swing.GroupLayout sidebarLayout = new javax.swing.GroupLayout(sidebar);
        sidebar.setLayout(sidebarLayout);
        sidebarLayout.setHorizontalGroup(
            sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(product_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(sell_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(6, 6, 6)
                .addComponent(prod_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(sidebarLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(sales_rtp, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(sidebarLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(sup_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(sidebarLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(custLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(sidebarLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(users_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(sidebarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(userac_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(logout_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel64, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(sidebarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(settings_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(sidebarLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(dash_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
            .addGroup(sidebarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(home_lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        sidebarLayout.setVerticalGroup(
            sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sidebarLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(home_lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(dash_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11)
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addComponent(product_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11)
                        .addComponent(sell_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addGap(31, 31, 31)
                        .addComponent(prod_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(11, 11, 11)
                .addComponent(sales_rtp, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(sup_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11)
                .addComponent(custLabel, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11)
                .addComponent(users_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addGap(57, 57, 57)
                        .addComponent(jLabel64, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(sidebarLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(settings_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(11, 11, 11)
                        .addGroup(sidebarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel36, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(sidebarLayout.createSequentialGroup()
                                .addComponent(userac_Lbl, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(39, 39, 39)
                                .addComponent(logout_Label, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
        );

        getContentPane().add(sidebar, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 60, 160, 730));

        cardpanel.setBackground(new java.awt.Color(255, 255, 255));
        cardpanel.setLayout(new java.awt.CardLayout());

        home.setBackground(new java.awt.Color(255, 255, 255));
        home.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        home.setLayout(null);

        jPanel30.setBackground(new java.awt.Color(51, 51, 51));
        jPanel30.setDoubleBuffered(false);
        jPanel30.setLayout(null);

        jLabel57.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel57.setForeground(new java.awt.Color(255, 255, 255));
        jLabel57.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel57.setText("0541419241");
        jPanel30.add(jLabel57);
        jLabel57.setBounds(20, 40, 180, 20);

        jLabel58.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel58.setForeground(new java.awt.Color(255, 255, 255));
        jLabel58.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel58.setText("asanterich@mail.com");
        jPanel30.add(jLabel58);
        jLabel58.setBounds(20, 70, 180, 20);

        jLabel74.setFont(new java.awt.Font("Segoe UI", 0, 11)); // NOI18N
        jLabel74.setForeground(new java.awt.Color(255, 255, 255));
        jLabel74.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel74.setText("Deveoper: Richmond Asante");
        jPanel30.add(jLabel74);
        jLabel74.setBounds(20, 10, 180, 20);

        home.add(jPanel30);
        jPanel30.setBounds(820, 490, 220, 100);

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/back.jpg"))); // NOI18N
        jLabel10.setText("jLabel10");
        home.add(jLabel10);
        jLabel10.setBounds(-340, -80, 1570, 900);

        cardpanel.add(home, "card10");

        dashboard.setBackground(new java.awt.Color(255, 255, 255));
        dashboard.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        dashboard.setLayout(null);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(null);

        jPanel27.setBackground(new java.awt.Color(255, 255, 255));
        jPanel27.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "DASHBOARD", javax.swing.border.TitledBorder.RIGHT, javax.swing.border.TitledBorder.ABOVE_TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel27.setLayout(null);

        jPanel24.setBackground(new java.awt.Color(0, 0, 0));
        jPanel24.setForeground(new java.awt.Color(255, 255, 255));
        jPanel24.setLayout(null);
        jPanel24.add(jDesktopPane2);
        jDesktopPane2.setBounds(299, 230, 0, 0);

        jPanel15.setBackground(new java.awt.Color(255, 255, 255));
        jPanel15.setLayout(null);
        jPanel24.add(jPanel15);
        jPanel15.setBounds(240, 330, 257, 0);

        jPanel25.setBackground(new java.awt.Color(255, 255, 255));
        jPanel25.setLayout(null);
        jPanel24.add(jPanel25);
        jPanel25.setBounds(0, 80, 300, 10);

        jPanel26.setBackground(new java.awt.Color(255, 255, 255));
        jPanel26.setLayout(null);
        jPanel24.add(jPanel26);
        jPanel26.setBounds(150, 0, 10, 170);

        monthlyRpt.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        monthlyRpt.setForeground(new java.awt.Color(255, 255, 255));
        monthlyRpt.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        monthlyRpt.setText("Monthly Report");
        monthlyRpt.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        monthlyRpt.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        monthlyRpt.setName(""); // NOI18N
        monthlyRpt.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        monthlyRpt.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                monthlyRptMouseMoved(evt);
            }
        });
        monthlyRpt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                monthlyRptMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                monthlyRptMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                monthlyRptMouseExited(evt);
            }
        });
        jPanel24.add(monthlyRpt);
        monthlyRpt.setBounds(0, 0, 150, 80);

        dash_Filter.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        dash_Filter.setForeground(new java.awt.Color(255, 255, 255));
        dash_Filter.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        dash_Filter.setText("Filter Sales");
        dash_Filter.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        dash_Filter.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        dash_Filter.setName(""); // NOI18N
        dash_Filter.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        dash_Filter.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                dash_FilterMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                dash_FilterMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                dash_FilterMouseExited(evt);
            }
        });
        jPanel24.add(dash_Filter);
        dash_Filter.setBounds(160, 0, 140, 80);

        notify.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        notify.setForeground(new java.awt.Color(255, 255, 255));
        notify.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        notify.setText("Notifications");
        notify.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        notify.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        notify.setName(""); // NOI18N
        notify.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        notify.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                notifyMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                notifyMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                notifyMouseExited(evt);
            }
        });
        jPanel24.add(notify);
        notify.setBounds(160, 90, 140, 80);

        stock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        stock.setForeground(new java.awt.Color(255, 255, 255));
        stock.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        stock.setText("Products");
        stock.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        stock.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        stock.setName(""); // NOI18N
        stock.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        stock.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                stockMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                stockMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                stockMouseExited(evt);
            }
        });
        jPanel24.add(stock);
        stock.setBounds(0, 90, 150, 80);

        jPanel27.add(jPanel24);
        jPanel24.setBounds(10, 50, 300, 170);

        notifySmall.setBackground(new java.awt.Color(255, 255, 255));
        notifySmall.setLayout(null);

        jLabel13.setBackground(new java.awt.Color(255, 255, 255));
        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(0, 51, 255));
        jLabel13.setText("Total Number of Products:");
        notifySmall.add(jLabel13);
        jLabel13.setBounds(0, 10, 150, 20);

        jLabel8.setBackground(new java.awt.Color(255, 255, 255));
        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 51, 255));
        jLabel8.setText("Products are below QTY");
        jLabel8.setToolTipText("Click to view");
        notifySmall.add(jLabel8);
        jLabel8.setBounds(40, 40, 140, 20);

        exp_red.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        exp_red.setForeground(new java.awt.Color(255, 0, 0));
        exp_red.setText("exp");
        exp_red.setToolTipText("Click to view");
        exp_red.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                exp_redMouseClicked(evt);
            }
        });
        notifySmall.add(exp_red);
        exp_red.setBounds(0, 70, 40, 20);

        lowstock1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lowstock1.setForeground(new java.awt.Color(153, 0, 153));
        lowstock1.setText("total");
        lowstock1.setToolTipText("Click to view");
        notifySmall.add(lowstock1);
        lowstock1.setBounds(0, 40, 40, 20);

        jLabel55.setBackground(new java.awt.Color(255, 255, 255));
        jLabel55.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jLabel55.setForeground(new java.awt.Color(0, 51, 255));
        jLabel55.setText("Total Expired products");
        jLabel55.setToolTipText("Click to view");
        jLabel55.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel55MouseClicked(evt);
            }
        });
        notifySmall.add(jLabel55);
        jLabel55.setBounds(40, 70, 150, 20);

        totalProduct1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        totalProduct1.setForeground(new java.awt.Color(255, 0, 102));
        totalProduct1.setText("total");
        notifySmall.add(totalProduct1);
        totalProduct1.setBounds(160, 10, 40, 20);

        jPanel27.add(notifySmall);
        notifySmall.setBounds(180, 230, 190, 100);

        proNotify.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        proNotify.setForeground(new java.awt.Color(11, 71, 175));
        proNotify.setText("View all products");
        jPanel27.add(proNotify);
        proNotify.setBounds(10, 250, 130, 30);

        CC.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        CC.setForeground(new java.awt.Color(11, 71, 175));
        CC.setText("Filter transactions");
        jPanel27.add(CC);
        CC.setBounds(230, 20, 170, 30);

        viewMonth.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        viewMonth.setForeground(new java.awt.Color(11, 71, 175));
        viewMonth.setText("Filter report by month");
        jPanel27.add(viewMonth);
        viewMonth.setBounds(10, 20, 170, 30);

        jPanel3.add(jPanel27);
        jPanel27.setBounds(360, 50, 400, 340);

        jLabel67.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/supermarket.jpg"))); // NOI18N
        jLabel67.setText("jLabel67");
        jPanel3.add(jLabel67);
        jLabel67.setBounds(0, -20, 870, 750);

        jLabel78.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/supermarket.jpg"))); // NOI18N
        jLabel78.setText("jLabel78");
        jLabel78.setOpaque(true);
        jPanel3.add(jLabel78);
        jLabel78.setBounds(870, 260, 380, 450);

        jPanel28.setBackground(new java.awt.Color(255, 255, 255));
        jPanel28.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Quick Summary", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.ABOVE_TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel28.setLayout(null);

        sumaryCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Quick Product Summary", "Total Products", "Expired Products", "Products below Min. Level" }));
        sumaryCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                sumaryComboActionPerformed(evt);
            }
        });
        jPanel28.add(sumaryCombo);
        sumaryCombo.setBounds(50, 50, 220, 30);

        expierd_notify.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        expierd_notify.setText("Expired Products");
        jPanel28.add(expierd_notify);
        expierd_notify.setBounds(20, 210, 300, 20);

        stock_notify.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        stock_notify.setText("Products Below Minimum Stock Levl");
        jPanel28.add(stock_notify);
        stock_notify.setBounds(20, 180, 300, 20);

        totalpro_notify.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        totalpro_notify.setText("Total Products");
        jPanel28.add(totalpro_notify);
        totalpro_notify.setBounds(20, 150, 300, 20);

        jPanel3.add(jPanel28);
        jPanel28.setBounds(880, 20, 350, 290);

        dashboard.add(jPanel3);
        jPanel3.setBounds(0, 0, 1230, 680);

        cardpanel.add(dashboard, "card11");

        products.setBackground(new java.awt.Color(255, 255, 255));
        products.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        products.setLayout(null);

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));
        jPanel17.setLayout(null);

        prodname.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, java.awt.Color.gray, null, null));
        prodname.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                prodnameKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                prodnameKeyReleased(evt);
            }
        });
        jPanel17.add(prodname);
        prodname.setBounds(110, 50, 250, 30);

        expDate.setDateFormatString("yyyy-MM-dd");
        expDate.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                expDateKeyPressed(evt);
            }
        });
        jPanel17.add(expDate);
        expDate.setBounds(110, 200, 250, 30);

        sellPx.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                sellPxKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                sellPxKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                sellPxKeyTyped(evt);
            }
        });
        jPanel17.add(sellPx);
        sellPx.setBounds(110, 280, 250, 30);

        proQty.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                proQtyKeyPressed(evt);
            }
        });
        jPanel17.add(proQty);
        proQty.setBounds(110, 320, 250, 30);

        minQty.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                minQtyKeyPressed(evt);
            }
        });
        jPanel17.add(minQty);
        minQty.setBounds(110, 360, 250, 30);

        supp.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                suppKeyPressed(evt);
            }
        });
        jPanel17.add(supp);
        supp.setBounds(110, 400, 250, 30);

        proSave.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        proSave.setText("Save");
        proSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                proSaveActionPerformed(evt);
            }
        });
        jPanel17.add(proSave);
        proSave.setBounds(170, 440, 130, 40);

        jLabel43.setForeground(new java.awt.Color(0, 102, 204));
        jLabel43.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel43.setText("Category");
        jPanel17.add(jLabel43);
        jLabel43.setBounds(20, 10, 80, 30);

        jLabel44.setForeground(new java.awt.Color(0, 102, 204));
        jLabel44.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel44.setText("Description");
        jPanel17.add(jLabel44);
        jLabel44.setBounds(30, 120, 70, 20);

        jLabel46.setForeground(new java.awt.Color(0, 102, 204));
        jLabel46.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel46.setText("Expiry Date");
        jPanel17.add(jLabel46);
        jLabel46.setBounds(40, 200, 60, 30);

        jLabel47.setForeground(new java.awt.Color(0, 102, 204));
        jLabel47.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel47.setText("Selling Price");
        jPanel17.add(jLabel47);
        jLabel47.setBounds(20, 280, 80, 30);

        jLabel49.setForeground(new java.awt.Color(0, 102, 204));
        jLabel49.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel49.setText("Stock Quantity");
        jPanel17.add(jLabel49);
        jLabel49.setBounds(20, 320, 80, 30);

        jLabel50.setForeground(new java.awt.Color(0, 102, 204));
        jLabel50.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel50.setText("Minimum Stock");
        jPanel17.add(jLabel50);
        jLabel50.setBounds(10, 360, 90, 30);

        jLabel51.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel51.setForeground(new java.awt.Color(0, 102, 204));
        jLabel51.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel51.setText("Supplier");
        jPanel17.add(jLabel51);
        jLabel51.setBounds(50, 400, 50, 30);

        prodcat_combo.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                prodcat_comboMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                prodcat_comboMouseEntered(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                prodcat_comboMouseReleased(evt);
            }
        });
        prodcat_combo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                prodcat_comboActionPerformed(evt);
            }
        });
        jPanel17.add(prodcat_combo);
        prodcat_combo.setBounds(110, 10, 250, 30);

        jLabel59.setForeground(new java.awt.Color(0, 102, 204));
        jLabel59.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel59.setText("Product Name");
        jPanel17.add(jLabel59);
        jLabel59.setBounds(20, 50, 80, 30);

        description.setColumns(20);
        description.setRows(5);
        jScrollPane12.setViewportView(description);

        jPanel17.add(jScrollPane12);
        jScrollPane12.setBounds(110, 90, 250, 86);

        jLabel48.setForeground(new java.awt.Color(0, 102, 204));
        jLabel48.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel48.setText("Original Price");
        jPanel17.add(jLabel48);
        jLabel48.setBounds(20, 240, 80, 30);

        costPx.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                costPxActionPerformed(evt);
            }
        });
        costPx.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                costPxKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                costPxKeyTyped(evt);
            }
        });
        jPanel17.add(costPx);
        costPx.setBounds(110, 240, 250, 30);

        products.add(jPanel17);
        jPanel17.setBounds(760, 70, 400, 510);

        product_Tbl.setForeground(new java.awt.Color(51, 51, 51));
        product_Tbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "P. Code", "Product Name", "Received on", "Cost Price (GHS)", "Price (GHS)", "QTY", "QTY Left"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        product_Tbl.setAlignmentX(50.0F);
        product_Tbl.setAlignmentY(20.0F);
        product_Tbl.setGridColor(new java.awt.Color(255, 255, 255));
        product_Tbl.setOpaque(false);
        product_Tbl.setRowHeight(40);
        product_Tbl.setRowMargin(15);
        product_Tbl.setSelectionBackground(new java.awt.Color(102, 102, 255));
        product_Tbl.getTableHeader().setReorderingAllowed(false);
        product_Tbl.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                product_TblMouseMoved(evt);
            }
        });
        product_Tbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                product_TblMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                product_TblMouseReleased(evt);
            }
        });
        product_Tbl.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                product_TblKeyPressed(evt);
            }
        });
        jScrollPane4.setViewportView(product_Tbl);
        if (product_Tbl.getColumnModel().getColumnCount() > 0) {
            product_Tbl.getColumnModel().getColumn(0).setResizable(false);
            product_Tbl.getColumnModel().getColumn(0).setPreferredWidth(45);
            product_Tbl.getColumnModel().getColumn(1).setResizable(false);
            product_Tbl.getColumnModel().getColumn(1).setPreferredWidth(250);
            product_Tbl.getColumnModel().getColumn(2).setResizable(false);
            product_Tbl.getColumnModel().getColumn(3).setResizable(false);
            product_Tbl.getColumnModel().getColumn(3).setPreferredWidth(75);
            product_Tbl.getColumnModel().getColumn(4).setResizable(false);
            product_Tbl.getColumnModel().getColumn(4).setPreferredWidth(75);
            product_Tbl.getColumnModel().getColumn(5).setResizable(false);
            product_Tbl.getColumnModel().getColumn(5).setPreferredWidth(30);
            product_Tbl.getColumnModel().getColumn(6).setResizable(false);
            product_Tbl.getColumnModel().getColumn(6).setPreferredWidth(45);
        }

        products.add(jScrollPane4);
        jScrollPane4.setBounds(20, 190, 720, 420);

        jPanel19.setBackground(new java.awt.Color(255, 255, 255));
        jPanel19.setLayout(null);

        search.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        search.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseDragged(java.awt.event.MouseEvent evt) {
                searchMouseDragged(evt);
            }
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                searchMouseMoved(evt);
            }
        });
        search.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchActionPerformed(evt);
            }
        });
        search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                searchKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                searchKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                searchKeyTyped(evt);
            }
        });
        jPanel19.add(search);
        search.setBounds(10, 30, 200, 30);

        jButton5.setBackground(new java.awt.Color(255, 0, 0));
        jButton5.setForeground(new java.awt.Color(255, 255, 255));
        jButton5.setText("Delete");
        jButton5.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        jButton5.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                jButton5MouseMoved(evt);
            }
        });
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        jPanel19.add(jButton5);
        jButton5.setBounds(480, 30, 90, 30);

        jButton1.setText("Product List");
        jButton1.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                jButton1MouseMoved(evt);
            }
        });
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel19.add(jButton1);
        jButton1.setBounds(290, 30, 110, 30);

        products.add(jPanel19);
        jPanel19.setBounds(40, 120, 700, 70);

        jLabel42.setBackground(new java.awt.Color(0, 0, 0));
        jLabel42.setForeground(new java.awt.Color(255, 255, 255));
        jLabel42.setText("Product Code");
        products.add(jLabel42);
        jLabel42.setBounds(610, 590, 100, 14);

        jLabel37.setBackground(new java.awt.Color(0, 0, 0));
        jLabel37.setForeground(new java.awt.Color(255, 255, 255));
        jLabel37.setText("Description");
        products.add(jLabel37);
        jLabel37.setBounds(610, 790, 100, 14);

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(153, 153, 153));
        jLabel5.setText("Products");
        products.add(jLabel5);
        jLabel5.setBounds(100, 20, 150, 48);

        notifyPanel.setBackground(new java.awt.Color(255, 255, 255));
        notifyPanel.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.lightGray, java.awt.Color.lightGray, java.awt.Color.lightGray, java.awt.Color.lightGray));
        notifyPanel.setLayout(null);

        jLabel4.setBackground(new java.awt.Color(255, 255, 255));
        jLabel4.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 51, 255));
        jLabel4.setText("Total Number of Products:");
        notifyPanel.add(jLabel4);
        jLabel4.setBounds(10, 0, 150, 20);

        totalProduct.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        totalProduct.setForeground(new java.awt.Color(255, 0, 102));
        totalProduct.setText("total");
        notifyPanel.add(totalProduct);
        totalProduct.setBounds(170, 0, 40, 20);

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 51, 255));
        jLabel1.setText("Products are below QTY");
        jLabel1.setToolTipText("Click to view");
        notifyPanel.add(jLabel1);
        jLabel1.setBounds(60, 30, 140, 20);

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 51, 255));
        jLabel3.setText("Total Expired products");
        jLabel3.setToolTipText("Click to view");
        jLabel3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel3.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                jLabel3MouseMoved(evt);
            }
        });
        jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel3MouseClicked(evt);
            }
        });
        notifyPanel.add(jLabel3);
        jLabel3.setBounds(40, 50, 170, 30);

        exp.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        exp.setForeground(new java.awt.Color(255, 0, 0));
        exp.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        exp.setText("exp");
        exp.setToolTipText("Click to view");
        exp.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        exp.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                expMouseMoved(evt);
            }
        });
        exp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                expMouseClicked(evt);
            }
        });
        notifyPanel.add(exp);
        exp.setBounds(10, 50, 24, 30);

        lowstock.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lowstock.setForeground(new java.awt.Color(153, 0, 153));
        lowstock.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lowstock.setText("total");
        lowstock.setToolTipText("Click to view");
        notifyPanel.add(lowstock);
        lowstock.setBounds(10, 30, 40, 20);

        products.add(notifyPanel);
        notifyPanel.setBounds(290, 20, 210, 90);

        jButton3.setText("New Product");
        jButton3.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jButton3.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        products.add(jButton3);
        jButton3.setBounds(920, 40, 140, 30);

        jPanel29.setBackground(new java.awt.Color(255, 51, 102));
        jPanel29.setLayout(null);

        jLabel40.setForeground(new java.awt.Color(255, 255, 255));
        jLabel40.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel40.setText("Product Code");
        jPanel29.add(jLabel40);
        jLabel40.setBounds(10, 10, 50, 20);

        updateCode.setBackground(new java.awt.Color(255, 0, 0));
        updateCode.setForeground(new java.awt.Color(255, 255, 255));
        updateCode.setText("updateCode");
        jPanel29.add(updateCode);
        updateCode.setBounds(0, 30, 80, 22);

        jLabel12.setText("New Product");
        jLabel12.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel29.add(jLabel12);
        jLabel12.setBounds(0, 50, 80, 20);

        newProductCode.setEditable(false);
        newProductCode.setBackground(new java.awt.Color(255, 255, 255));
        newProductCode.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        newProductCode.setForeground(new java.awt.Color(255, 0, 153));
        newProductCode.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        newProductCode.setText("prod code");
        jPanel29.add(newProductCode);
        newProductCode.setBounds(80, 10, 50, 20);

        products.add(jPanel29);
        jPanel29.setBounds(730, 20, 150, 40);

        jLabel76.setText("Search");

        prod_filter.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                prod_filterActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel76, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(prod_filter, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(40, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel76, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(prod_filter, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(44, Short.MAX_VALUE))
        );

        products.add(jPanel5);
        jPanel5.setBounds(520, 10, 170, 80);

        cardpanel.add(products, "card2");

        sell_product.setBackground(new java.awt.Color(255, 255, 255));
        sell_product.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        sell_product.setLayout(null);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(null);

        jLabel7.setFont(new java.awt.Font("Tahoma", 0, 36)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(153, 153, 153));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Sell Products");
        jPanel4.add(jLabel7);
        jLabel7.setBounds(30, 10, 270, 40);

        CODE.setText("order num");
        jPanel4.add(CODE);
        CODE.setBounds(360, 20, 110, 22);

        tranID.setEditable(false);
        tranID.setBackground(new java.awt.Color(255, 0, 0));
        tranID.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        tranID.setForeground(new java.awt.Color(255, 255, 255));
        tranID.setText("tran id");
        tranID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tranIDActionPerformed(evt);
            }
        });
        jPanel4.add(tranID);
        tranID.setBounds(490, 20, 80, 23);

        sell_product.add(jPanel4);
        jPanel4.setBounds(60, 20, 1170, 70);

        addProdButton.setText("Add ");
        addProdButton.setToolTipText("Back");
        addProdButton.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                addProdButtonMouseMoved(evt);
            }
        });
        addProdButton.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                addProdButtonActionPerformed(evt);
            }
        });
        sell_product.add(addProdButton);
        addProdButton.setBounds(800, 130, 90, 30);

        qtySpinner.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        qtySpinner.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                qtySpinnerMouseMoved(evt);
            }
        });
        qtySpinner.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                qtySpinnerKeyTyped(evt);
            }
        });
        sell_product.add(qtySpinner);
        qtySpinner.setBounds(720, 130, 70, 30);

        salesCombo.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        salesCombo.setToolTipText("");
        salesCombo.addPopupMenuListener(new javax.swing.event.PopupMenuListener() {
            public void popupMenuCanceled(javax.swing.event.PopupMenuEvent evt) {
            }
            public void popupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent evt) {
                salesComboPopupMenuWillBecomeInvisible(evt);
            }
            public void popupMenuWillBecomeVisible(javax.swing.event.PopupMenuEvent evt) {
            }
        });
        salesCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                salesComboActionPerformed(evt);
            }
        });
        salesCombo.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                salesComboKeyPressed(evt);
            }
        });
        sell_product.add(salesCombo);
        salesCombo.setBounds(450, 130, 260, 30);

        save.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        save.setText("Save");
        save.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveActionPerformed(evt);
            }
        });
        sell_product.add(save);
        save.setBounds(650, 550, 100, 40);

        delete.setBackground(new java.awt.Color(255, 0, 0));
        delete.setForeground(new java.awt.Color(255, 255, 255));
        delete.setText("Remove");
        delete.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        delete.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        delete.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                deleteMouseMoved(evt);
            }
        });
        delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                deleteActionPerformed(evt);
            }
        });
        sell_product.add(delete);
        delete.setBounds(910, 130, 80, 30);

        cashPanel.setBackground(new java.awt.Color(255, 255, 255));
        cashPanel.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Receive Cash (GHS)", javax.swing.border.TitledBorder.RIGHT, javax.swing.border.TitledBorder.ABOVE_TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        cashPanel.setForeground(new java.awt.Color(255, 255, 255));
        cashPanel.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        cashPanel.setLayout(null);

        cashPd.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        cashPd.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        cashPd.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cashPdActionPerformed(evt);
            }
        });
        cashPd.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cashPdKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cashPdKeyTyped(evt);
            }
        });
        cashPanel.add(cashPd);
        cashPd.setBounds(30, 170, 220, 70);

        custName.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        custName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                custNameKeyPressed(evt);
            }
        });
        cashPanel.add(custName);
        custName.setBounds(10, 50, 260, 30);

        okBtn.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        okBtn.setText("OK");
        okBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                okBtnActionPerformed(evt);
            }
        });
        cashPanel.add(okBtn);
        okBtn.setBounds(100, 250, 80, 40);

        totalProdCost.setEditable(false);
        totalProdCost.setBackground(new java.awt.Color(255, 255, 255));
        totalProdCost.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        totalProdCost.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        totalProdCost.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                totalProdCostKeyPressed(evt);
            }
        });
        cashPanel.add(totalProdCost);
        totalProdCost.setBounds(50, 100, 180, 40);

        jLabel34.setBackground(new java.awt.Color(255, 255, 255));
        jLabel34.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel34.setText("Enter amount below");
        cashPanel.add(jLabel34);
        jLabel34.setBounds(0, 150, 280, 16);

        sell_product.add(cashPanel);
        cashPanel.setBounds(50, 170, 280, 320);

        salesTbl.setForeground(new java.awt.Color(51, 51, 51));
        salesTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product Code", "Product Name", "Unit Price (GHS)", "Quantity", "Amount"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class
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
        salesTbl.setAlignmentX(50.0F);
        salesTbl.setAlignmentY(20.0F);
        salesTbl.setGridColor(new java.awt.Color(255, 255, 255));
        salesTbl.setOpaque(false);
        salesTbl.setRowHeight(40);
        salesTbl.setRowMargin(15);
        salesTbl.setSelectionBackground(new java.awt.Color(102, 102, 255));
        salesTbl.getTableHeader().setReorderingAllowed(false);
        salesTbl.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                salesTblMouseMoved(evt);
            }
        });
        salesTbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                salesTblMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                salesTblMouseReleased(evt);
            }
        });
        salesTbl.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                salesTblKeyPressed(evt);
            }
            public void keyReleased(java.awt.event.KeyEvent evt) {
                salesTblKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                salesTblKeyTyped(evt);
            }
        });
        jScrollPane10.setViewportView(salesTbl);

        sell_product.add(jScrollPane10);
        jScrollPane10.setBounds(340, 200, 690, 320);

        jLabel70.setText("Select Product");
        sell_product.add(jLabel70);
        jLabel70.setBounds(370, 130, 80, 30);

        cardpanel.add(sell_product, "card2");

        salesReport.setBackground(new java.awt.Color(255, 255, 255));
        salesReport.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        salesReport.setLayout(null);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(null);

        jLabel71.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel71.setForeground(new java.awt.Color(153, 153, 153));
        jLabel71.setText("Transaction Report ");
        jLabel71.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        jPanel7.add(jLabel71);
        jLabel71.setBounds(20, 10, 310, 40);

        invDate.setText("invoice Date");
        jPanel7.add(invDate);
        invDate.setBounds(590, 10, 120, 20);

        printCombo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Filter Sales Report", "Weekly Report", "Monthly Report", "Annual Report", "Period Report", "Report Filter: Select Period" }));
        printCombo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                printComboActionPerformed(evt);
            }
        });
        jPanel7.add(printCombo);
        printCombo.setBounds(860, 30, 180, 30);

        salesReport.add(jPanel7);
        jPanel7.setBounds(10, 10, 1200, 70);

        jPanel20.setBackground(new java.awt.Color(255, 255, 255));
        jPanel20.setLayout(null);

        filter.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        filter.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                filterKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                filterKeyTyped(evt);
            }
        });
        jPanel20.add(filter);
        filter.setBounds(20, 0, 180, 30);

        tranDate.setBackground(new java.awt.Color(0, 153, 153));
        tranDate.setForeground(new java.awt.Color(255, 255, 255));
        tranDate.setDateFormatString("yyyy-MM-dd");
        tranDate.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tranDateMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                tranDateMouseReleased(evt);
            }
        });
        jPanel20.add(tranDate);
        tranDate.setBounds(230, 0, 160, 30);

        searchBtn.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/Filter_20px use.png"))); // NOI18N
        searchBtn.setToolTipText("Filter transaction");
        searchBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        searchBtn.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        searchBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                searchBtnActionPerformed(evt);
            }
        });
        jPanel20.add(searchBtn);
        searchBtn.setBounds(390, 0, 40, 30);

        reportTbl.setForeground(new java.awt.Color(51, 51, 51));
        reportTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Invoice No.", "Amount (GHS)", "Balance  (GHS)", "Profit  (GHS)", "Date", "Cashier"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        reportTbl.setToolTipText("Click to view details");
        reportTbl.setAlignmentX(50.0F);
        reportTbl.setAlignmentY(20.0F);
        reportTbl.setGridColor(new java.awt.Color(255, 255, 255));
        reportTbl.setOpaque(false);
        reportTbl.setRowHeight(40);
        reportTbl.setRowMargin(15);
        reportTbl.setSelectionBackground(new java.awt.Color(102, 102, 255));
        reportTbl.getTableHeader().setReorderingAllowed(false);
        reportTbl.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                reportTblMouseMoved(evt);
            }
        });
        reportTbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reportTblMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                reportTblMouseReleased(evt);
            }
        });
        jScrollPane5.setViewportView(reportTbl);
        if (reportTbl.getColumnModel().getColumnCount() > 0) {
            reportTbl.getColumnModel().getColumn(5).setPreferredWidth(200);
        }

        jPanel20.add(jScrollPane5);
        jScrollPane5.setBounds(0, 50, 640, 420);

        TotAmt.setBackground(new java.awt.Color(255, 255, 255));
        TotAmt.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        TotAmt.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        TotAmt.setText("TotalAmt");
        TotAmt.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                TotAmtMouseMoved(evt);
            }
        });
        TotAmt.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                TotAmtMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TotAmtMouseExited(evt);
            }
        });
        jPanel20.add(TotAmt);
        TotAmt.setBounds(130, 470, 160, 30);

        TotProfit.setBackground(new java.awt.Color(255, 255, 255));
        TotProfit.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        TotProfit.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        TotProfit.setText("TotProfit");
        TotProfit.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                TotProfitMouseMoved(evt);
            }
        });
        TotProfit.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                TotProfitMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                TotProfitMouseExited(evt);
            }
        });
        jPanel20.add(TotProfit);
        TotProfit.setBounds(350, 470, 270, 30);

        jLabel72.setBackground(new java.awt.Color(255, 255, 255));
        jLabel72.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel72.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel72.setText("Profit");
        jPanel20.add(jLabel72);
        jLabel72.setBounds(290, 470, 50, 30);

        amtDescri.setFont(new java.awt.Font("Monospaced", 1, 14)); // NOI18N
        amtDescri.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        amtDescri.setText("Total amount received for this transaction");
        jPanel20.add(amtDescri);
        amtDescri.setBounds(270, 510, 380, 30);

        jLabel73.setBackground(new java.awt.Color(255, 255, 255));
        jLabel73.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel73.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel73.setText("Received");
        jPanel20.add(jLabel73);
        jLabel73.setBounds(20, 470, 100, 30);

        salesReport.add(jPanel20);
        jPanel20.setBounds(10, 90, 650, 620);

        reportTracerTbl.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        reportTracerTbl.setForeground(new java.awt.Color(51, 51, 51));
        reportTracerTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Product Name", "Price (GHS)", "Quantity", "Sub-Total (GHS)", "Profit (GHS)"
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
        reportTracerTbl.setAlignmentX(50.0F);
        reportTracerTbl.setAlignmentY(20.0F);
        reportTracerTbl.setEnabled(false);
        reportTracerTbl.setGridColor(new java.awt.Color(255, 255, 255));
        reportTracerTbl.setOpaque(false);
        reportTracerTbl.setRowHeight(40);
        reportTracerTbl.setRowMargin(15);
        reportTracerTbl.setSelectionBackground(new java.awt.Color(102, 102, 255));
        reportTracerTbl.getTableHeader().setReorderingAllowed(false);
        reportTracerTbl.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                reportTracerTblMouseMoved(evt);
            }
        });
        reportTracerTbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                reportTracerTblMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                reportTracerTblMouseReleased(evt);
            }
        });
        jScrollPane7.setViewportView(reportTracerTbl);

        salesReport.add(jScrollPane7);
        jScrollPane7.setBounds(660, 160, 530, 340);

        lblInvoive.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        lblInvoive.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblInvoive.setText("Invoice No.");
        salesReport.add(lblInvoive);
        lblInvoive.setBounds(670, 120, 80, 30);

        totProfitLbl.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        totProfitLbl.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        totProfitLbl.setText("TotProfit");
        salesReport.add(totProfitLbl);
        totProfitLbl.setBounds(950, 510, 200, 30);

        totAmtLbl.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        totAmtLbl.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        totAmtLbl.setText("totAmt");
        salesReport.add(totAmtLbl);
        totAmtLbl.setBounds(700, 510, 220, 30);

        jLabel75.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel75.setText("Transaction Details ");
        salesReport.add(jLabel75);
        jLabel75.setBounds(740, 80, 150, 30);

        jButton6.setText("Save");
        jButton6.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        salesReport.add(jButton6);
        jButton6.setBounds(900, 120, 80, 30);

        invoiceNum.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        salesReport.add(invoiceNum);
        invoiceNum.setBounds(760, 120, 110, 30);

        cardpanel.add(salesReport, "card2");

        users.setBackground(new java.awt.Color(255, 255, 255));
        users.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        users.setLayout(null);

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel14.setLayout(null);

        userNAME.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                userNAMEKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                userNAMEKeyTyped(evt);
            }
        });
        jPanel14.add(userNAME);
        userNAME.setBounds(90, 70, 270, 30);

        userPHONE.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                userPHONEKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                userPHONEKeyTyped(evt);
            }
        });
        jPanel14.add(userPHONE);
        userPHONE.setBounds(90, 190, 270, 30);

        jLabel28.setBackground(new java.awt.Color(255, 255, 255));
        jLabel28.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel28.setText("Gender");
        jPanel14.add(jLabel28);
        jLabel28.setBounds(30, 150, 50, 30);

        jLabel29.setBackground(new java.awt.Color(255, 255, 255));
        jLabel29.setForeground(new java.awt.Color(51, 51, 51));
        jLabel29.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel29.setText("Phone");
        jPanel14.add(jLabel29);
        jLabel29.setBounds(40, 190, 40, 30);

        jLabel30.setBackground(new java.awt.Color(255, 255, 255));
        jLabel30.setForeground(new java.awt.Color(51, 51, 51));
        jLabel30.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel30.setText("Date of Birth");
        jPanel14.add(jLabel30);
        jLabel30.setBounds(10, 110, 70, 30);

        jLabel31.setBackground(new java.awt.Color(255, 255, 255));
        jLabel31.setForeground(new java.awt.Color(51, 51, 51));
        jLabel31.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel31.setText("Full Name");
        jPanel14.add(jLabel31);
        jLabel31.setBounds(20, 70, 60, 30);

        saveUser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        saveUser.setText("Save");
        saveUser.setToolTipText("Save");
        saveUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveUserActionPerformed(evt);
            }
        });
        jPanel14.add(saveUser);
        saveUser.setBounds(180, 320, 120, 40);

        jLabel32.setBackground(new java.awt.Color(255, 255, 255));
        jLabel32.setForeground(new java.awt.Color(51, 51, 51));
        jLabel32.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel32.setText("Position");
        jPanel14.add(jLabel32);
        jLabel32.setBounds(30, 230, 50, 30);

        userPOSITION.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "User", "Admin" }));
        userPOSITION.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                userPOSITIONMouseClicked(evt);
            }
        });
        userPOSITION.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                userPOSITIONActionPerformed(evt);
            }
        });
        jPanel14.add(userPOSITION);
        userPOSITION.setBounds(90, 230, 270, 30);

        userGENDER.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Male", "Female" }));
        userGENDER.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                userGENDERActionPerformed(evt);
            }
        });
        jPanel14.add(userGENDER);
        userGENDER.setBounds(90, 150, 270, 30);

        userDOB.setDateFormatString("yy-MM-dd");
        jPanel14.add(userDOB);
        userDOB.setBounds(90, 110, 270, 30);

        jButton4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jButton4.setText("New User");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        jPanel14.add(jButton4);
        jButton4.setBounds(150, 11, 160, 27);

        jPanel6.setLayout(null);

        jPanel16.setBackground(new java.awt.Color(0, 0, 0));
        jPanel16.setLayout(null);

        photo.setBackground(new java.awt.Color(204, 204, 204));
        jPanel16.add(photo);
        photo.setBounds(0, 0, 120, 120);

        jPanel6.add(jPanel16);
        jPanel16.setBounds(30, 10, 120, 120);

        jButton14.setForeground(new java.awt.Color(255, 0, 0));
        jButton14.setText("Upload Picture");
        jButton14.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton14ActionPerformed(evt);
            }
        });
        jPanel6.add(jButton14);
        jButton14.setBounds(30, 140, 120, 23);

        jPanel14.add(jPanel6);
        jPanel6.setBounds(420, 10, 170, 180);

        users.add(jPanel14);
        jPanel14.setBounds(610, 100, 590, 390);

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setLayout(null);

        jLabel17.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(153, 153, 153));
        jLabel17.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel17.setText("Users");
        jPanel11.add(jLabel17);
        jLabel17.setBounds(10, 10, 140, 40);

        jPanel9.setLayout(null);

        usp.setEditable(false);
        usp.setBackground(new java.awt.Color(255, 0, 0));
        usp.setForeground(new java.awt.Color(255, 255, 255));
        usp.setText("usp");
        jPanel9.add(usp);
        usp.setBounds(40, 10, 30, 20);

        path.setBackground(new java.awt.Color(204, 0, 0));
        path.setForeground(new java.awt.Color(255, 255, 255));
        path.setText("path");
        jPanel9.add(path);
        path.setBounds(80, 10, 30, 20);

        jPanel11.add(jPanel9);
        jPanel9.setBounds(450, 10, 140, 40);

        userID.setBackground(new java.awt.Color(255, 0, 0));
        userID.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        userID.setForeground(new java.awt.Color(255, 255, 255));
        userID.setText("userid");
        jPanel11.add(userID);
        userID.setBounds(980, 0, 70, 30);

        uidHide.setBackground(new java.awt.Color(255, 255, 255));
        uidHide.setLayout(null);
        uidHide.add(tableID);
        tableID.setBounds(60, 10, 100, 20);

        jLabel65.setText("User ID");
        uidHide.add(jLabel65);
        jLabel65.setBounds(10, 10, 50, 20);

        jPanel11.add(uidHide);
        uidHide.setBounds(700, 40, 210, 40);

        users.add(jPanel11);
        jPanel11.setBounds(40, 20, 1150, 80);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel12.setLayout(null);

        empsearch.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        empsearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                empsearchKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                empsearchKeyTyped(evt);
            }
        });
        jPanel12.add(empsearch);
        empsearch.setBounds(20, 20, 270, 40);

        delUser.setBackground(new java.awt.Color(255, 0, 0));
        delUser.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        delUser.setForeground(new java.awt.Color(255, 255, 255));
        delUser.setText("Delete User");
        delUser.setToolTipText("Back");
        delUser.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delUserActionPerformed(evt);
            }
        });
        jPanel12.add(delUser);
        delUser.setBounds(390, 20, 150, 40);

        usersTbl.setForeground(new java.awt.Color(51, 51, 51));
        usersTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "Birth Date", "User ID", "Contact"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        usersTbl.setAlignmentX(50.0F);
        usersTbl.setAlignmentY(20.0F);
        usersTbl.setGridColor(new java.awt.Color(255, 255, 255));
        usersTbl.setOpaque(false);
        usersTbl.setRowHeight(40);
        usersTbl.setRowMargin(15);
        usersTbl.setSelectionBackground(new java.awt.Color(102, 102, 255));
        usersTbl.getTableHeader().setReorderingAllowed(false);
        usersTbl.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                usersTblMouseMoved(evt);
            }
        });
        usersTbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                usersTblMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                usersTblMouseReleased(evt);
            }
        });
        jScrollPane13.setViewportView(usersTbl);

        jPanel12.add(jScrollPane13);
        jScrollPane13.setBounds(10, 70, 580, 320);

        users.add(jPanel12);
        jPanel12.setBounds(10, 100, 600, 520);

        warningPanel.setBackground(new java.awt.Color(255, 255, 255));
        warningPanel.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                warningPanelMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                warningPanelMouseExited(evt);
            }
        });
        warningPanel.setLayout(null);
        users.add(warningPanel);
        warningPanel.setBounds(160, 570, 300, 150);

        cardpanel.add(users, "card2");

        suppliers.setBackground(new java.awt.Color(255, 255, 255));
        suppliers.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        suppliers.setLayout(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(null);

        jPanel10.setBackground(new java.awt.Color(102, 0, 102));
        jPanel10.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Add Supplier", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.TOP, new java.awt.Font("Times New Roman", 1, 18), new java.awt.Color(255, 255, 255))); // NOI18N
        jPanel10.setForeground(new java.awt.Color(255, 255, 255));
        jPanel10.setLayout(null);

        fullname.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        fullname.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, java.awt.Color.gray, null, null));
        fullname.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                fullnameKeyTyped(evt);
            }
        });
        jPanel10.add(fullname);
        fullname.setBounds(140, 40, 250, 30);

        address.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        address.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, java.awt.Color.gray, null, null));
        jPanel10.add(address);
        address.setBounds(140, 80, 250, 30);

        contact.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        contact.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                contactKeyTyped(evt);
            }
        });
        jPanel10.add(contact);
        contact.setBounds(140, 120, 250, 30);

        contPerson.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jPanel10.add(contPerson);
        contPerson.setBounds(140, 160, 250, 30);

        note.setColumns(20);
        note.setRows(5);
        jScrollPane1.setViewportView(note);

        jPanel10.add(jScrollPane1);
        jScrollPane1.setBounds(140, 270, 250, 100);

        jButton12.setBackground(new java.awt.Color(255, 102, 255));
        jButton12.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jButton12.setForeground(new java.awt.Color(255, 255, 255));
        jButton12.setText("Save");
        jButton12.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton12ActionPerformed(evt);
            }
        });
        jPanel10.add(jButton12);
        jButton12.setBounds(140, 390, 250, 60);

        jLabel16.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(255, 255, 255));
        jLabel16.setText("Company Name");
        jPanel10.add(jLabel16);
        jLabel16.setBounds(20, 40, 140, 27);

        jLabel23.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Address");
        jPanel10.add(jLabel23);
        jLabel23.setBounds(20, 80, 100, 27);

        jLabel24.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Contact");
        jPanel10.add(jLabel24);
        jLabel24.setBounds(20, 120, 130, 27);

        jLabel25.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Contact Person");
        jPanel10.add(jLabel25);
        jLabel25.setBounds(20, 160, 130, 27);

        jLabel26.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("Total Amount");
        jPanel10.add(jLabel26);
        jLabel26.setBounds(20, 210, 130, 27);

        jLabel27.setFont(new java.awt.Font("Times New Roman", 0, 18)); // NOI18N
        jLabel27.setForeground(new java.awt.Color(255, 255, 255));
        jLabel27.setText("Note");
        jPanel10.add(jLabel27);
        jLabel27.setBounds(30, 300, 150, 27);

        total.setFont(new java.awt.Font("Times New Roman", 1, 24)); // NOI18N
        jPanel10.add(total);
        total.setBounds(140, 200, 250, 60);

        jPanel1.add(jPanel10);
        jPanel10.setBounds(90, 810, 500, 500);

        supSearch.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        supSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                supSearchKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                supSearchKeyTyped(evt);
            }
        });
        jPanel1.add(supSearch);
        supSearch.setBounds(50, 150, 290, 30);

        jButton11.setText("Remove Supplier");
        jButton11.setHorizontalAlignment(javax.swing.SwingConstants.LEADING);
        jButton11.setHorizontalTextPosition(javax.swing.SwingConstants.LEADING);
        jButton11.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jButton11MouseClicked(evt);
            }
        });
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        jPanel1.add(jButton11);
        jButton11.setBounds(480, 140, 140, 40);

        suppliers_TBL.setForeground(new java.awt.Color(51, 51, 51));
        suppliers_TBL.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Name", "Addres", "Contact", "Contact Person", "Amount"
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
        suppliers_TBL.setAlignmentX(50.0F);
        suppliers_TBL.setAlignmentY(20.0F);
        suppliers_TBL.setGridColor(new java.awt.Color(255, 255, 255));
        suppliers_TBL.setOpaque(false);
        suppliers_TBL.setRowHeight(40);
        suppliers_TBL.setRowMargin(15);
        suppliers_TBL.setSelectionBackground(new java.awt.Color(102, 102, 255));
        suppliers_TBL.getTableHeader().setReorderingAllowed(false);
        suppliers_TBL.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                suppliers_TBLMouseMoved(evt);
            }
        });
        suppliers_TBL.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                suppliers_TBLMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                suppliers_TBLMouseReleased(evt);
            }
        });
        jScrollPane9.setViewportView(suppliers_TBL);

        jPanel1.add(jScrollPane9);
        jScrollPane9.setBounds(50, 200, 650, 400);

        jPanel8.setBackground(new java.awt.Color(255, 255, 255));
        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "SUPPLIER DATA", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.ABOVE_TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        jPanel8.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jPanel8KeyPressed(evt);
            }
        });
        jPanel8.setLayout(null);

        suppName.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, java.awt.Color.gray, null, null));
        suppName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                suppNameKeyPressed(evt);
            }
        });
        jPanel8.add(suppName);
        suppName.setBounds(110, 90, 240, 30);

        supAddress.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, java.awt.Color.gray, null, null));
        jPanel8.add(supAddress);
        supAddress.setBounds(110, 130, 240, 30);

        totalAmt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                totalAmtKeyTyped(evt);
            }
        });
        jPanel8.add(totalAmt);
        totalAmt.setBounds(110, 250, 240, 60);

        jLabel15.setText("Total Amount");
        jPanel8.add(jLabel15);
        jLabel15.setBounds(30, 270, 80, 27);

        jLabel18.setText("Contact Person");
        jPanel8.add(jLabel18);
        jLabel18.setBounds(20, 210, 90, 27);

        jLabel19.setText("Address");
        jPanel8.add(jLabel19);
        jLabel19.setBounds(60, 130, 50, 27);

        jLabel20.setText("Company Name");
        jPanel8.add(jLabel20);
        jLabel20.setBounds(10, 90, 90, 27);

        saveSupp.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        saveSupp.setText("Save");
        saveSupp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveSuppActionPerformed(evt);
            }
        });
        jPanel8.add(saveSupp);
        saveSupp.setBounds(180, 410, 130, 40);

        jLabel21.setText("Note");
        jPanel8.add(jLabel21);
        jLabel21.setBounds(70, 350, 30, 27);

        cotPerson.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                cotPersonKeyTyped(evt);
            }
        });
        jPanel8.add(cotPerson);
        cotPerson.setBounds(110, 210, 240, 30);

        supContact.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                supContactKeyTyped(evt);
            }
        });
        jPanel8.add(supContact);
        supContact.setBounds(110, 170, 240, 30);

        jLabel22.setText("Contact");
        jPanel8.add(jLabel22);
        jLabel22.setBounds(60, 170, 50, 27);

        suppNotes.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                suppNotesKeyPressed(evt);
            }
        });
        jPanel8.add(suppNotes);
        suppNotes.setBounds(110, 330, 240, 60);

        jButton7.setFont(new java.awt.Font("Tahoma", 0, 12)); // NOI18N
        jButton7.setText("Add Supplier");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        jPanel8.add(jButton7);
        jButton7.setBounds(160, 30, 120, 40);

        jPanel1.add(jPanel8);
        jPanel8.setBounds(730, 120, 390, 480);

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setLayout(null);

        jLabel33.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(153, 153, 153));
        jLabel33.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel33.setText("Suppliers");
        jPanel13.add(jLabel33);
        jLabel33.setBounds(70, 10, 200, 40);

        totSup.setEditable(false);
        totSup.setBackground(new java.awt.Color(84, 0, 255));
        totSup.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        totSup.setForeground(new java.awt.Color(255, 255, 255));
        jPanel13.add(totSup);
        totSup.setBounds(800, 20, 200, 30);

        supPhone.setText("Supplier Phone");
        jPanel13.add(supPhone);
        supPhone.setBounds(430, 10, 130, 30);

        jPanel1.add(jPanel13);
        jPanel13.setBounds(50, 20, 1180, 70);

        suppliers.add(jPanel1);
        jPanel1.setBounds(0, 0, 1190, 1270);

        cardpanel.add(suppliers, "card2");

        customers.setBackground(new java.awt.Color(255, 255, 255));
        customers.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        customers.setLayout(null);

        jPanel21.setBackground(new java.awt.Color(255, 255, 255));
        jPanel21.setLayout(null);

        custTbl.setForeground(new java.awt.Color(51, 51, 51));
        custTbl.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                " Name", "Address", "Contact", "Product", "Amount", "Note", "Date Due"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.String.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        custTbl.setAlignmentX(50.0F);
        custTbl.setAlignmentY(20.0F);
        custTbl.setGridColor(new java.awt.Color(255, 255, 255));
        custTbl.setOpaque(false);
        custTbl.setRowHeight(40);
        custTbl.setRowMargin(15);
        custTbl.setSelectionBackground(new java.awt.Color(102, 102, 255));
        custTbl.getTableHeader().setReorderingAllowed(false);
        custTbl.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                custTblMouseMoved(evt);
            }
        });
        custTbl.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                custTblMouseClicked(evt);
            }
            public void mouseReleased(java.awt.event.MouseEvent evt) {
                custTblMouseReleased(evt);
            }
        });
        jScrollPane8.setViewportView(custTbl);

        jPanel21.add(jScrollPane8);
        jScrollPane8.setBounds(10, 70, 690, 480);

        custSearch.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        custSearch.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                custSearchActionPerformed(evt);
            }
        });
        custSearch.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                custSearchKeyReleased(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                custSearchKeyTyped(evt);
            }
        });
        jPanel21.add(custSearch);
        custSearch.setBounds(10, 0, 240, 40);

        removeCUST.setText("Remove Customer");
        removeCUST.setToolTipText("Back");
        removeCUST.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                removeCUSTActionPerformed(evt);
            }
        });
        jPanel21.add(removeCUST);
        removeCUST.setBounds(480, 0, 210, 40);

        customers.add(jPanel21);
        jPanel21.setBounds(30, 100, 710, 510);

        jPanel22.setBackground(new java.awt.Color(255, 255, 255));
        jPanel22.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                jPanel22KeyPressed(evt);
            }
        });
        jPanel22.setLayout(null);

        custname.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, java.awt.Color.gray, null, null));
        custname.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                custnameKeyPressed(evt);
            }
        });
        jPanel22.add(custname);
        custname.setBounds(100, 50, 240, 30);

        custAddress.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, null, java.awt.Color.gray, null, null));
        jPanel22.add(custAddress);
        custAddress.setBounds(100, 90, 240, 30);
        jPanel22.add(custProduct);
        custProduct.setBounds(100, 170, 240, 50);

        jLabel38.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel38.setText("Total Amount");
        jPanel22.add(jLabel38);
        jLabel38.setBounds(0, 230, 90, 40);

        jLabel39.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel39.setText("Product");
        jPanel22.add(jLabel39);
        jLabel39.setBounds(20, 180, 70, 27);

        jLabel41.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel41.setText("Address");
        jPanel22.add(jLabel41);
        jLabel41.setBounds(20, 90, 70, 27);

        jLabel45.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel45.setText("Customer");
        jPanel22.add(jLabel45);
        jLabel45.setBounds(10, 50, 80, 27);

        jLabel52.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel52.setText("Note");
        jPanel22.add(jLabel52);
        jLabel52.setBounds(40, 320, 50, 27);

        custContact.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                custContactKeyTyped(evt);
            }
        });
        jPanel22.add(custContact);
        custContact.setBounds(100, 130, 240, 30);

        jLabel53.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel53.setText("Contact");
        jPanel22.add(jLabel53);
        jLabel53.setBounds(20, 130, 70, 27);

        custNote.setColumns(20);
        custNote.setRows(5);
        custNote.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                custNoteKeyPressed(evt);
            }
        });
        jScrollPane6.setViewportView(custNote);

        jPanel22.add(jScrollPane6);
        jScrollPane6.setBounds(100, 280, 240, 90);

        custAmt.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                custAmtKeyPressed(evt);
            }
            public void keyTyped(java.awt.event.KeyEvent evt) {
                custAmtKeyTyped(evt);
            }
        });
        jPanel22.add(custAmt);
        custAmt.setBounds(100, 230, 240, 40);

        jLabel14.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel14.setText("Due Date");
        jPanel22.add(jLabel14);
        jLabel14.setBounds(30, 380, 60, 27);

        payDate.setDateFormatString("yyyy-MM-dd");
        jPanel22.add(payDate);
        payDate.setBounds(100, 380, 250, 30);

        saveCust.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        saveCust.setText("Save");
        saveCust.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveCustActionPerformed(evt);
            }
        });
        jPanel22.add(saveCust);
        saveCust.setBounds(160, 430, 150, 40);

        jLabel77.setBackground(new java.awt.Color(0, 153, 153));
        jLabel77.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel77.setForeground(new java.awt.Color(51, 51, 51));
        jLabel77.setText("New Customer");
        jLabel77.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jLabel77.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jLabel77MouseClicked(evt);
            }
        });
        jPanel22.add(jLabel77);
        jLabel77.setBounds(130, 0, 140, 20);

        customers.add(jPanel22);
        jPanel22.setBounds(750, 100, 410, 500);

        jPanel23.setBackground(new java.awt.Color(255, 255, 255));
        jPanel23.setLayout(null);

        jLabel54.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel54.setForeground(new java.awt.Color(153, 153, 153));
        jLabel54.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel54.setText("Customers");
        jPanel23.add(jLabel54);
        jLabel54.setBounds(70, 10, 220, 40);
        jPanel23.add(custPhone);
        custPhone.setBounds(450, 10, 170, 22);

        totalCust.setEditable(false);
        totalCust.setBackground(new java.awt.Color(51, 51, 255));
        totalCust.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        totalCust.setForeground(new java.awt.Color(255, 255, 255));
        totalCust.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        jPanel23.add(totalCust);
        totalCust.setBounds(740, 10, 280, 30);

        customers.add(jPanel23);
        jPanel23.setBounds(70, 20, 1140, 60);

        cardpanel.add(customers, "card2");

        settings.setBackground(new java.awt.Color(255, 255, 255));
        settings.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white, java.awt.Color.white));
        settings.setLayout(null);

        jPanel35.setLayout(null);
        settings.add(jPanel35);
        jPanel35.setBounds(50, 539, 610, 0);

        setting_card.setBackground(new java.awt.Color(204, 204, 255));
        setting_card.setLayout(new java.awt.CardLayout());

        bus_data.setBackground(new java.awt.Color(255, 255, 255));
        bus_data.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "BUSINESS DATA", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.ABOVE_TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        bus_data.setForeground(new java.awt.Color(255, 255, 255));
        bus_data.setMinimumSize(new java.awt.Dimension(600, 460));
        bus_data.setLayout(null);

        jLabel60.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel60.setText("Digital Address");
        bus_data.add(jLabel60);
        jLabel60.setBounds(30, 80, 100, 30);

        jLabel61.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel61.setText("Business Contact");
        bus_data.add(jLabel61);
        jLabel61.setBounds(40, 160, 90, 30);

        jLabel62.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel62.setText("City/Town");
        bus_data.add(jLabel62);
        jLabel62.setBounds(50, 120, 80, 30);

        jLabel63.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel63.setText("Business Name");
        bus_data.add(jLabel63);
        jLabel63.setBounds(40, 40, 90, 30);

        saveComp.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        saveComp.setText("Update");
        saveComp.setToolTipText("");
        saveComp.addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {
            public void mouseMoved(java.awt.event.MouseEvent evt) {
                saveCompMouseMoved(evt);
            }
        });
        saveComp.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                saveCompMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                saveCompMouseExited(evt);
            }
        });
        saveComp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                saveCompActionPerformed(evt);
            }
        });
        bus_data.add(saveComp);
        saveComp.setBounds(180, 250, 140, 40);
        bus_data.add(businessAddress);
        businessAddress.setBounds(140, 80, 260, 30);

        businessPhone.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                businessPhoneKeyPressed(evt);
            }
        });
        bus_data.add(businessPhone);
        businessPhone.setBounds(140, 160, 260, 30);
        bus_data.add(businessLocation);
        businessLocation.setBounds(140, 120, 260, 30);
        bus_data.add(businessname);
        businessname.setBounds(140, 40, 260, 30);

        jLabel69.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel69.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel69.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jLabel69.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        bus_data.add(jLabel69);
        jLabel69.setBounds(190, 50, 120, 40);

        jLabel66.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel66.setText("Business mail");
        bus_data.add(jLabel66);
        jLabel66.setBounds(40, 200, 90, 30);

        businessMail.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                businessMailKeyPressed(evt);
            }
        });
        bus_data.add(businessMail);
        businessMail.setBounds(140, 200, 260, 30);

        setting_card.add(bus_data, "card2");

        prodCategory.setBackground(new java.awt.Color(255, 255, 255));
        prodCategory.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "PRODUCT CATEGORY", javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.ABOVE_TOP, new java.awt.Font("Segoe UI", 1, 14))); // NOI18N
        prodCategory.setLayout(null);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(null);

        categories.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                categoriesActionPerformed(evt);
            }
        });
        jPanel2.add(categories);
        categories.setBounds(110, 30, 260, 30);

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/pos/system/img/Remove_30px.png"))); // NOI18N
        jButton2.setToolTipText("Delete selected category");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton2);
        jButton2.setBounds(390, 30, 50, 30);

        jLabel9.setBackground(new java.awt.Color(153, 153, 153));
        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        jLabel9.setText("All Categories");
        jLabel9.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        jPanel2.add(jLabel9);
        jLabel9.setBounds(10, 30, 90, 30);

        cartName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cartNameActionPerformed(evt);
            }
        });
        cartName.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyPressed(java.awt.event.KeyEvent evt) {
                cartNameKeyPressed(evt);
            }
        });
        jPanel2.add(cartName);
        cartName.setBounds(110, 150, 280, 30);

        loginBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        loginBtn.setText("Save");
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
        loginBtn.setBounds(180, 210, 150, 40);

        jLabel6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel6.setText("New Category");
        jPanel2.add(jLabel6);
        jLabel6.setBounds(180, 100, 150, 40);

        prodCategory.add(jPanel2);
        jPanel2.setBounds(30, 30, 460, 320);

        setting_card.add(prodCategory, "card3");

        settings.add(setting_card);
        setting_card.setBounds(360, 60, 520, 380);

        catBtn.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        catBtn.setText("Add Product Category");
        catBtn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        catBtn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                catBtnActionPerformed(evt);
            }
        });
        settings.add(catBtn);
        catBtn.setBounds(620, 20, 220, 30);

        buzData.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        buzData.setText("Business Data");
        buzData.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        buzData.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                buzDataMouseClicked(evt);
            }
        });
        buzData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buzDataActionPerformed(evt);
            }
        });
        settings.add(buzData);
        buzData.setBounds(390, 20, 190, 30);

        jLabel68.setFont(new java.awt.Font("Segoe UI", 0, 36)); // NOI18N
        jLabel68.setForeground(new java.awt.Color(153, 153, 153));
        jLabel68.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel68.setText("Settings");
        settings.add(jLabel68);
        jLabel68.setBounds(70, 10, 220, 70);

        cardpanel.add(settings, "card2");

        getContentPane().add(cardpanel, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 60, 1230, 630));

        frameBg.setBackground(new java.awt.Color(255, 255, 255));
        frameBg.setLayout(null);
        getContentPane().add(frameBg, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1530, 800));

        setSize(new java.awt.Dimension(1686, 929));
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void product_LabelMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_product_LabelMouseMoved
        product_Label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_product_LabelMouseMoved

    private void product_LabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_product_LabelMouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();
        cardpanel.add(products);
    }//GEN-LAST:event_product_LabelMouseClicked

    private void product_LabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_product_LabelMouseEntered
        product_Label.setForeground(Color.lightGray);
    }//GEN-LAST:event_product_LabelMouseEntered

    private void product_LabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_product_LabelMouseExited
        product_Label.setForeground(Color.white);
    }//GEN-LAST:event_product_LabelMouseExited

    private void prod_LabelMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_prod_LabelMouseMoved
        prod_Label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_prod_LabelMouseMoved

    private void prod_LabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_prod_LabelMouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();

    }//GEN-LAST:event_prod_LabelMouseClicked

    private void prod_LabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_prod_LabelMouseEntered
        prod_Label.setForeground(Color.lightGray);
    }//GEN-LAST:event_prod_LabelMouseEntered

    private void prod_LabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_prod_LabelMouseExited
        prod_Label.setForeground(Color.white);
    }//GEN-LAST:event_prod_LabelMouseExited

    private void sell_LabelMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sell_LabelMouseMoved
        sell_Label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_sell_LabelMouseMoved

    private void sell_LabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sell_LabelMouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();
        cardpanel.add(sell_product);
        SellProduct sell= new  SellProduct();
        

       

    }//GEN-LAST:event_sell_LabelMouseClicked

    private void sell_LabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sell_LabelMouseEntered
        sell_Label.setForeground(Color.lightGray);
    }//GEN-LAST:event_sell_LabelMouseEntered

    private void sell_LabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sell_LabelMouseExited
        sell_Label.setForeground(Color.white);
    }//GEN-LAST:event_sell_LabelMouseExited

    private void sup_LabelMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sup_LabelMouseMoved
        sup_Label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_sup_LabelMouseMoved

    private void sup_LabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sup_LabelMouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();
        cardpanel.add(suppliers);

    }//GEN-LAST:event_sup_LabelMouseClicked

    private void sup_LabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sup_LabelMouseEntered
        sup_Label.setForeground(Color.lightGray);
    }//GEN-LAST:event_sup_LabelMouseEntered

    private void sup_LabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sup_LabelMouseExited
        sup_Label.setForeground(Color.white);
    }//GEN-LAST:event_sup_LabelMouseExited

    private void custLabelMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_custLabelMouseMoved
        custLabel.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_custLabelMouseMoved

    private void custLabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_custLabelMouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();
        cardpanel.add(customers);
    }//GEN-LAST:event_custLabelMouseClicked

    private void custLabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_custLabelMouseEntered
        custLabel.setForeground(Color.lightGray);
    }//GEN-LAST:event_custLabelMouseEntered

    private void custLabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_custLabelMouseExited
        custLabel.setForeground(Color.white);
    }//GEN-LAST:event_custLabelMouseExited

    private void dash_LabelMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dash_LabelMouseMoved
        dash_Label.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_dash_LabelMouseMoved

    private void dash_LabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dash_LabelMouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();
        cardpanel.add(dashboard);
    }//GEN-LAST:event_dash_LabelMouseClicked

    private void dash_LabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dash_LabelMouseEntered
        dash_Label.setForeground(Color.lightGray);
    }//GEN-LAST:event_dash_LabelMouseEntered

    private void dash_LabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dash_LabelMouseExited
        dash_Label.setForeground(Color.white);
    }//GEN-LAST:event_dash_LabelMouseExited

    private void sales_rtpMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sales_rtpMouseMoved
        sales_rtp.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_sales_rtpMouseMoved

    private void sales_rtpMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sales_rtpMouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();
        cardpanel.add(salesReport);
        allTransactions();
    }//GEN-LAST:event_sales_rtpMouseClicked

    private void sales_rtpMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sales_rtpMouseEntered
        sales_rtp.setForeground(Color.lightGray);
    }//GEN-LAST:event_sales_rtpMouseEntered

    private void sales_rtpMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sales_rtpMouseExited
        sales_rtp.setForeground(Color.white);
    }//GEN-LAST:event_sales_rtpMouseExited

    private void jLabel64MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel64MouseClicked
        if (JOptionPane.showConfirmDialog(null,
            "Do you want to logout?", "Leaving?",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){

        this.dispose();

        }
    }//GEN-LAST:event_jLabel64MouseClicked

    private void users_LabelMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_users_LabelMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_users_LabelMouseMoved

    private void users_LabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_users_LabelMouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();
        cardpanel.add(users);
    }//GEN-LAST:event_users_LabelMouseClicked

    private void users_LabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_users_LabelMouseEntered
        users_Label.setForeground(Color.lightGray);
    }//GEN-LAST:event_users_LabelMouseEntered

    private void users_LabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_users_LabelMouseExited
        users_Label.setForeground(Color.white);
    }//GEN-LAST:event_users_LabelMouseExited

    private void jLabel36MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel36MouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();
        
    }//GEN-LAST:event_jLabel36MouseClicked

    private void settings_LabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_settings_LabelMouseClicked
       cardpanel.removeAll();
       cardpanel.repaint();
       cardpanel.revalidate();
       cardpanel.add(settings);
    }//GEN-LAST:event_settings_LabelMouseClicked

    private void settings_LabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_settings_LabelMouseEntered
        settings_Label.setForeground(Color.lightGray);
    }//GEN-LAST:event_settings_LabelMouseEntered

    private void settings_LabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_settings_LabelMouseExited
        settings_Label.setForeground(Color.white);
    }//GEN-LAST:event_settings_LabelMouseExited

    private void userac_LblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userac_LblMouseClicked
        PasswordChange change= new PasswordChange();
        change.setVisible(Boolean.TRUE);
    }//GEN-LAST:event_userac_LblMouseClicked

    private void userac_LblMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userac_LblMouseEntered
        userac_Lbl.setForeground(Color.lightGray);
    }//GEN-LAST:event_userac_LblMouseEntered

    private void userac_LblMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userac_LblMouseExited
        userac_Lbl.setForeground(Color.white);
    }//GEN-LAST:event_userac_LblMouseExited

    private void logout_LabelMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_LabelMouseClicked
        if (JOptionPane.showConfirmDialog(null,
            "Do you want to logout?", "Leaving?",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
        this.dispose();
        UserLogin login= new UserLogin();
        login.setVisible(true);
     
        }
    }//GEN-LAST:event_logout_LabelMouseClicked

    private void logout_LabelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_LabelMouseEntered
        logout_Label.setForeground(Color.lightGray);
    }//GEN-LAST:event_logout_LabelMouseEntered

    private void logout_LabelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_logout_LabelMouseExited
        logout_Label.setForeground(Color.white);
    }//GEN-LAST:event_logout_LabelMouseExited

    private void home_lblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_home_lblMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_home_lblMouseMoved

    private void home_lblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_home_lblMouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();
        cardpanel.add(home);
    }//GEN-LAST:event_home_lblMouseClicked

    private void home_lblMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_home_lblMouseEntered
       home_lbl.setForeground(Color.lightGray);
    }//GEN-LAST:event_home_lblMouseEntered

    private void home_lblMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_home_lblMouseExited
        home_lbl.setForeground(Color.white);
    }//GEN-LAST:event_home_lblMouseExited

    private void jLabel3MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseMoved
        jLabel2.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_jLabel3MouseMoved

    private void jLabel3MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel3MouseClicked
        expiredProducts();
    }//GEN-LAST:event_jLabel3MouseClicked

    private void expMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_expMouseMoved
        exp.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_expMouseMoved

    private void expMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_expMouseClicked
        expiredProducts();
    }//GEN-LAST:event_expMouseClicked

    private void prodnameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_prodnameKeyPressed

    }//GEN-LAST:event_prodnameKeyPressed

    private void prodnameKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_prodnameKeyReleased
       
    }//GEN-LAST:event_prodnameKeyReleased

    private void expDateKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_expDateKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            product_checks();
        }
    }//GEN-LAST:event_expDateKeyPressed

    private void sellPxKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_sellPxKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            product_checks();
        }
    }//GEN-LAST:event_sellPxKeyPressed

    private void sellPxKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_sellPxKeyReleased

    }//GEN-LAST:event_sellPxKeyReleased

    private void sellPxKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_sellPxKeyTyped
        char c= evt.getKeyChar();
        if(Character.isLetter(c) && !evt.isAltDown()){
            evt.consume();
        }
    }//GEN-LAST:event_sellPxKeyTyped

    private void costPxActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_costPxActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_costPxActionPerformed

    private void costPxKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_costPxKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            product_checks();
        }
    }//GEN-LAST:event_costPxKeyPressed

    private void costPxKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_costPxKeyTyped
        char c= evt.getKeyChar();
        if(Character.isLetter(c) && !evt.isAltDown()){
            evt.consume();
        }
    }//GEN-LAST:event_costPxKeyTyped

    private void proQtyKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_proQtyKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            product_checks();
        }
    }//GEN-LAST:event_proQtyKeyPressed

    private void minQtyKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_minQtyKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            validateNewProd();
        }
    }//GEN-LAST:event_minQtyKeyPressed

    private void suppKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_suppKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            validateNewProd();
        }
    }//GEN-LAST:event_suppKeyPressed

    private void proSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_proSaveActionPerformed
        validateNewProd();

    }//GEN-LAST:event_proSaveActionPerformed

    private void prodcat_comboMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_prodcat_comboMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_prodcat_comboMouseClicked

    private void prodcat_comboMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_prodcat_comboMouseEntered
        // TODO add your handling code here:
    }//GEN-LAST:event_prodcat_comboMouseEntered

    private void prodcat_comboMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_prodcat_comboMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_prodcat_comboMouseReleased

    private void product_TblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_product_TblMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_product_TblMouseMoved

    private void product_TblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_product_TblMouseClicked
        productDetails();

    }//GEN-LAST:event_product_TblMouseClicked

    private void product_TblMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_product_TblMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_product_TblMouseReleased

    private void product_TblKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_product_TblKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            productDetails();
        }
    }//GEN-LAST:event_product_TblKeyPressed

    private void searchMouseDragged(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchMouseDragged
        // TODO add your handling code here:
    }//GEN-LAST:event_searchMouseDragged

    private void searchMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_searchMouseMoved
        jButton1.setCursor(Cursor.getPredefinedCursor(Cursor.TEXT_CURSOR));
    }//GEN-LAST:event_searchMouseMoved

    private void searchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchActionPerformed

    }//GEN-LAST:event_searchActionPerformed

    private void searchKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchKeyPressed

    }//GEN-LAST:event_searchKeyPressed

    private void searchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchKeyReleased

    }//GEN-LAST:event_searchKeyReleased

    private void searchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_searchKeyTyped
        /*try{
            String query="select * from products where productname like?";
            pst=con.prepareStatement(query);
            pst.setString(1, '%'+search.getText()+'%');
            pst.execute();
            JOptionPane.showMessageDialog(null, "Product deleted");

        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }*/

        //Searching from TBL
        DefaultTableModel table=(DefaultTableModel)product_Tbl.getModel();
        String find= search.getText().toLowerCase();
        TableRowSorter<DefaultTableModel> tr=new TableRowSorter<>(table);
        product_Tbl.setRowSorter(tr);
        tr.setRowFilter(RowFilter.regexFilter(find));
    }//GEN-LAST:event_searchKeyTyped

    private void jButton5MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton5MouseMoved
        jButton5.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_jButton5MouseMoved

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        //deleting selected item
        if(product_Tbl.getSelectionModel().isSelectionEmpty()==true){
            JOptionPane.showMessageDialog(null, "select product to delete");
        }else{
            if(JOptionPane.showConfirmDialog(null,
                "Do you want delete product?", "Really deleting?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            int row=product_Tbl.getSelectedRow();
            String tableCLICK=(product_Tbl.getModel().getValueAt(row, 0).toString());
            try{
                String query="delete from products where product_code=?";
                pst=con.prepareStatement(query);
                pst.setString(1, tableCLICK);
                pst.execute();
                JOptionPane.showMessageDialog(null, "Product deleted");
                products();

                /*cllearinin the cells i the table
                for (int i = 0; i < product_Tbl.getRowCount(); i++){
                    for(int j = 0; j < product_Tbl.getColumnCount(); j++) {
                        product_Tbl.setValueAt("", i, j);
                        products();
                    }
                }*/
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton1MouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseMoved
        jButton1.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_jButton1MouseMoved

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        productList();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        catShow();
        clearFields();
        categories.removeAll();
        get_productCode();
        proSave.setText("Save");
    }//GEN-LAST:event_jButton3ActionPerformed

    private void saveCompMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_saveCompMouseMoved
        saveComp.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_saveCompMouseMoved

    private void saveCompMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_saveCompMouseEntered
        
    }//GEN-LAST:event_saveCompMouseEntered

    private void saveCompMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_saveCompMouseExited
       
    }//GEN-LAST:event_saveCompMouseExited

    private void saveCompActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveCompActionPerformed
        compSettings();
    }//GEN-LAST:event_saveCompActionPerformed

    private void businessPhoneKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_businessPhoneKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            compSettings();
        }
    }//GEN-LAST:event_businessPhoneKeyPressed

    private void businessMailKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_businessMailKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_businessMailKeyPressed

    private void catBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_catBtnActionPerformed
        setting_card.removeAll();
        setting_card.repaint();
        setting_card.revalidate();
        setting_card.add(prodCategory);
        
    }//GEN-LAST:event_catBtnActionPerformed

    private void digiAddActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_digiAddActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_digiAddActionPerformed

    private void buzDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_buzDataActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_buzDataActionPerformed

    private void loginBtnMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_loginBtnMouseMoved
        loginBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_loginBtnMouseMoved

    private void loginBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_loginBtnActionPerformed
        if("".equals(cartName.getText())){
            JOptionPane.showMessageDialog(null, "Enter User ID and Password");
        }else{
            checkCat();
        }
    }//GEN-LAST:event_loginBtnActionPerformed

    private void cartNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cartNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cartNameActionPerformed

    private void cartNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cartNameKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            checkCat();
        }
    }//GEN-LAST:event_cartNameKeyPressed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        try{
            String myQuery="select *from category";
            pst=con.prepareStatement(myQuery);
            rs=pst.executeQuery();
            if(rs.next()){
                if (JOptionPane.showConfirmDialog(null,
                    "Deleting Category?", "Delete Category?",
                    JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                try{
                    String query="delete from category where name=?";
                    pst=con.prepareStatement(query);
                    pst.setString(1, categories.getSelectedItem().toString());
                    pst.execute();
                    JOptionPane.showMessageDialog(null, "Category Deleted");
                    categories.removeAllItems();
                    catShow();
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
            }
        }else{
            JOptionPane.showMessageDialog(null, "There is no category to delete");
        }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void categoriesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_categoriesActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_categoriesActionPerformed

    private void buzDataMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_buzDataMouseClicked
        setting_card.removeAll();
        setting_card.repaint();
        setting_card.revalidate();
        setting_card.add(bus_data);
    }//GEN-LAST:event_buzDataMouseClicked

    private void tranIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tranIDActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tranIDActionPerformed

    private void addProdButtonMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_addProdButtonMouseMoved
        addProdButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_addProdButtonMouseMoved

    private void addProdButtonActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_addProdButtonActionPerformed
        addSales();
    }//GEN-LAST:event_addProdButtonActionPerformed

    private void qtySpinnerMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_qtySpinnerMouseMoved
        qtySpinner.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_qtySpinnerMouseMoved

    private void qtySpinnerKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_qtySpinnerKeyTyped
        char c= evt.getKeyChar();
        if(Character.isDigit(c)){
            evt.consume();
        }
    }//GEN-LAST:event_qtySpinnerKeyTyped

    private void salesComboPopupMenuWillBecomeInvisible(javax.swing.event.PopupMenuEvent evt) {//GEN-FIRST:event_salesComboPopupMenuWillBecomeInvisible

    }//GEN-LAST:event_salesComboPopupMenuWillBecomeInvisible

    private void salesComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_salesComboActionPerformed
       
    }//GEN-LAST:event_salesComboActionPerformed

    private void salesComboKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_salesComboKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            addSales();
        }
    }//GEN-LAST:event_salesComboKeyPressed

    private void saveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveActionPerformed
        DecimalFormat decf = new DecimalFormat();
        if(salesTbl.getRowCount()<1){
            JOptionPane.showMessageDialog(null, "No transaction to save");
        }else if(JOptionPane.showConfirmDialog(null,
            "Do you continue?", "Really saving?",
            JOptionPane.YES_NO_OPTION,
            JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
        cashPanel.setVisible(Boolean.TRUE);

        try{
            decf.setMaximumFractionDigits(2);
            String myCost="select sum(amount) from salesholder where order_num=?";
            pst=con.prepareStatement(myCost);
            pst.setString(1, CODE.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                String payTotal=rs.getString("sum(amount)");
                 double totCost;
                
                DecimalFormat dec=new DecimalFormat("0.00");
                if(payTotal.contains(".")){
                    totCost=Double.valueOf(payTotal+"000");
                }else{
                    totCost=Double.valueOf(payTotal+".000");
                }
                String payableAmt=String.valueOf(dec.format(totCost));

               
                String myTotal=String.valueOf(decf.format(totCost));

                totalProdCost.setText("Total amount: GHS "+payableAmt);
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
        }else{
            //delete saved data from salesholder and quantities from products
            delete();

        }
    }//GEN-LAST:event_saveActionPerformed

    private void deleteMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_deleteMouseMoved
        delete.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_deleteMouseMoved

    private void deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_deleteActionPerformed

        if(salesTbl.getRowCount()<1){
            JOptionPane.showMessageDialog(null, "No row to delete");
        }else if(salesTbl.getSelectionModel().isSelectionEmpty()==true){
            JOptionPane.showMessageDialog(null, "select row to delete");
        }else{
            int row=salesTbl.getSelectedRow();
            String tableCLICK=(salesTbl.getModel().getValueAt(row, 0).toString());
            try{
                String query="select * from products where product_code=?";
                pst=con.prepareStatement(query);
                pst.setString(1, tableCLICK);
                rs=pst.executeQuery();
                if(rs.next()){
                    String code=rs.getString("product_code");
                    String qtyLeft=rs.getString("qty_left");
                    String qtySold=rs.getString("qty_sold");

                    int left=Integer.parseInt(qtyLeft);
                    int sold=Integer.parseInt(qtySold);
                    //selecting the quantity undone
                    try{
                        String query2="select * from salesholder where product_code=? and order_num=?";
                        pst=con.prepareStatement(query2);
                        pst.setString(1, code);
                        pst.setString(2, CODE.getText());
                        rs=pst.executeQuery();
                        if(rs.next()){
                            String prodCode=rs.getString("product_code");
                            String OrderNum=rs.getString("order_num");
                            String qty=rs.getString("quantity");
                            int QTY=Integer.parseInt(qty);

                            int LEFT=(left+ QTY);
                            int SOLD=(sold+ QTY);

                            String quanityLeft=String.valueOf(LEFT);
                            String quantitySold=String.valueOf(SOLD);

                            //updating the product table
                            try{
                                String update="update products set qty_left=?, qty_sold=? where product_code=? ";
                                pst=con.prepareStatement(update);
                                pst.setString(1, quanityLeft);
                                pst.setString(2, quantitySold);
                                pst.setString(3, prodCode);
                                pst.execute();

                                //delating from sales holder
                                try{
                                    String del="delete from salesholder where product_code=? and order_num=? ";
                                    pst=con.prepareStatement(del);
                                    pst.setString(1, prodCode);
                                    pst.setString(2, OrderNum);
                                    pst.execute();

                                    ///Adding data to sales order table

                                    //Removing selected row

                                    DefaultTableModel model = (DefaultTableModel) salesTbl.getModel();
                                    try{
                                        int SelectedRowIndex = salesTbl.getSelectedRow();
                                        model.removeRow(SelectedRowIndex);
                                    }catch(Exception ex){
                                        JOptionPane.showMessageDialog(null, ex);
                                    }
                                }catch(Exception ex){
                                    JOptionPane.showMessageDialog(null, ex);
                                }
                            }catch(Exception ex){
                                JOptionPane.showMessageDialog(null, ex);
                            }
                        }
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(null, ex);
                    }
                }
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_deleteActionPerformed

    private void cashPdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cashPdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cashPdActionPerformed

    private void cashPdKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cashPdKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            salesOK();
        }
    }//GEN-LAST:event_cashPdKeyPressed

    private void cashPdKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cashPdKeyTyped
        char c= evt.getKeyChar();
        if(Character.isLetter(c) && !evt.isAltDown()){
            evt.consume();
        }else{
            okBtn.setEnabled(Boolean.TRUE);
        }
    }//GEN-LAST:event_cashPdKeyTyped

    private void custNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_custNameKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            salesOK();
        }
    }//GEN-LAST:event_custNameKeyPressed

    private void okBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_okBtnActionPerformed
        salesOK();
    }//GEN-LAST:event_okBtnActionPerformed

    private void totalProdCostKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalProdCostKeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_totalProdCostKeyPressed

    private void salesTblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salesTblMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_salesTblMouseMoved

    private void salesTblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salesTblMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_salesTblMouseClicked

    private void salesTblMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_salesTblMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_salesTblMouseReleased

    private void salesTblKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_salesTblKeyPressed
        int row=salesTbl.getSelectedRow();
        String Edited=(salesTbl.getModel().getValueAt(row, 3).toString());//quantity
        String itemCode=(salesTbl.getModel().getValueAt(row, 0).toString());//product code
        String prx=(salesTbl.getModel().getValueAt(row, 2).toString());//
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){

            int editQty=Integer.parseInt(Edited);// new quantity being purchsed
            if(editQty<=0){
                JOptionPane.showMessageDialog(null, "Invalid quantity");
            }else{
                //selecting details from products
                try{
                    String query="select * from products where product_code=?";
                    pst=con.prepareStatement(query);
                    pst.setString(1, itemCode); //order number
                    rs=pst.executeQuery();
                    if(rs.next()){
                        String details=rs.getString("productname");
                        String prodQTYlft=rs.getString("qty_left"); //databse qty
                        String prodQTYsold=rs.getString("qty_sold");//db qty sold
                        String prodProfit=rs.getString("profit");//db profit
                        String prodPrice=rs.getString("selling_price");//db profit
                        String oriProdPrice=rs.getString("original_price");//db profit

                        //checking if edited table qty is more than db quantity left
                        try{
                            String query1="select * from salesholder where order_num=? and product_code=?";
                            pst=con.prepareStatement(query1);
                            pst.setString(1, CODE.getText()); //order number
                            pst.setString(2, itemCode); //order number
                            rs=pst.executeQuery();
                            if(rs.next()){
                                String QTY=rs.getString("quantity"); //qty in salesholder

                                //String to integer conversions
                                int holderQty=Integer.parseInt(QTY); //qty in salesholder
                                int dbLeft=Integer.parseInt(prodQTYlft);//qty left in products
                                int dbsold=Integer.parseInt(prodQTYsold);//qty sold in products

                                int newQtyLeft=dbLeft+holderQty;
                                int newQtySold=dbsold-holderQty;

                                //updating the databse

                                //updating amount in salesholder
                                double updateqty=Double.valueOf(Edited);
                                double price=Double.valueOf(prodPrice);
                                double SPamt=price*updateqty;// amount for the products purchased
                                String amount=String.valueOf(SPamt);
                                float salesAmt=Float.valueOf(amount);
                                // double newAmount=Double.valueOf(amount);// amount for salesholder

                                //updating profit in salupdateqtyesholder
                                double ORIGINAL=Double.valueOf(oriProdPrice);//proginal price
                                double origAmt=ORIGINAL*editQty;// original product cost
                                double prf=SPamt-origAmt;
                                String profit=String.valueOf(prf);
                                float totalPrf=Float.valueOf(profit);
                                String mainProfit=String.valueOf(totalPrf);

                                //updating with the new quantity sold
                                int updatedSold=newQtySold+editQty;
                                int updatedLeft=newQtyLeft-editQty;

                                if(editQty>dbLeft){
                                    JOptionPane.showMessageDialog(null, "Qty selected is more than Qty left of "+details);
                                }else{
                                    try{
                                        String query3="update products set qty_sold=?, qty_left=? where product_code=?";
                                        pst=con.prepareStatement(query3);
                                        pst.setString(1, String.valueOf(updatedSold));
                                        pst.setString(2, String.valueOf(updatedLeft));
                                        pst.setString(3, itemCode);
                                        pst.execute();

                                        try{
                                            String query2="update salesholder set quantity=?, amount=?, profit=? where product_code=? and order_num=?";
                                            pst=con.prepareStatement(query2);
                                            pst.setString(1, Edited);
                                            pst.setString(2, String.valueOf(salesAmt));
                                            pst.setString(3, String.valueOf(totalPrf));
                                            pst.setString(4,itemCode);
                                            pst.setString(5, CODE.getText());
                                            pst.execute();

                                            //updating products
                                            update();
                                            amountPayableUpdate();

                                        }catch(Exception ex){
                                            JOptionPane.showMessageDialog(null, ex);
                                        }

                                    }catch(Exception ex){
                                        JOptionPane.showMessageDialog(null, ex);
                                    }

                                }

                            }
                        }catch(Exception ex){
                            JOptionPane.showMessageDialog(null, ex);
                        }

                    }
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }

            }
        }
    }//GEN-LAST:event_salesTblKeyPressed

    private void salesTblKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_salesTblKeyReleased

    }//GEN-LAST:event_salesTblKeyReleased

    private void salesTblKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_salesTblKeyTyped
        char c= evt.getKeyChar();
        if(!Character.isDigit(c)){
            evt.consume();
        }
    }//GEN-LAST:event_salesTblKeyTyped

    private void prodcat_comboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prodcat_comboActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_prodcat_comboActionPerformed

    private void userNAMEKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_userNAMEKeyPressed
        userKeyEvt();
    }//GEN-LAST:event_userNAMEKeyPressed

    private void userNAMEKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_userNAMEKeyTyped
        char c= evt.getKeyChar();
        if(!Character.isAlphabetic(c) && !Character.isWhitespace(c)){
            evt.consume();
        }
    }//GEN-LAST:event_userNAMEKeyTyped

    private void userPHONEKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_userPHONEKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            userID_Check();
            if(userPOSITION.getSelectedIndex()==1){
                String post="Admin";
                try{
                    String query="select count(id) from user where position=?";
                    pst=con.prepareStatement(query);
                    pst.setString(1, post);
                    rs=pst.executeQuery();
                    if(rs.next()){
                        String count=rs.getString("count(id)");
                        int counter=Integer.parseInt(count);
                        if(counter>0){
                            JOptionPane.showMessageDialog(null, "Admin already exist \n select User");
                            userPOSITION.addItem("User");
                        }else{
                            userReg();
                        }
                    }
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }   }

            }
    }//GEN-LAST:event_userPHONEKeyPressed

    private void userPHONEKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_userPHONEKeyTyped
        char c= evt.getKeyChar();
        if(!Character.isDigit(c)){
            evt.consume();
        }
    }//GEN-LAST:event_userPHONEKeyTyped

    private void saveUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveUserActionPerformed
        userReg();
    }//GEN-LAST:event_saveUserActionPerformed

    private void userPOSITIONMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_userPOSITIONMouseClicked
        
    }//GEN-LAST:event_userPOSITIONMouseClicked

    private void userPOSITIONActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userPOSITIONActionPerformed
      
    }//GEN-LAST:event_userPOSITIONActionPerformed

    private void jButton14ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton14ActionPerformed
        
    }//GEN-LAST:event_jButton14ActionPerformed

    private void userGENDERActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_userGENDERActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_userGENDERActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        saveUser.setText("Save");
        
        uidHide.setVisible(Boolean.FALSE);
        photo.setIcon(null);
        userNAME.setText("");
        userGENDER.setSelectedItem("Male");
        userPHONE.setText("");
        userPOSITION.setSelectedItem("User");
        userDOB.setDate(null);
        saveUser.setEnabled(Boolean.TRUE);
        jButton14.setEnabled(Boolean.TRUE);
    }//GEN-LAST:event_jButton4ActionPerformed

    private void empsearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_empsearchKeyReleased

    }//GEN-LAST:event_empsearchKeyReleased

    private void empsearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_empsearchKeyTyped
        DefaultTableModel table=(DefaultTableModel)usersTbl.getModel();
        String find= empsearch.getText().toLowerCase();
        TableRowSorter<DefaultTableModel> tr=new TableRowSorter<>(table);
        usersTbl.setRowSorter(tr);
        tr.setRowFilter(RowFilter.regexFilter(find));
    }//GEN-LAST:event_empsearchKeyTyped

    private void delUserActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delUserActionPerformed
        int row=usersTbl.getSelectedRow();
        String tableCLICK=(usersTbl.getModel().getValueAt(row, 2).toString());
        if(usersTbl.getSelectionModel().isSelectionEmpty()==true){
            JOptionPane.showMessageDialog(null, "Select user to remove");
        }else{
            if(JOptionPane.showConfirmDialog(null,
                "Do you continue?", "Really saving?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            try{
                String query="delete from user where userid=?";
                pst=con.prepareStatement(query);
                pst.setString(1, tableCLICK);
                pst.execute();
                JOptionPane.showMessageDialog(null, "User removed");
                allUsers();
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
        }
    }//GEN-LAST:event_delUserActionPerformed

    private void usersTblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_usersTblMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_usersTblMouseMoved

    private void usersTblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_usersTblMouseClicked
        //for key even codes for products table mouse click

        try{
            int row=usersTbl.getSelectedRow();
            String userid=(usersTbl.getModel().getValueAt(row, 2).toString());
            String sql="select * from user where userid=? ";
            pst=con.prepareStatement(sql);
            pst.setString(1, userid);
            rs=pst.executeQuery();
            if(rs.next()){

                userNAME.setText(rs.getString("fullname"));
                userDOB.setDate(rs.getDate("dob"));
                userGENDER.setSelectedItem(rs.getString("gender"));
                userPHONE.setText(rs.getString("phone"));
                userPOSITION.setSelectedItem(rs.getString("position"));
                tableID.setText(rs.getString("userid"));
                uidHide.setVisible(Boolean.TRUE);
                saveUser.setText("Update");
            }
        }catch(NumberFormatException | SQLException ex){
            JOptionPane.showMessageDialog(null, ex);
        }

    }//GEN-LAST:event_usersTblMouseClicked

    private void usersTblMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_usersTblMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_usersTblMouseReleased

    private void warningPanelMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_warningPanelMouseEntered
        
    }//GEN-LAST:event_warningPanelMouseEntered

    private void warningPanelMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_warningPanelMouseExited
        // TODO add your handling code here:
    }//GEN-LAST:event_warningPanelMouseExited

    private void fullnameKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_fullnameKeyTyped
        char name= evt.getKeyChar();
        char dot=evt.getKeyChar();
        if((!Character.isAlphabetic(name))){
            evt.consume();
        }
    }//GEN-LAST:event_fullnameKeyTyped

    private void contactKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_contactKeyTyped

    }//GEN-LAST:event_contactKeyTyped

    private void jButton12ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton12ActionPerformed

        if("".equals(fullname.getText())||"".equals(contact.getText())||"".equals(total.getText())|| "".equals(note.getText())){
            JOptionPane.showMessageDialog(null, "Fields cannot be empty");

        }else{
            if (JOptionPane.showConfirmDialog(null,
                "Do you want to save?", "Really Saving?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){

            addSupplier();

        }
        }
    }//GEN-LAST:event_jButton12ActionPerformed

    private void supSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_supSearchKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_supSearchKeyReleased

    private void supSearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_supSearchKeyTyped
        // TODO add your handling code here:
    }//GEN-LAST:event_supSearchKeyTyped

    private void jButton11MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton11MouseClicked

    }//GEN-LAST:event_jButton11MouseClicked

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        if(suppliers_TBL.getSelectionModel().isSelectionEmpty()==true){
            JOptionPane.showMessageDialog(null, "No supplier selected");
        }else{

            if (JOptionPane.showConfirmDialog(null,
                "Do you want to save?", "Really Saving?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
            deleteSupplier();

        }
        }
    }//GEN-LAST:event_jButton11ActionPerformed

    private void suppliers_TBLMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_suppliers_TBLMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_suppliers_TBLMouseMoved

    private void suppliers_TBLMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_suppliers_TBLMouseClicked
        getsupplier();
    }//GEN-LAST:event_suppliers_TBLMouseClicked

    private void suppliers_TBLMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_suppliers_TBLMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_suppliers_TBLMouseReleased

    private void suppNameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_suppNameKeyPressed
        suppKeyPressed(evt);
    }//GEN-LAST:event_suppNameKeyPressed

    private void totalAmtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_totalAmtKeyTyped
        char c= evt.getKeyChar();
        if(Character.isLetter(c) && !evt.isAltDown()){
            evt.consume();
        }
    }//GEN-LAST:event_totalAmtKeyTyped

    private void saveSuppActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveSuppActionPerformed

        if("".equals(suppName.getText())||"".equals(supContact.getText())||
            "".equals(supContact.getText())|| "".equals(supContact.getText())){
            JOptionPane.showMessageDialog(null, "Fields cannot be empty");

        }else{
            if (JOptionPane.showConfirmDialog(null,
                "Do you want to save?", "Really Saving?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){

            addSupplier();
            totalSuppliers();

        }
        }
    }//GEN-LAST:event_saveSuppActionPerformed

    private void cotPersonKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_cotPersonKeyTyped
        char c= evt.getKeyChar();
        if(Character.isDigit(c)){
            evt.consume();
        }
    }//GEN-LAST:event_cotPersonKeyTyped

    private void supContactKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_supContactKeyTyped
        char c= evt.getKeyChar();
        if(!Character.isDigit(c)){
            evt.consume();
        }
    }//GEN-LAST:event_supContactKeyTyped

    private void suppNotesKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_suppNotesKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            if("".equals(suppName.getText())||"".equals(supContact.getText())||
                "".equals(totalAmt.getText())||  "".equals(suppNotes.getText())){
                JOptionPane.showMessageDialog(null, "Fields cannot be empty");

            }else{
                if (JOptionPane.showConfirmDialog(null,
                    "Do you want to save?", "Really Saving?",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){

                addSupplier();
                totalSuppliers();
            }
        }
        }
    }//GEN-LAST:event_suppNotesKeyPressed

    private void jPanel8KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jPanel8KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel8KeyPressed

    private void custTblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_custTblMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_custTblMouseMoved

    private void custTblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_custTblMouseClicked

        getCustomer();
    }//GEN-LAST:event_custTblMouseClicked

    private void custTblMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_custTblMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_custTblMouseReleased

    private void custSearchActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_custSearchActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_custSearchActionPerformed

    private void custSearchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_custSearchKeyReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_custSearchKeyReleased

    private void custSearchKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_custSearchKeyTyped
        //Searching from TBL
        DefaultTableModel table=(DefaultTableModel)custTbl.getModel();
        String find= custSearch.getText();
        TableRowSorter<DefaultTableModel> tr=new TableRowSorter<>(table);
        custTbl.setRowSorter(tr);
        tr.setRowFilter(RowFilter.regexFilter(find));
    }//GEN-LAST:event_custSearchKeyTyped

    private void removeCUSTActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_removeCUSTActionPerformed

        if(custTbl.getRowCount()<1){
            JOptionPane.showMessageDialog(null, "No row to delete");
        }else if(custTbl.getSelectionModel().isSelectionEmpty()==true){
            JOptionPane.showMessageDialog(null, "Select customer to remove");
        }else{
            if(JOptionPane.showConfirmDialog(null,
                "Do you continue?", "Really saving?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){

            int row=custTbl.getSelectedRow();
            String tableCLICK=(custTbl.getModel().getValueAt(row, 2).toString());
            try{
                String query="delete from customer where contact=?";
                pst=con.prepareStatement(query);
                pst.setString(1, tableCLICK);
                pst.execute();
                JOptionPane.showMessageDialog(null, "User removed");
                customers();
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
        }
    }//GEN-LAST:event_removeCUSTActionPerformed

    private void custnameKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_custnameKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            addSupplierKeyEvt();
        }
    }//GEN-LAST:event_custnameKeyPressed

    private void custContactKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_custContactKeyTyped
        char num=evt.getKeyChar();
        if(!Character.isDigit(num)){
            evt.consume();
        }
    }//GEN-LAST:event_custContactKeyTyped

    private void custNoteKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_custNoteKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            addSupplierKeyEvt();
        }
    }//GEN-LAST:event_custNoteKeyPressed

    private void custAmtKeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_custAmtKeyPressed
        if(evt.getKeyCode()==KeyEvent.VK_ENTER){
            addSupplierKeyEvt();
        }
    }//GEN-LAST:event_custAmtKeyPressed

    private void custAmtKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_custAmtKeyTyped
        char c= evt.getKeyChar();
        if(Character.isLetter(c) && !evt.isAltDown()){
            evt.consume();
        }
    }//GEN-LAST:event_custAmtKeyTyped

    private void saveCustActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_saveCustActionPerformed
        addSupplierKeyEvt();
    }//GEN-LAST:event_saveCustActionPerformed

    private void jLabel77MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel77MouseClicked
        custname.setText("");
        custAddress.setText("");
        custContact.setText("");
        custProduct.setText("");
        custAmt.setText("");
        custNote.setText("");
        saveCust.setText("Save");
    }//GEN-LAST:event_jLabel77MouseClicked

    private void jPanel22KeyPressed(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_jPanel22KeyPressed
        // TODO add your handling code here:
    }//GEN-LAST:event_jPanel22KeyPressed

    private void sumaryComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_sumaryComboActionPerformed
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
        String current_date=String.valueOf(s.format(d));
        
        switch (sumaryCombo.getSelectedIndex()) {
            case 1:
                try{
                    String query="select * from products";
                    pst=con.prepareStatement(query);
                    rs=pst.executeQuery();
                    if(rs.next()){
                        productList();
                    }else{
                        JOptionPane.showMessageDialog(null, "No data to show");
                    }
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
               
                break;
            case 2:
                
                try{
                    String query="select * from products where expiry_date=?";
                    pst=con.prepareStatement(query);
                    pst.setString(1, current_date);
                    rs=pst.executeQuery();
                    if(rs.next()){
                        expiredProducts();
                    }else{
                        JOptionPane.showMessageDialog(null, "No data to show");
                    }
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
                break;
            case 3:
                try{
                    String query="select * from products where min_level=qty_left";
                    pst=con.prepareStatement(query);
                    rs=pst.executeQuery();
                    if(rs.next()){
                        minStockLevel();
                    }else{
                      JOptionPane.showMessageDialog(null, "No data to show");  
                    }
                }catch (Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
                break;
            default:
                JOptionPane.showMessageDialog(null, "Invalid selection");
                break;
        }
    }//GEN-LAST:event_sumaryComboActionPerformed
    
    private void filterKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_filterKeyReleased
        //Searching from TBL
        DefaultTableModel table=(DefaultTableModel)reportTbl.getModel();
        String find= filter.getText().toLowerCase();
        TableRowSorter<DefaultTableModel> tr=new TableRowSorter<>(table);
        reportTbl.setRowSorter(tr);
        tr.setRowFilter(RowFilter.regexFilter(find));
    }//GEN-LAST:event_filterKeyReleased

    private void filterKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_filterKeyTyped

    }//GEN-LAST:event_filterKeyTyped

    private void tranDateMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tranDateMouseClicked

    }//GEN-LAST:event_tranDateMouseClicked

    private void tranDateMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tranDateMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_tranDateMouseReleased

    private void searchBtnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_searchBtnActionPerformed
        String Tran_date=((JTextField)tranDate.getDateEditor().getUiComponent()).getText();
        if("".equals(Tran_date)){
            JOptionPane.showMessageDialog(null, "select date");
        }else{
            try{
                DecimalFormat dec= new DecimalFormat("0.00");
                String query="select count(transaction_id) from sales where date=?";
                pst=con.prepareStatement(query);
                pst.setString(1, Tran_date);
                rs=pst.executeQuery();
                if(rs.next()){
                    String count=rs.getString("count(transaction_id)");
                    int counter=Integer.parseInt(count);

                    if(counter<=0){
                        JOptionPane.showMessageDialog(null, "No record for the selected date");
                    }else{
                        //setting table model to total number of transactions
                        DefaultTableModel dtm = (DefaultTableModel) reportTbl.getModel();
                        int rowcount=counter;
                        dtm.setRowCount(rowcount);
                        reportTbl.setModel(dtm);

                        //setting data into the table
                        int i=0;
                        String cashier="Cashier ";
                        try{
                            String query2="select * from sales where date=?";
                            pst=con.prepareStatement(query2);
                            pst.setString(1, Tran_date);
                            rs=pst.executeQuery();
                            while(rs.next()){
                              
                                String tran_amt=rs.getString("amount");
                                String tran_bal=rs.getString("balance");
                                String tran_prf=rs.getString("profit");
            
                                double tranAmt,tranBal, tranPrf ;

                                if(tran_amt.contains(".")){
                                    tranAmt=Double.valueOf(tran_amt+"000");
                                }else{
                                    tranAmt=Double.valueOf(tran_amt+".000");
                                }
                                
                                if(tran_bal.contains(".")){
                                    tranBal=Double.valueOf(tran_bal+"000");
                                }else{
                                    tranBal=Double.valueOf(tran_bal+".000");
                                }
                                
                                if(tran_prf.contains(".")){
                                    tranPrf=Double.valueOf(tran_prf+"000");
                                }else{
                                    tranPrf=Double.valueOf(tran_prf+".000");
                                }
                                reportTbl.setValueAt(rs.getString("invoice_number"), i, 0);
                                reportTbl.setValueAt(String.valueOf(dec.format(tranAmt)), i, 1);
                                reportTbl.setValueAt(String.valueOf(dec.format(tranBal)), i, 2);
                                reportTbl.setValueAt(String.valueOf(dec.format(tranPrf)), i, 3);
                                reportTbl.setValueAt(rs.getString("date"), i, 4);
                                reportTbl.setValueAt(rs.getString("cashier"), i, 5);

                                i++;
                            }

                            //total profit for the selected date
                            try{
                                String querySum="select sum(profit) from sales where date=?";
                                pst=con.prepareStatement(querySum);
                                pst.setString(1, Tran_date);
                                rs=pst.executeQuery();
                                if(rs.next()){
                                    String totalPFT=rs.getString("sum(profit)");
                                    float prf=Float.valueOf(totalPFT);
                                    String prfMain=String.valueOf(prf);
                                    TotProfit.setText(prfMain);
                                }
                            }catch(Exception ex){
                                JOptionPane.showMessageDialog(null, ex);
                            }

                            //total amount for the selected date
                            try{
                                String queryAmt="select sum(amount) from sales where date=?";
                                pst=con.prepareStatement(queryAmt);
                                pst.setString(1, Tran_date);
                                rs=pst.executeQuery();
                                if(rs.next()){
                                    String totAMOUNT=rs.getString("sum(amount)");
                                    double amt=Double.valueOf(totAMOUNT);
                                    if(amt>0){
                                        double amt_today;
                                        if(totAMOUNT.contains(".")){
                                            amt_today=Double.valueOf(totAMOUNT+"000");
                                        }else{
                                            amt_today=Double.valueOf(totAMOUNT+".000");
                                        }
                                        TotAmt.setText("GHS"+String.valueOf(dec.format(amt_today)));
                                    }else{
                                        TotAmt.setText("GHS0.00");
                                    }

                                }
                            }catch(Exception ex){
                                JOptionPane.showMessageDialog(null, ex);
                            }
                        }catch(Exception ex){
                            JOptionPane.showMessageDialog(null, ex);
                        }
                    }
                }
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }//GEN-LAST:event_searchBtnActionPerformed

    private void reportTblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportTblMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_reportTblMouseMoved

    private void reportTblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportTblMouseClicked
        int row=reportTbl.getSelectedRow();
        String tableCLICK=(reportTbl.getModel().getValueAt(row, 0).toString());
        //counting the total sales in sales order
        try{
            String query="select count(order_num) from salesholder where order_num=?";
            pst=con.prepareStatement(query);
            pst.setString(1, tableCLICK);
            rs=pst.executeQuery();
            while(rs.next()){
                String totID=rs.getString("count(order_num)");
                int counter=Integer.parseInt(totID);
                if(counter<0){
                    //
                }else{
                    //getting total rows
                    DefaultTableModel dtm = (DefaultTableModel) reportTracerTbl.getModel();
                    int rowcount=counter;
                    dtm.setRowCount(rowcount); // instead you can use your textfiled value here
                    reportTracerTbl.setModel(dtm);
                }

                //inserting data into the detail table
                int i=0;
                try{
                    String query2="select * from salesholder where order_num=?";
                    pst=con.prepareStatement(query2);
                    pst.setString(1, tableCLICK);
                    rs=pst.executeQuery();
                    while(rs.next()){
                        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                        centerRenderer.setHorizontalAlignment( JLabel.CENTER );
                        reportTracerTbl.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
                        reportTracerTbl.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
                        reportTracerTbl.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
                        reportTracerTbl.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
                        reportTracerTbl.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
                        reportTracerTbl.setDefaultRenderer(String.class, centerRenderer);
                        
                        DecimalFormat dec= new DecimalFormat("0.00");
                        
                        String sellingPx=rs.getString("selling_price");
                        String amnt=rs.getString("amount");
                        String profit=rs.getString("profit");
                        
                        double slPrice,amt, prf;

                        if(sellingPx.contains(".")){
                            slPrice=Double.valueOf(sellingPx+"000");
                        }else{
                            slPrice=Double.valueOf(sellingPx+".000");
                        }

                        if(amnt.contains(".")){
                            amt=Double.valueOf(amnt+"000");
                        }else{
                            amt=Double.valueOf(amnt+".000");
                        }

                        if(profit.contains(".")){
                            prf=Double.valueOf(profit+"000");
                        }else{
                            prf=Double.valueOf(profit+".000");
                        }
                        
                        
                        reportTracerTbl.setValueAt(rs.getString("productname"), i, 0);
                        reportTracerTbl.setValueAt(String.valueOf(dec.format(slPrice)), i, 1);
                        reportTracerTbl.setValueAt(rs.getString("quantity"), i, 2);
                        reportTracerTbl.setValueAt(String.valueOf(dec.format(amt)), i, 3);
                        reportTracerTbl.setValueAt(String.valueOf(dec.format(prf)), i, 4);
                        i++;

                        invDate.setText(rs.getString("date"));
                    }
                    invoiceNum.setText(tableCLICK );
                    lblInvoive.setVisible(Boolean.TRUE);
                    accountPer_Tran();
                    
                    jLabel75.setVisible(true);
                    lblInvoive.setVisible(true);
                    
                    totProfitLbl.setVisible(true);
                    totAmtLbl.setVisible(true);
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }

            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }//GEN-LAST:event_reportTblMouseClicked

    private void reportTblMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportTblMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_reportTblMouseReleased

    private void TotAmtMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TotAmtMouseMoved
        TotAmt.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_TotAmtMouseMoved

    private void TotAmtMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TotAmtMouseEntered
        amtDescri.setText("Total amount received for this transaction");
        amtDescri.setForeground(Color.darkGray);
        amtDescri.setVisible(Boolean.TRUE);
    }//GEN-LAST:event_TotAmtMouseEntered

    private void TotAmtMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TotAmtMouseExited
        amtDescri.setVisible(Boolean.FALSE);
    }//GEN-LAST:event_TotAmtMouseExited

    private void TotProfitMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TotProfitMouseMoved
        TotProfit.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_TotProfitMouseMoved

    private void TotProfitMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TotProfitMouseEntered
        amtDescri.setText("Total Profit made from this transaction");
        amtDescri.setForeground(Color.darkGray);
        amtDescri.setVisible(Boolean.TRUE);
    }//GEN-LAST:event_TotProfitMouseEntered

    private void TotProfitMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TotProfitMouseExited
        amtDescri.setVisible(Boolean.FALSE);
    }//GEN-LAST:event_TotProfitMouseExited

    private void reportTracerTblMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportTracerTblMouseMoved
        // TODO add your handling code here:
    }//GEN-LAST:event_reportTracerTblMouseMoved

    private void reportTracerTblMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportTracerTblMouseClicked
        // TODO add your handling code here:
    }//GEN-LAST:event_reportTracerTblMouseClicked

    private void reportTracerTblMouseReleased(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_reportTracerTblMouseReleased
        // TODO add your handling code here:
    }//GEN-LAST:event_reportTracerTblMouseReleased

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        invoceSave();
    }//GEN-LAST:event_jButton6ActionPerformed

    private void prod_filterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_prod_filterActionPerformed
        try{
            String searchPro=prod_filter.getSelectedItem().toString();
            String sql="select * from products where productname=? ";
            pst=con.prepareStatement(sql);
            pst.setString(1, searchPro);
            rs=pst.executeQuery();
            if(rs.next()){
                
                prodname.setText(rs.getString("productname"));
                description.setText(rs.getString("description"));
                //expiry date
               
                try{
                    String expiryDate =rs.getString("expiry_date");
                    java.util.Date mydate = new SimpleDateFormat("yyyy-MM-dd").parse(expiryDate);
                    expDate.setDate(mydate);
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
                
                sellPx.setText(rs.getString("selling_price"));
                costPx.setText(rs.getString("original_price"));
                proQty.setValue(Integer.parseInt(rs.getString("qty_purchased")));
                minQty.setValue(Integer.parseInt(rs.getString("min_level")));
                prodcat_combo.setSelectedItem(rs.getString("category"));
                updateCode.setText(rs.getString("product_code"));
                proSave.setText("Update");
                prod_filter.setSelectedIndex(0);
            }
        }catch(NumberFormatException | SQLException ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }//GEN-LAST:event_prod_filterActionPerformed

    private void printComboActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_printComboActionPerformed
        MonthlyReport month= new MonthlyReport();
        switch (printCombo.getSelectedIndex()) {
            case 0:
            day.setVisible(Boolean.TRUE);
            break;
            case 1:
            month.setVisible(Boolean.TRUE);
            break;
            case 2:
            month.setVisible(Boolean.TRUE);
            break;
            case 3:
            month.setVisible(Boolean.TRUE);
            break;
            case 4:
            month.setVisible(Boolean.TRUE);
            break;
            default:
            JOptionPane.showMessageDialog(null, "Invalid selection");
            break;
        }
    }//GEN-LAST:event_printComboActionPerformed

    private void jLabel55MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jLabel55MouseClicked
        viewExpiered();
    }//GEN-LAST:event_jLabel55MouseClicked

    private void exp_redMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_exp_redMouseClicked
        viewExpiered();
    }//GEN-LAST:event_exp_redMouseClicked

    private void stockMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_stockMouseExited
        stock.setForeground(Color.white);
        proNotify.setVisible(false);
    }//GEN-LAST:event_stockMouseExited

    private void stockMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_stockMouseEntered
        stock.setForeground(Color.lightGray);
        proNotify.setVisible(true);
    }//GEN-LAST:event_stockMouseEntered

    private void stockMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_stockMouseClicked
        cardpanel.removeAll();
        cardpanel.repaint();
        cardpanel.revalidate();
        cardpanel.add(products);
    }//GEN-LAST:event_stockMouseClicked

    private void notifyMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_notifyMouseExited
        notify.setForeground(Color.white);
        notifySmall.setVisible(Boolean.FALSE);
    }//GEN-LAST:event_notifyMouseExited

    private void notifyMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_notifyMouseEntered
        notify.setForeground(Color.lightGray);
        notifySmall.setVisible(Boolean.TRUE);
    }//GEN-LAST:event_notifyMouseEntered

    private void notifyMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_notifyMouseClicked
        notifySmall.setVisible(Boolean.TRUE);
    }//GEN-LAST:event_notifyMouseClicked

    private void dash_FilterMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dash_FilterMouseExited
        dash_Filter.setForeground(Color.white);
        CC.setVisible(false);
    }//GEN-LAST:event_dash_FilterMouseExited

    private void dash_FilterMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dash_FilterMouseEntered
        dash_Filter.setForeground(Color.lightGray);
        CC.setVisible(true);
    }//GEN-LAST:event_dash_FilterMouseEntered

    private void dash_FilterMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_dash_FilterMouseClicked

        rpt.setVisible(Boolean.TRUE);
        //JOptionPane.showMessageDialog(null, "period report jframe");
    }//GEN-LAST:event_dash_FilterMouseClicked

    private void monthlyRptMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_monthlyRptMouseExited
        monthlyRpt.setForeground(Color.white);
        viewMonth.setVisible(false);
    }//GEN-LAST:event_monthlyRptMouseExited

    private void monthlyRptMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_monthlyRptMouseEntered
        monthlyRpt.setForeground(Color.lightGray);
        viewMonth.setVisible(true);
    }//GEN-LAST:event_monthlyRptMouseEntered

    private void monthlyRptMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_monthlyRptMouseClicked
        MonthlyReport month= new MonthlyReport();
        month.setVisible(Boolean.TRUE);
    }//GEN-LAST:event_monthlyRptMouseClicked

    private void monthlyRptMouseMoved(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_monthlyRptMouseMoved
        monthlyRpt.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }//GEN-LAST:event_monthlyRptMouseMoved

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        suppName.setText("");
        supAddress.setText("");
        supContact.setText("");
        cotPerson.setText("");
        totalAmt.setText("");
        suppNotes.setText("");
        saveSupp.setText("Save");
    }//GEN-LAST:event_jButton7ActionPerformed

   private void viewExpiered(){
        try{
            String query="select count(product_code) from products where expiry_date=arrival_date";
            pst=con.prepareStatement(query);
            rs=pst.executeQuery();
            if(rs.next()){
                String totalid=rs.getString("count(product_code)");
               int TOT=Integer.parseInt(totalid);
                if(TOT<=0){
                     JOptionPane.showMessageDialog(null, "No expired product");
                }else{
                    try{
                        JOptionPane.showMessageDialog(null, "Print Report");
                    }catch(Exception ex){
                     JOptionPane.showMessageDialog(null, ex);
                   }
                }
            }
        }catch(Exception Ex){
           
            JOptionPane.showMessageDialog(null, Ex);
        }
    }
   

 //counting customers
    private void totalCust(){
       
            //checking double entry for productcode
       try{
            String check="select count(customer_id) from customer";
            pst=con.prepareStatement(check);
            rs=pst.executeQuery();
            if(rs.next()){
                String TOTAL=rs.getString("count(customer_id)");
                totalCust.setText("Total Number of Customers: "+TOTAL);
            }
        }catch(Exception ex){
        
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    

//Selecting customers
    private void customers(){
        
        //checking the number of items in the databse for tbl manipulation
        try{
            String sql="select count(customer_id) from customer";
            pst=con.prepareStatement(sql);
            rs=pst.executeQuery();
            if(rs.next()){
                String counter=rs.getString("count(customer_id)");
                int total=Integer.parseInt(counter);

                //increasing rowCount in the of the table model
                 DefaultTableModel dtm = (DefaultTableModel) custTbl.getModel();
                int rowcount=total;
                dtm.setRowCount(rowcount); // instead you can use your textfiled value here
                custTbl.setModel(dtm);

                int i=0;
                try{
                    String query="select * from customer";
                    pst=con.prepareStatement(query);
                    rs=pst.executeQuery();
                    while(rs.next()){
                        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                        centerRenderer.setHorizontalAlignment( JLabel.CENTER );
                        custTbl.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
                        custTbl.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
                        custTbl.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
                        custTbl.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
                        custTbl.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
                        custTbl.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
                        custTbl.getColumnModel().getColumn(6).setCellRenderer(centerRenderer);
                        custTbl.setDefaultRenderer(String.class, centerRenderer);

                        custTbl.setValueAt(rs.getString("customer_name"), i, 0);
                        custTbl.setValueAt(rs.getString("address"), i, 1);
                        custTbl.setValueAt(rs.getString("contact"), i, 2);
                        custTbl.setValueAt(rs.getString("prod_name"), i, 3);
                        custTbl.setValueAt(rs.getString("total"), i, 4);
                        custTbl.setValueAt(rs.getString("note"), i, 5);
                        custTbl.setValueAt(rs.getString("expected_date"), i, 6);
                        
                        i++;
                    }
                    
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }        
            }

        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    
    }
    public static void main(String args[]) {
       
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
     

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel CC;
    private javax.swing.JTextField CODE;
    private javax.swing.JLabel TotAmt;
    private javax.swing.JLabel TotProfit;
    private javax.swing.JButton addProdButton;
    private javax.swing.JTextField address;
    private javax.swing.JLabel amtDescri;
    public static javax.swing.JPanel bus_data;
    public static javax.swing.JTextField businessAddress;
    public static javax.swing.JTextField businessLocation;
    public static javax.swing.JTextField businessMail;
    public static javax.swing.JTextField businessPhone;
    public static javax.swing.JTextField businessname;
    private javax.swing.JButton buzData;
    private javax.swing.JPanel cardpanel;
    private javax.swing.JTextField cartName;
    private javax.swing.JPanel cashPanel;
    private javax.swing.JTextField cashPd;
    private javax.swing.JButton catBtn;
    private javax.swing.JComboBox<String> categories;
    public static javax.swing.JLabel compname;
    private javax.swing.JTextField contPerson;
    private javax.swing.JTextField contact;
    private javax.swing.JTextField costPx;
    private javax.swing.JTextField cotPerson;
    private javax.swing.JTextField custAddress;
    private javax.swing.JTextField custAmt;
    private javax.swing.JTextField custContact;
    public static javax.swing.JLabel custLabel;
    private javax.swing.JTextField custName;
    private javax.swing.JTextArea custNote;
    private javax.swing.JTextField custPhone;
    private javax.swing.JTextField custProduct;
    private javax.swing.JTextField custSearch;
    private javax.swing.JTable custTbl;
    private javax.swing.JTextField custname;
    private javax.swing.JPanel customers;
    private javax.swing.JLabel dash_Filter;
    public static javax.swing.JLabel dash_Label;
    private javax.swing.JPanel dashboard;
    private javax.swing.JTextField date;
    private javax.swing.JLabel date_Time;
    private javax.swing.JButton delUser;
    private javax.swing.JButton delete;
    private javax.swing.JTextArea description;
    private javax.swing.JTextField empsearch;
    private javax.swing.JLabel exp;
    private com.toedter.calendar.JDateChooser expDate;
    private javax.swing.JLabel exp_red;
    private javax.swing.JLabel expierd_notify;
    private javax.swing.JTextField filter;
    private javax.swing.JPanel frameBg;
    private javax.swing.JTextField fullname;
    private javax.swing.JPanel home;
    public static javax.swing.JLabel home_lbl;
    private javax.swing.JLabel invDate;
    private javax.swing.JLabel invoiceNum;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton12;
    private javax.swing.JButton jButton14;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JDesktopPane jDesktopPane2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JLabel jLabel27;
    private javax.swing.JLabel jLabel28;
    private javax.swing.JLabel jLabel29;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel30;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel40;
    private javax.swing.JLabel jLabel41;
    private javax.swing.JLabel jLabel42;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JLabel jLabel49;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel50;
    private javax.swing.JLabel jLabel51;
    private javax.swing.JLabel jLabel52;
    private javax.swing.JLabel jLabel53;
    private javax.swing.JLabel jLabel54;
    private javax.swing.JLabel jLabel55;
    private javax.swing.JLabel jLabel57;
    private javax.swing.JLabel jLabel58;
    private javax.swing.JLabel jLabel59;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel60;
    private javax.swing.JLabel jLabel61;
    private javax.swing.JLabel jLabel62;
    private javax.swing.JLabel jLabel63;
    private javax.swing.JLabel jLabel64;
    private javax.swing.JLabel jLabel65;
    private javax.swing.JLabel jLabel66;
    private javax.swing.JLabel jLabel67;
    private javax.swing.JLabel jLabel68;
    private javax.swing.JLabel jLabel69;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel70;
    private javax.swing.JLabel jLabel71;
    private javax.swing.JLabel jLabel72;
    private javax.swing.JLabel jLabel73;
    private javax.swing.JLabel jLabel74;
    private javax.swing.JLabel jLabel75;
    private javax.swing.JLabel jLabel76;
    private javax.swing.JLabel jLabel77;
    private javax.swing.JLabel jLabel78;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel19;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JPanel jPanel21;
    private javax.swing.JPanel jPanel22;
    private javax.swing.JPanel jPanel23;
    private javax.swing.JPanel jPanel24;
    private javax.swing.JPanel jPanel25;
    private javax.swing.JPanel jPanel26;
    private javax.swing.JPanel jPanel27;
    private javax.swing.JPanel jPanel28;
    private javax.swing.JPanel jPanel29;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel30;
    private javax.swing.JPanel jPanel35;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane10;
    private javax.swing.JScrollPane jScrollPane12;
    private javax.swing.JScrollPane jScrollPane13;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JScrollPane jScrollPane6;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JScrollPane jScrollPane8;
    private javax.swing.JScrollPane jScrollPane9;
    private javax.swing.JLabel lblInvoive;
    private javax.swing.JButton loginBtn;
    private javax.swing.JLabel logout_Label;
    private javax.swing.JLabel lowstock;
    private javax.swing.JLabel lowstock1;
    private javax.swing.JSpinner minQty;
    private javax.swing.JLabel monthlyRpt;
    private javax.swing.JTextField newProductCode;
    private javax.swing.JTextArea note;
    private javax.swing.JLabel notify;
    private javax.swing.JPanel notifyPanel;
    private javax.swing.JPanel notifySmall;
    private javax.swing.JButton okBtn;
    private javax.swing.JTextField path;
    private com.toedter.calendar.JDateChooser payDate;
    private javax.swing.JLabel photo;
    private javax.swing.JComboBox<String> printCombo;
    private javax.swing.JLabel proNotify;
    private javax.swing.JSpinner proQty;
    private javax.swing.JButton proSave;
    private javax.swing.JPanel prodCategory;
    private javax.swing.JLabel prod_Label;
    private javax.swing.JComboBox<String> prod_filter;
    private javax.swing.JComboBox<String> prodcat_combo;
    private javax.swing.JTextField prodname;
    public static javax.swing.JLabel product_Label;
    private javax.swing.JTable product_Tbl;
    private javax.swing.JPanel products;
    private javax.swing.JSpinner qtySpinner;
    private javax.swing.JButton removeCUST;
    private javax.swing.JTable reportTbl;
    private javax.swing.JTable reportTracerTbl;
    private javax.swing.JComboBox<String> salesCombo;
    private javax.swing.JPanel salesReport;
    private javax.swing.JTable salesTbl;
    public static javax.swing.JLabel sales_rtp;
    private javax.swing.JButton save;
    private javax.swing.JButton saveComp;
    private javax.swing.JButton saveCust;
    private javax.swing.JButton saveSupp;
    private javax.swing.JButton saveUser;
    private javax.swing.JTextField search;
    private javax.swing.JButton searchBtn;
    private javax.swing.JTextField sellPx;
    private javax.swing.JLabel sell_Label;
    private javax.swing.JPanel sell_product;
    private javax.swing.JPanel setting_card;
    public static javax.swing.JPanel settings;
    public static javax.swing.JLabel settings_Label;
    public static javax.swing.JLabel showUser;
    private javax.swing.JPanel sidebar;
    private javax.swing.JLabel stock;
    private javax.swing.JLabel stock_notify;
    private javax.swing.JComboBox<String> sumaryCombo;
    private javax.swing.JTextField supAddress;
    private javax.swing.JTextField supContact;
    private javax.swing.JTextField supPhone;
    private javax.swing.JTextField supSearch;
    public static javax.swing.JLabel sup_Label;
    private javax.swing.JTextField supp;
    private javax.swing.JTextField suppName;
    private javax.swing.JTextField suppNotes;
    private javax.swing.JPanel suppliers;
    private javax.swing.JTable suppliers_TBL;
    private javax.swing.JLabel tableID;
    private javax.swing.JLabel time;
    public static javax.swing.JPanel topnav;
    private javax.swing.JLabel totAmtLbl;
    private javax.swing.JLabel totProfitLbl;
    private javax.swing.JTextField totSup;
    private javax.swing.JTextField total;
    private javax.swing.JTextField totalAmt;
    private javax.swing.JTextField totalCust;
    private javax.swing.JTextField totalProdCost;
    private javax.swing.JLabel totalProduct;
    private javax.swing.JLabel totalProduct1;
    private javax.swing.JLabel totalpro_notify;
    private com.toedter.calendar.JDateChooser tranDate;
    private javax.swing.JTextField tranID;
    private javax.swing.JPanel uidHide;
    private javax.swing.JTextField updateCode;
    private com.toedter.calendar.JDateChooser userDOB;
    private javax.swing.JComboBox<String> userGENDER;
    private javax.swing.JTextField userID;
    private javax.swing.JTextField userNAME;
    private javax.swing.JTextField userPHONE;
    private javax.swing.JComboBox<String> userPOSITION;
    public static javax.swing.JLabel user_id;
    private javax.swing.JLabel userac_Lbl;
    private javax.swing.JPanel users;
    private javax.swing.JTable usersTbl;
    public static javax.swing.JLabel users_Label;
    private javax.swing.JTextField usp;
    private javax.swing.JLabel viewMonth;
    private javax.swing.JPanel warningPanel;
    public static javax.swing.JLabel welcomeUser1;
    // End of variables declaration//GEN-END:variables
    
  
    
    
    DecimalFormat df = new DecimalFormat("#.##");
    //setting page font
    
    public static Font headerFont=new Font(Font.FontFamily.TIMES_ROMAN,12.0f,Font.BOLD,BaseColor.BLACK);
    public static Font bodyFont=new Font(Font.FontFamily.TIMES_ROMAN,12.0f, Font.NORMAL,BaseColor.BLACK);
    public static Font footerFont=new Font(Font.FontFamily.COURIER,8.0f, Font.ITALIC,BaseColor.GRAY);
    //for the report header and footer
    //for the report header and footer
    //public static String sinaiPdfHading="ESSUMAN VENTURES \r\n BEREKUM MUNICIPAL \r\n BONO REGION \r\n GHANA";
    
    
    //creating default folders
    public static File desktop = new File(System.getProperty("user.home"), "Desktop\\POS\\Main Report");// for non-one drive users
    public static File deskOneDrive = new File(System.getProperty("user.home"), "OneDrive\\Desktop\\POS\\Main Report");// for one drive usr 
   
    
    DailyReport day= new DailyReport();
    ReportFilter rpt= new ReportFilter();
    
    // for updating company details
    private void compSettings(){
    
        if("".equals(businessname.getText())||
               "".equals(businessAddress.getText())||
               "".equals(businessPhone.getText())||
               "".equals(businessLocation.getText())){
                JOptionPane.showMessageDialog(null, "Fill all fields");
            }else{
                if (JOptionPane.showConfirmDialog(null,
                "Do you want to save?", "Really Updating?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                    String compID="1";
                    try{
                        String query="update settings set company_name=?, company_address=?, company_phone=? ,email=? where id=?";
                        pst=con.prepareStatement(query);
                        pst.setString(1, businessname.getText());
                        pst.setString(2, businessAddress.getText());
                        pst.setString(3, businessPhone.getText());
                        pst.setString(4, businessLocation.getText());
                        pst.setString(4, businessLocation.getText());
                        pst.setString(5, compID);
                        pst.execute();
                        
                        JOptionPane.showMessageDialog(null, "Changes saved");
                        compname.setText(businessname.getText());
                        
                    }catch(Exception Ex){

                        JOptionPane.showMessageDialog(null, Ex);
                    }

             }
        }
    }




//for saving new product details
    private void product_checks(){
        try{
            String query="select * from category";
            pst=con.prepareStatement(query);
            rs=pst.executeQuery();
            if(rs.next()){
                
            }else{
               JOptionPane.showMessageDialog(null, "No product category set"); 
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    //validating add product form
    private void validateNewProd(){
        String expiry_date=((JTextField)expDate.getDateEditor().getUiComponent()).getText();
        
        String prod_name=prodname.getText();
        String describe=description.getText();
        
        try{
            if("".equals(prodname.getText()) || "".equals(description.getText()) || "".equals(costPx.getText()) 
                || "".equals(sellPx.getText()) || "".equals(prodname.getText()) || "".equals(prodname.getText())){
                JOptionPane.showMessageDialog(null, "Fields cannot be blank"); 
            }else if("".equals(expiry_date)){
                JOptionPane.showMessageDialog(null, "Set expiry date"); 
            }
            else{
                double cost_price=Double.valueOf(costPx.getText());
                double sell_price=Double.valueOf(sellPx.getText());
                
                int quantity=Integer.parseInt(String.valueOf(proQty.getValue()));
                int minQuantity=Integer.parseInt(String.valueOf(minQty.getValue()));
                
                
                if(cost_price<=0){
                    JOptionPane.showMessageDialog(null, "Invalid Original price"); 
                }else if(sell_price<=0){
                    JOptionPane.showMessageDialog(null, "Invalid Product Price"); 
                }if(quantity<=0){
                    JOptionPane.showMessageDialog(null, "Invalid product quantity"); 
                }else if(minQuantity<=0){
                    JOptionPane.showMessageDialog(null, "Set minimum stock above 0"); 
                }else if(minQuantity>=quantity){
                    JOptionPane.showMessageDialog(null, "Check minimum quantity"); 
                }else if(cost_price>=sell_price){
                    JOptionPane.showMessageDialog(null, "Invalid product price"); 
                }else{ 
                    if(JOptionPane.showConfirmDialog(null, "Do you want to save?", "Really Saving?",
                            JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                        if("Save".equalsIgnoreCase(proSave.getText())){
                            try{
                                String querySql="select * from products where productname=?";
                                pst=con.prepareStatement(querySql);
                                pst.setString(1, prodname.getText()+", "+description.getText());
                                rs=pst.executeQuery();
                                if(rs.next()){
                                    JOptionPane.showMessageDialog(null, "Product already exist"); 
                                }else{
                                    addNewProduct();
                                }
                            }catch(Exception ex){
                                JOptionPane.showMessageDialog(null, ex);
                            }
                        }else{
                            addNewProduct();
                        }
                    }
                }
            }
        }catch (Exception ex){
            JOptionPane.showMessageDialog(null, ex); 
        }
    }
        
       
    
    
    //executing product add
     private void addNewProduct(){
        
        try{
            DecimalFormat decformat= new DecimalFormat("0.00");
            
            double cpx, spx;
            
            if(costPx.getText().contains(".")){
                cpx=Double.valueOf(costPx.getText()+"000");
            }else{
                cpx=Double.valueOf(costPx.getText()+".000");
            }
            
            if(sellPx.getText().contains(".")){
                spx=Double.valueOf(sellPx.getText()+"000");
            }else{
                spx=Double.valueOf(sellPx.getText()+".000");
            }
            
            
            String costprice=String.valueOf(decformat.format(cpx));
            String sellprice=String.valueOf(decformat.format(spx));
            
            double pf=spx-cpx;
            String prf=String.valueOf(pf);
            double ppf=Double.valueOf(prf);
            String profit=String.valueOf(decformat.format(ppf));
                    
                    
            //inserting
            if("Save".equals(proSave.getText())){
                String query="insert into products "
                    + "(product_code, productname, category,"
                    + "original_price, selling_price, profit, qty_purchased, "
                    + "arrival_date, expiry_date, supplier, min_level,"
                    + "qty_left, description)"
                    + " values(?,?,?,?,?,?,?,?,?,?,?,?,?) ";
                pst=con.prepareStatement(query);
                pst.setString(1, newProductCode.getText());
                pst.setString(2, prodname.getText()+", "+description.getText());
                pst.setString(3, prodcat_combo.getSelectedItem().toString());
                pst.setString(4, costprice);
                pst.setString(5, sellprice);
                pst.setString(6, profit);
                pst.setString(7, String.valueOf(proQty.getValue()));
                pst.setString(8, (date.getText()));
                pst.setString(9, ((JTextField)expDate.getDateEditor().getUiComponent()).getText());
                pst.setString(10, supp.getText());
                pst.setString(11, String.valueOf(minQty.getValue()));
                pst.setString(12, String.valueOf(proQty.getValue()));
                pst.setString(13, description.getText());
                pst.execute();

                JOptionPane.showMessageDialog(null,"Product added succefully" );
                clearFields();
                products();
                addToCombo();
            }else{
                //l
                
                //update product details
                String query="update products set productname=?, description=?, expiry_date=?, selling_price=?, "
                        + "original_price=?, qty_left=?, min_level=?, supplier=?, category=? where product_code=?";
                pst=con.prepareStatement(query);
                
                pst.setString(1, prodname.getText());
                pst.setString(2, description.getText());
                pst.setString(3,((JTextField)expDate.getDateEditor().getUiComponent()).getText());
                pst.setString(4, sellprice);
                pst.setString(5, costprice);
                pst.setString(6, String.valueOf(proQty.getValue()));
                pst.setString(7, String.valueOf(minQty.getValue()));
                pst.setString(8, supp.getText());
                pst.setString(9, prodcat_combo.getSelectedItem().toString());
                pst.setString(10, updateCode.getText());
                pst.execute();
                JOptionPane.showMessageDialog(null,"Product data updated" );
                clearFields();
                products();
                proSave.setText("Save");
            }
            
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }//end of add product codes
     
     
      //clearing fields after data entry
    private void clearFields(){
        newProductCode.setText("");
        prodname.setText("");
        description.setText("");
        sellPx.setText("");
        costPx.setText("");
        supp.setText("");
        get_productCode();
    }
    
    
    
    //for key even codes for products table mouse click
    private void productDetails(){
        try{
            int row=product_Tbl.getSelectedRow();
            String tableCLICK=(product_Tbl.getModel().getValueAt(row, 0).toString());
            String sql="select * from products where product_code=? ";
            pst=con.prepareStatement(sql);
            pst.setString(1, tableCLICK);
            rs=pst.executeQuery();
            if(rs.next()){
                
                prodname.setText(rs.getString("productname"));
                description.setText(rs.getString("description"));
                //expiry date
               
                try{
                    String expiryDate =rs.getString("expiry_date");
                    java.util.Date mydate = new SimpleDateFormat("yyyy-MM-dd").parse(expiryDate);
                    expDate.setDate(mydate);
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
                
                sellPx.setText(rs.getString("selling_price"));
                costPx.setText(rs.getString("original_price"));
                proQty.setValue(Integer.parseInt(rs.getString("qty_purchased")));
                minQty.setValue(Integer.parseInt(rs.getString("min_level")));
                prodcat_combo.setSelectedItem(rs.getString("category"));
                updateCode.setText(rs.getString("product_code"));
                proSave.setText("Update");
            }
        }catch(NumberFormatException | SQLException ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    private void products(){
        
        //checking the number of items in the databse for tbl manipulation
        try{
            String sql="select count(product_id) from products";
            pst=con.prepareStatement(sql);
            rs=pst.executeQuery();
            if(rs.next()){
                String counter=rs.getString("count(product_id)");
                int totalID=Integer.parseInt(counter);

                //increasing rowCount in the of the table model
                 DefaultTableModel dtm = (DefaultTableModel) product_Tbl.getModel();
                int rowcount=totalID;
                dtm.setRowCount(rowcount); // instead you can use your textfiled value here
               product_Tbl.setModel(dtm);

                int i=0;
                try{
                    String query="select * from products order by productname ASC";
                    pst=con.prepareStatement(query);
                    rs=pst.executeQuery();
                    while(rs.next()){
                        
                        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                        centerRenderer.setHorizontalAlignment( JLabel.CENTER );
                        product_Tbl.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
                        product_Tbl.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
                        product_Tbl.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
                        product_Tbl.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
                        product_Tbl.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
                        product_Tbl.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);
                        product_Tbl.getColumnModel().getColumn(6).setCellRenderer(centerRenderer);
                       
                        product_Tbl.setDefaultRenderer(String.class, centerRenderer);
                        
                        product_Tbl.setValueAt(rs.getString("product_code"), i, 0);
                        product_Tbl.setValueAt(rs.getString("productname"), i, 1);
                        product_Tbl.setValueAt(rs.getString("arrival_date"), i, 2);
                        product_Tbl.setValueAt(rs.getString("original_price"), i, 3);
                        product_Tbl.setValueAt(rs.getString("selling_price"), i, 4);
                        product_Tbl.setValueAt(rs.getString("qty_purchased"), i, 5);
                        product_Tbl.setValueAt(rs.getString("qty_left"), i, 6);
                        i++;
                    }
                    belowqty();
                    countproduct();
                    exp();
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }        
            }

        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    
    }
    
    //getting total number of products
    private void belowqty(){
        try{
            String sql="select count(product_id) from products where qty_left= min_level ";
            pst=con.prepareStatement(sql);
            rs=pst.executeQuery();
            if(rs.next()){
                String counter=rs.getString("count(product_id)");
                lowstock.setText(counter);
                lowstock1.setText(counter);
                stock_notify.setText(counter+" Products are below minimum stock");
            }
            
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    //getting total number of products
    private void exp(){
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
        String current_date=String.valueOf(s.format(d));
        try{
            String sql="select count(product_id) from products where expiry_date=? ";
            pst=con.prepareStatement(sql);
            pst.setString(1, current_date);
            rs=pst.executeQuery();
            if(rs.next()){
                String counter=rs.getString("count(product_id)");
                exp.setText(counter);
                exp_red.setText(counter);
                expierd_notify.setText(counter+"  Products have expired");
            }
            
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    //getting total number of products
    private void countproduct(){
        try{
            String sql="select count(product_id) from products";
            pst=con.prepareStatement(sql);
            rs=pst.executeQuery();
            if(rs.next()){
                String counter=rs.getString("count(product_id)");
                totalProduct.setText(counter);
                totalProduct1.setText(counter);
                totalpro_notify.setText("Total No. of Products: "+counter);
            }
            
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    
    private void get_productCode(){

        String contain="123456789";
        Random rand = new Random();
        StringBuilder sb= new StringBuilder(9);
        for(int i=1; i<=5; i++){
            sb.append(contain.charAt(rand.nextInt(contain.length())));
        }

        String random=sb.toString();
        newProductCode.setText(random);
        newProduct_checkcode();
    }
    
    
    private void newProduct_checkcode(){
       
            //checking double entry for productcode
       try{
            String check="select product_code from products where product_code=?";
            pst=con.prepareStatement(check);
            pst.setString(1, newProductCode.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                String pcode=rs.getString("product_code");
                if(newProductCode.getText().matches(pcode)){
                    get_productCode();
                }
            }
        }catch(Exception ex){
        
            JOptionPane.showMessageDialog(null, ex);
        }    
       
    }
    
    //Adding item name to sales combo
    private void addToCombo(){
       
        try{
            String sql="select * from products order by productname ASC ";
            pst=con.prepareStatement(sql);
            rs=pst.executeQuery();
            while(rs.next()){
                String name=rs.getString("productname");
                salesCombo.addItem(name);
                salesCombo.setSelectedIndex(0);
               
            }
            
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
     //Adding item name to sales combo
    private void addprod_filter(){
        try{
            String sql="select * from products order by productname ASC ";
            pst=con.prepareStatement(sql);
            rs=pst.executeQuery();
            while(rs.next()){
                String name=rs.getString("productname");
                prod_filter.addItem(name);
                prod_filter.setSelectedIndex(0);
               
            }
            
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    
    private void addSales(){
        int qty=(Integer)qtySpinner.getValue();
        if("".equals((String)salesCombo.getSelectedItem())){
            JOptionPane.showMessageDialog(null, "Select prodct");
        }else if(qty<=0){
            JOptionPane.showMessageDialog(null, "Invalid quantity");
        }else{
            String details=(String)salesCombo.getSelectedItem();
            //checking the quantity left of the selected product

            try{
                String sql="select qty_left from products where productname=?";
                pst=con.prepareStatement(sql);
                pst.setString(1, details);
                rs=pst.executeQuery();
                if(rs.next()){
                    String qtyLft=rs.getString("qty_left");
                    int left=Integer.parseInt(qtyLft);
                    if(left<=0){
                        JOptionPane.showMessageDialog(null, "0 quantity of "+details+" left");
                    }else if(qty>left){
                        JOptionPane.showMessageDialog(null, "Qty selected is more than Qty left of "+details);
                    }else{
                        try{
                            String query="select count(transaction_id) from salesholder where productname=? and order_num=?";
                            pst=con.prepareStatement(query);
                            pst.setString(1, details);
                            pst.setString(2, CODE.getText());
                            rs=pst.executeQuery();
                            if(rs.next()){
                                String count=rs.getString("count(transaction_id)");
                                int val=Integer.parseInt(count);
                                if(val>0){
                                    JOptionPane.showMessageDialog(null, "Product already added: \n Double-click cell to edit quantity");
                                }else{
                                    addTosales();
                                    update();
                                    amountPayableUpdate();
                                }
                            }
                        }catch(Exception ex){
                            JOptionPane.showMessageDialog(null, ex);
                        }
                    }
                }
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }
    
    
    //delete transaction if save==fasle
    private void delete(){
        try{
            String query="select max(transaction_id) from salesholder";
            pst=con.prepareStatement(query);
            rs=pst.executeQuery();
            if(rs.next()){
                String ID=rs.getString("max(transaction_id)");
                // checking the corresponding order number of the tran id
                try{
                    String query2="select order_num from salesholder where transaction_id=?";
                    pst=con.prepareStatement(query2);
                    pst.setString(1, ID);
                    rs=pst.executeQuery();
                    if(rs.next()){
                        String orderNum=rs.getString("order_num");
                        
                        //deletuing this transaction from sales order
                        try{
                            String deleteQuery= "delete from salesholder where order_num=?";
                            pst=con.prepareStatement(deleteQuery);
                            pst.setString(1, orderNum);
                            pst.execute();
                        }catch(Exception ex){
                            JOptionPane.showMessageDialog(null, ex);

                        }
                    }
                    
                }catch(Exception ex){
                     JOptionPane.showMessageDialog(null, ex);
                }
           
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    
    // for ok button in sales
    private void salesOK(){
        if("".equals(cashPd.getText())|| "Enter Amount".equals(cashPd.getText())){
            JOptionPane.showMessageDialog(null, "Enter amount");
       }else if(!"".equals( cashPd.getText()) && "Enter Amount".equals(cashPd.getText())){
           JOptionPane.showMessageDialog(null, "Invalid amount");
       }else {
            if(JOptionPane.showConfirmDialog(null, "Continue?", "Really saving?", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                try{
                    String query="select sum(amount) from salesholder where order_num=?";
                    pst=con.prepareStatement(query);
                    pst.setString(1, CODE.getText());
                    rs=pst.executeQuery();
                    if(rs.next()){
                        String payAmt=cashPd.getText();
                        double pay=Double.valueOf(payAmt);
                        String SUMtotal=rs.getString("sum(amount)");
                        double totAmount=Double.valueOf(SUMtotal);
                        if(pay<totAmount){
                            JOptionPane.showMessageDialog(null, "Loss transaction");
                        }else{
                        
                            initiateSales();
                            CODE.setText("");
                    productCode();

                        }
                    }
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
            }
       }
    }
    
    //UPDATING TABLE AFTER A PRODUCT IS ADDED
    private void update(){
        if(!"".equals(CODE.getText())){
            int i=0;
            try{
                String sql="select count(transaction_id) from salesholder where order_num=?";
                pst=con.prepareStatement(sql);
                pst.setString(1, CODE.getText());
                rs=pst.executeQuery();
                if(rs.next()){
                    String count=rs.getString("count(transaction_id)");
                    int num=Integer.parseInt(count);
                    DefaultTableModel dtm = (DefaultTableModel) salesTbl.getModel();
                    int rowcount=num;
                    dtm.setRowCount(rowcount);
                    salesTbl.setModel(dtm);
                    try{
                        DecimalFormat dec= new DecimalFormat("0.00");
                        String query1="select * from salesholder where order_num=? ";
                        pst=con.prepareStatement(query1);
                        pst.setString(1, CODE.getText());
                        rs=pst.executeQuery();
                        while(rs.next()){
                            String sprice=rs.getString("selling_price");
                            salesTbl.setValueAt(rs.getString("product_code"), i, 0);
                            salesTbl.setValueAt(rs.getString("productname"), i, 1);
                            
                            String selling=rs.getString("selling_price");
                            
                            DecimalFormat decformat= new DecimalFormat("0.00");
            
                            double sell_PX;

                            if(selling.contains(".")){
                                sell_PX=Double.valueOf(selling + "000");
                            }else{
                                sell_PX=Double.valueOf(selling+".000");
                            }
                            String proPrice=String.valueOf(decformat.format(sell_PX));
                            
                            salesTbl.setValueAt(proPrice, i,2);
                            salesTbl.setValueAt(rs.getString("quantity"), i, 3);
                            salesTbl.setValueAt(rs.getString("amount"), i, 4);
                            //salesTbl.setValueAt(rs.getString("profit"), i, 5);
                            i++;
                        }
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(null, ex);
                    }
                }
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }
    }
    
    //when add product button is clicked
    private void addTosales(){
        try{
            String query="select * from products where productname=?";
            pst=con.prepareStatement(query);
            pst.setString(1, (String)salesCombo.getSelectedItem());
            rs=pst.executeQuery();
            if(rs.next()){
                String order=CODE.getText();
                String prodName=rs.getString("productname");
                String prodCode=rs.getString("product_code");
                String price=rs.getString("selling_price");
                String costPrice=rs.getString("original_price");
                String qtyLT=rs.getString("qty_left");
                String qtySD=rs.getString("qty_sold");
                String Descr=rs.getString("category");
                
                String QUANTITY=String.valueOf((Integer)qtySpinner.getValue());
                double original=Double.valueOf(costPrice);
                double boughtQty=Double.valueOf((Integer)qtySpinner.getValue());
                double totOriginal=original*boughtQty;//total original price
                
                double Selling=Double.valueOf(price);
                double qtyPurchased=Double.valueOf((Integer)qtySpinner.getValue());
                double totSelling=Selling*qtyPurchased;//total original price
                
                //Getting profit
                double prf=totSelling-totOriginal;
                String Prof=String.valueOf(prf);
                float floatProf=Float.valueOf(Prof);
                String prodPrf=String.valueOf(floatProf);
                
                
                
                
                //cslculating Amount
                double Val1=Double.valueOf(price);
                double Val2=Double.valueOf(QUANTITY);
                double Val3=Val1*Val2;
                String Val4=String.valueOf(Val3);
                float Val5=Float.valueOf(Val4);
                String amount=String.valueOf(Val5);// for databse
                
                //Calculating profit
                double m1=Double.valueOf(QUANTITY);//qty
                double m2=Double.valueOf(costPrice);
                double m3=m1*m2;// total product cost price
                
                double m4=Val3-m3;//(sp-cp)
                String m5=String.valueOf(m4);
                float m6=Float.valueOf(m5);
                String profit=String.valueOf(m6);
                
                //INSERTING DATA IN DATABSE
                
                try{
                    String queryIns="insert into salesholder(order_num,"
                            + " product_code, productname, selling_price, "
                            + "quantity, amount, profit, date, description) values(?,?,?,?,?,?,?,?,?)";
                    pst=con.prepareStatement(queryIns);
                    pst.setString(1, order);
                    pst.setString(2, prodCode);
                    pst.setString(3, prodName);
                    pst.setString(4, price);
                    pst.setString(5, QUANTITY);
                    pst.setString(6, amount);
                    pst.setString(7, prodPrf);
                    pst.setString(8, date.getText());
                    pst.setString(9, Descr);
                    pst.execute();
                    
                     //updating purchsed item quantity
                     int sold=Integer.parseInt(qtySD);
                     int left=Integer.parseInt(qtyLT);
                     int purQty=(Integer)qtySpinner.getValue();
                     
                     int newQtyLeft=left-purQty; //qty in db less bought current
                     int newQtySold=sold+purQty; //qty in db less bought current
                     
                     String updatedLeft= String.valueOf(newQtyLeft);
                     String updatedSold= String.valueOf(newQtySold);
                    
                    try{
                        String update="update products set qty_left=?, qty_sold=? where product_code=?";
                        pst=con.prepareStatement(update);
                        pst.setString(1, updatedLeft);
                        pst.setString(2, updatedSold);
                        pst.setString(3, prodCode);
                        pst.execute();
                        
                        save.setEnabled(Boolean.TRUE);
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(null, ex);
                    }
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
     //for total amount to be paid on the sales form
    private void amountPayableUpdate(){
        DecimalFormat decf = new DecimalFormat();
         decf.setMaximumFractionDigits(2);
        try{
            String check="select sum(amount) from salesholder where order_num=?";
            pst=con.prepareStatement(check);
            pst.setString(1, CODE.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                String amount=rs.getString("sum(amount)");
                
                double totCost=Double.valueOf(amount);
                String myTotal=String.valueOf(decf.format(totCost));
                
                totalProdCost.setText("Total amount: GHS "+myTotal);
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    
    //Initiating the sales
    private void initiateSales(){
        // getting transaction month

        String month = null;
        char m1= date.getText().charAt(5);//for month
        char m2= date.getText().charAt(6);
        String m3=String.valueOf(m1+""+m2);//checking actual month

        int tranMonth=Integer.parseInt(m3);
        switch (tranMonth) {
            case 1:
                month="January";
                break;
            case 2:
                month="February";
                break;
            case 3:
                month="March";
                break;
            case 4:
                month="April";
                break;
            case 5:
                month="May";
                break;
            case 6:
                month="June";
                break;
            case 7:
                month="July";
                break;
            case 8:
                month="August";
                break;
            case 9:
                month="September";
                break;
            case 10:
                month="October";
                break;
            case 11:
                month="November";
                break;
            case 12:
                month="December";
                break;
            default:
                break;
        }
        String transaction_Month=month;
        
        
        try{
            String sql="select * from salesholder where order_num=?";
            pst=con.prepareStatement(sql);
            pst.setString(1, CODE.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                String invNum=rs.getString("order_num");//as invoice number
                String tranDate=rs.getString("date");
                
                
                //getting databse details into sales
                try{
                    String query="select sum(amount) from salesholder where order_num=?";
                    pst=con.prepareStatement(query);
                    pst.setString(1, CODE.getText());
                    rs=pst.executeQuery();
                    if(rs.next()){
                        String amount=rs.getString("sum(amount)");
                        double totalAmount=Double.valueOf(amount);
                        String tAmt=String.valueOf(totalAmount);
                        float AMT=Float.valueOf(tAmt);
                        
                        String amountMain=String.valueOf(AMT);// for databse

                        try{
                            String query1="select sum(profit) from salesholder where order_num=?";
                            pst=con.prepareStatement(query1);
                            pst.setString(1, CODE.getText());
                            rs=pst.executeQuery();
                            if(rs.next()){
                                String prf=rs.getString("sum(profit)");
                                float prof=Float.valueOf(prf);
                                String profitMain=String.valueOf(prof);
                                 
                                 //check if there is balance after paayment
                                String payAmt=cashPd.getText();
                                double pay=Double.valueOf(payAmt);
                                double bal=pay-totalAmount;
                                String balN=String.valueOf(bal);
                                float subBal=Float.valueOf(balN);
                                
                                String balanceMain=String.valueOf(subBal);
                                try{
                                    String myQuery="insert into sales(invoice_number, date, amount, name, profit, balance, cashier, month, userid) "
                                            + "values(?,?,?,?,?,?,?,?,?)";
                                    pst=con.prepareStatement(myQuery);
                                    pst.setString(1, CODE.getText());
                                    pst.setString(2, tranDate);
                                    pst.setString(3, amountMain);
                                    pst.setString(4, custName.getText());
                                    pst.setString(5, profitMain);
                                    pst.setString(6, balanceMain);
                                    pst.setString(7, showUser.getText());
                                    pst.setString(8, month);
                                    pst.setString(9, user_id.getText());
                                    pst.execute();
                                    
                                    //totalProdCost.setText(amountMain);
                                    JOptionPane.showMessageDialog(null, "Transaction successful");
                                    cashPd.setText("");
                                    cashPanel.setVisible(Boolean.FALSE);
                                    save.setEnabled(Boolean.FALSE);
                                    okBtn.setEnabled(Boolean.FALSE);
                                    resetTbl();
                                    Receipt rec= new Receipt();
                                    rec.setVisible(Boolean.TRUE);
                                    
                                    
                                }catch(HeadlessException | SQLException ex){
                                    JOptionPane.showMessageDialog(null, ex);
                                }

                            }
                        }catch(Exception ex){
                         JOptionPane.showMessageDialog(null, ex);
                        }
                    }
                }catch(Exception ex){
                 JOptionPane.showMessageDialog(null, ex);
                }
            }
        }catch(Exception ex){
         JOptionPane.showMessageDialog(null, ex);
        }
    }
    
     //cllearinin the cells i the table
    private void resetTbl(){
        int num=0;
        DefaultTableModel dtm = (DefaultTableModel) salesTbl.getModel();
        int rowcount=num;
        dtm.setRowCount(rowcount);
        salesTbl.setModel(dtm);
    }
    
    
    private void productCode(){

        String contain="0123456789";
        Random rand = new Random();
        StringBuilder sb= new StringBuilder(9);
        for(int i=1; i<=9; i++){
            sb.append(contain.charAt(rand.nextInt(contain.length())));
        }

        String random=sb.toString();
        CODE.setText(random);
        CheckCode();// if code exist, create 
    }
    //checking if the code already exist
    //creating code for products in salesholder
    private void CheckCode(){

        try{
            String check="select count(transaction_id) from salesholder where order_num=? ";
            pst=con.prepareStatement(check);
            pst.setString(1, CODE.getText());
            rs=pst.executeQuery();
            if(rs.next()){
                String count=rs.getString("count(transaction_id)");
                int countCheck=Integer.parseInt(count);
                if(countCheck>0){
                    productCode();
                }else{
                    //do nothing
                }
            
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    
    
    
  private void userKeyEvt(){
        userID_Check();
         if(userPOSITION.getSelectedIndex()==1){
            String post="Admin";
            try{
                String query="select count(id) from user where position=?";
                pst=con.prepareStatement(query);
                pst.setString(1, post);
                rs=pst.executeQuery();
                if(rs.next()){
                    String count=rs.getString("count(id)");
                    int counter=Integer.parseInt(count);
                    if(counter>0){
                        JOptionPane.showMessageDialog(null, "Admin already exist \n select User");
                        userPOSITION.addItem("User");
                    }else{
                        userReg();
                    }
                }
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
         
         }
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
    
    private void allUsers(){
        try{
            String query="select count(userid) from user";
            pst=con.prepareStatement(query);
            rs=pst.executeQuery();
            if(rs.next()){
                String count=rs.getString("count(userid)");
                int counter=Integer.parseInt(count);
                if(counter > 0){
                    DefaultTableModel dtm = (DefaultTableModel) usersTbl.getModel();
                    int rowcount=counter;
                    dtm.setRowCount(rowcount); // instead you can use your textfiled value here
                    usersTbl.setModel(dtm);

                    //setting data into the table
                    int i=0;
                    try{
                        String query2="select * from user";
                        pst=con.prepareStatement(query2);
                        rs=pst.executeQuery();
                        while(rs.next()){
                           DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                           centerRenderer.setHorizontalAlignment( JLabel.CENTER );
                           usersTbl.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
                           usersTbl.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
                           usersTbl.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
                           usersTbl.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
                           
                           usersTbl.setDefaultRenderer(String.class, centerRenderer);
                            
                            usersTbl.setValueAt(rs.getString("fullname"), i, 0);
                            usersTbl.setValueAt(rs.getString("dob"), i, 1);
                            usersTbl.setValueAt(rs.getString("userid"), i, 2);
                            usersTbl.setValueAt(rs.getString("phone"), i, 3);
                            i++;
                        }
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(null, ex);
                    }
                }  
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    
    }
    
    
    private void userReg(){
        String dob=((JTextField)userDOB.getDateEditor().getUiComponent()).getText();
        if("".equals(userNAME.getText())|| "".equals(userPHONE.getText())){
            JOptionPane.showMessageDialog(null, "Fields cannot be empty");
        }else if("".equals(dob)){
            JOptionPane.showMessageDialog(null, "Select date of Birth");
        }else if(userPHONE.getText().length()!=10){
            JOptionPane.showMessageDialog(null, "Invalid Phone No.");
        }else{
            String uname=userNAME.getText();
            String newuser_id=userID.getText();
            if (JOptionPane.showConfirmDialog(null,
                "Do you want to save?", "Really Saving?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){
                String gen = (String)userGENDER.getSelectedItem();// Item selected for gender
                String post = (String)userPOSITION.getSelectedItem();// Item selected for position
                
                if("Save".equalsIgnoreCase(saveUser.getText())){
                    try{
                        String query="insert into user (fullname, dob, phone, position, userid, password,gender) values(?,?,?,?,?,?,?)";
                        pst=con.prepareStatement(query);
                        pst.setString(1, userNAME.getText());
                        pst.setString(2, ((JTextField)userDOB.getDateEditor().getUiComponent()).getText());
                        pst.setString(3, userPHONE.getText());
                        pst.setString(4, post);
                        //pst.setBytes(5, person_image);
                        pst.setString(5, userID.getText());
                        pst.setString(6, "123456");
                        pst.setString(7, userGENDER.getSelectedItem().toString());
                        pst.execute();
                        JOptionPane.showMessageDialog(null, "New user added successfully"+"\r\n \r\n User ID: "+newuser_id);
                        
                        allUsers();
                       
                       userNAME.setText("");
                       userPHONE.setText("");
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(null, ex);
                    }
                }else{
                    try{
                        String query="update user set fullname=?, dob=?, phone=?, position=?,gender=? where userid=?";
                        pst=con.prepareStatement(query);
                        pst.setString(1, userNAME.getText());
                        pst.setString(2, ((JTextField)userDOB.getDateEditor().getUiComponent()).getText());
                        pst.setString(3, userPHONE.getText());
                        pst.setString(4, post);
                        pst.setString(5, userGENDER.getSelectedItem().toString());
                        pst.setString(6, tableID.getText());
                        pst.execute();
                        JOptionPane.showMessageDialog(null, "User Updated");
                       
                        saveUser.setText("Save");
                        uidHide.setVisible(Boolean.FALSE);
                        allUsers();
                        
                        userNAME.setText("");
                        userPHONE.setText("");
                        
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(null, ex);
                    }
                }
            }
        }
    }
    
    
    
    //deleting supplier
    private void deleteSupplier(){
        int row=0;
            String tableCLICK=(suppliers_TBL.getModel().getValueAt(row, 2).toString());
        try{
            String query="delete from supliers where suplier_contact=?";
            pst=con.prepareStatement(query);
            pst.setString(1, tableCLICK);
            pst.execute();
            JOptionPane.showMessageDialog(null, "Supplier deleted successfully");
            totalSuppliers();// update table
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    
    //checking if costomer code already exist
    private void addSupplier(){
        if("".equals(suppName.getText()) || "".equals(supAddress.getText()) || "".equals(supContact.getText()) || 
                "".equals(cotPerson.getText()) || "".equals(suppNotes.getText()) ||"".equals(totalAmt.getText())){
            JOptionPane.showMessageDialog(null, "Fields cannot be blank");
        }else{
            if("save".equalsIgnoreCase(saveSupp.getText())){
                try{
                    String add="insert into supliers(suplier_name, suplier_address, suplier_contact,"
                            + " contact_person, note, amount) values(?,?,?,?,?,?)";
                    pst=con.prepareStatement(add);
                    pst.setString(1, suppName.getText());
                    pst.setString(2, supAddress.getText());
                    pst.setString(3, supContact.getText());
                    pst.setString(4, cotPerson.getText());
                    pst.setString(5, suppNotes.getText());
                    pst.setString(6, totalAmt.getText());
                    pst.execute();

                    JOptionPane.showMessageDialog(null, "Customer successfully added");

                    suppName.setText("");
                    supAddress.setText("");
                    supContact.setText("");
                    cotPerson.setText("");
                    suppNotes.setText("");
                    totalAmt.setText("");

                    //updating table

                     totalSuppliers();
                }catch(Exception ex){

                    JOptionPane.showMessageDialog(null, ex);
                }
            }else{
                try{
                    String update="update supliers set suplier_name=?, suplier_address=?, suplier_contact=?,"
                            + " contact_person=?, note=?, amount=? where suplier_contact=?";
                    pst=con.prepareStatement(update);
                    pst.setString(1, suppName.getText());
                    pst.setString(2, supAddress.getText());
                    pst.setString(3, supContact.getText());
                    pst.setString(4, cotPerson.getText());
                    pst.setString(5, suppNotes.getText());
                    pst.setString(6, totalAmt.getText());
                    pst.setString(7, supPhone.getText());
                    pst.execute();
                    JOptionPane.showMessageDialog(null, "Record updated successfully");
                    saveSupp.setText("Save");
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
            }
        }
 
    }
    
    
     private void totalSuppliers(){
    
        //checking the number of items in the databse for tbl manipulation
        try{
            String sql="select count(suplier_id) from supliers";
            pst=con.prepareStatement(sql);
            rs=pst.executeQuery();
            if(rs.next()){
                String counter=rs.getString("count(suplier_id)");
                int totsup=Integer.parseInt(counter);
                totSup.setText("Total Supplier: "+counter);

                //increasing rowCount in the of the table model
                 DefaultTableModel dtm = (DefaultTableModel) suppliers_TBL.getModel();
                int rowcount=totsup;
                dtm.setRowCount(rowcount); // instead you can use your textfiled value here
                suppliers_TBL.setModel(dtm);

                int i=0;
                try{
                    String query="select * from supliers";
                    pst=con.prepareStatement(query);
                    rs=pst.executeQuery();
                    while(rs.next()){
                        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                        centerRenderer.setHorizontalAlignment( JLabel.CENTER );
                        suppliers_TBL.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
                        suppliers_TBL.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
                        suppliers_TBL.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
                        suppliers_TBL.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
                        suppliers_TBL.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
                        suppliers_TBL.setDefaultRenderer(String.class, centerRenderer);
                        
                        suppliers_TBL.setValueAt(rs.getString("suplier_name"), i, 0);
                        suppliers_TBL.setValueAt(rs.getString("suplier_address"), i, 1);
                        suppliers_TBL.setValueAt(rs.getString("suplier_contact"), i, 2);
                        suppliers_TBL.setValueAt(rs.getString("contact_person"), i, 3);
                        suppliers_TBL.setValueAt(rs.getString("amount"), i, 4);
                        
                        i++;
                    }
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }        
            }

        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
     
     
     
     private void productList(){
        createFolders();
        try{
            Document document = new Document(PageSize.A4, 36, 36, 0, 180);
            //Document document = new Document();
            
            //setting report name
            if(desktop.isDirectory()) {
                PdfWriter.getInstance(document, new FileOutputStream(desktop+"\\"+ "Products.pdf"));
            }else{
                PdfWriter.getInstance(document, new FileOutputStream(deskOneDrive+"\\"+ "Products.pdf"));
            }
            document.open();
            
            
             //For showing the date the pdf is saved
            Paragraph printHeader= new Paragraph("\r\n Created on: "
                    +date_Time.getText() +"  "+ time.getText()+"\r\n \r\n", footerFont);
            printHeader.setAlignment(Element.ALIGN_CENTER);
            document.add(printHeader);
            
            //setting page heading
            Paragraph header=new Paragraph(Menu.businessname.getText()+"\r\n"+ Menu.businessAddress.getText()+"\r\n"+ Menu.businessLocation.getText()
                +"\r\n"+Menu.businessPhone.getText()+"\r\n" ,headerFont);
            header.setAlignment(Element.ALIGN_CENTER);
            document.add(header);
            
            document.add(new Paragraph("\r\n"));
            Paragraph desc=new Paragraph("All Products \r\n ",headerFont);
            desc.setAlignment(Element.ALIGN_CENTER);
            document.add(desc);
            
            Paragraph heading= new Paragraph("                          Product             Cost Price (GHS         "
                    + "Selling Price (GHS)           Qty Left \r\n \r\n", headerFont);
            heading.setAlignment(Element.ALIGN_LEFT);
            document.add(heading);
            
            //getting data into table
            String query="select count(product_ID) from products";
            pst=con.prepareStatement(query);
            rs=pst.executeQuery();
            int i=1;
            if(rs.next()){
                String count=rs.getString("count(product_ID)");
                int counter=Integer.parseInt(count);
                if(counter>0){
                    String query1="select * from products order by productname ASC";
                    pst=con.prepareStatement(query1);
                    rs=pst.executeQuery();
                    while(rs.next()){
                        PdfPTable table= new PdfPTable(4);// setting the colums to 2
                        //Paragraph desc=new Paragraph(rs.getString("List of all "),font);
                        
                        Paragraph para=new Paragraph(rs.getString("productname"),bodyFont);
                        Paragraph para2=new Paragraph(rs.getString("original_price"),bodyFont);
                        Paragraph para3=new Paragraph(rs.getString("selling_price"),bodyFont);
                        Paragraph para4=new Paragraph(rs.getString("qty_left"),bodyFont);
                        
                        table.addCell(para);
                        table.addCell(para2);
                        table.addCell(para3);
                        table.addCell(para4);
                        document.add(table);
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "No data to show");
                }
            }
            
            document.close();//closing all opened documents
            JOptionPane.showMessageDialog(null, "Report saved");
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
     
     
   //saving invoice in pdf 
    private void invoceSave(){
        if(!"".equals(invoiceNum.getText())){
            createFolders();
            try{
                Document document = new Document(PageSize.A4, 36, 36, 0, 180);
                //Document document = new Document();

                //setting report name
                if(desktop.isDirectory()) {
                    PdfWriter.getInstance(document, new FileOutputStream(desktop+"\\invoice_"+ invoiceNum.getText()+".pdf"));
                }else{
                    PdfWriter.getInstance(document, new FileOutputStream(deskOneDrive+"\\invoice_"+ invoiceNum.getText()+".pdf"));
                }
                document.open();


                 //For showing the date the pdf is saved
                Paragraph printHeader= new Paragraph("\r\n Created on: "
                        +date_Time.getText() +"  "+ time.getText()+"\r\n \r\n", footerFont);
                printHeader.setAlignment(Element.ALIGN_CENTER);
                document.add(printHeader);

                //setting page heading
                Paragraph header=new Paragraph(Menu.businessname.getText()+"\r\n"+ Menu.businessAddress.getText()+"\r\n"+ Menu.businessLocation.getText()
                +"\r\n"+Menu.businessPhone.getText()+"\r\n" ,headerFont);
                header.setAlignment(Element.ALIGN_CENTER);
                document.add(header);

                document.add(new Paragraph("\r\n"));
                Paragraph desc=new Paragraph("Invoice: "+invoiceNum.getText()+" \r\n Transaction Date: "+invDate.getText()
                        +"\r\n \r\n",headerFont);;
                desc.setAlignment(Element.ALIGN_CENTER);
                document.add(desc);

                Paragraph heading= new Paragraph("                          Product                     Price (GHS)         "
                        + "         Quantity                Profit (GHS) \r\n \r\n", headerFont);
                heading.setAlignment(Element.ALIGN_LEFT);
                document.add(heading);

                //getting data into table
                String query="select count(transaction_id) from salesholder where order_num=?";
                pst=con.prepareStatement(query);
                pst.setString(1, invoiceNum.getText());
                rs=pst.executeQuery();
                int i=1;
                if(rs.next()){
                    String count=rs.getString("count(transaction_id)");
                    int counter=Integer.parseInt(count);
                    if(counter>0){
                        String query1="select * from salesholder where order_num=?";
                        pst=con.prepareStatement(query1);
                        pst.setString(1, invoiceNum.getText());
                        rs=pst.executeQuery();
                        while(rs.next()){
                            PdfPTable table= new PdfPTable(4);// setting the colums to 2
                            //Paragraph desc=new Paragraph(rs.getString("List of all "),font);
                            
                            
                            DecimalFormat dec= new DecimalFormat("0.00");
                            
                            String sprice=rs.getString("selling_price");
                            String prf=rs.getString("profit");

                            double price, profit ;

                            if(sprice.contains(".")){
                                price=Double.valueOf(sprice+"000");
                            }else{
                                price=Double.valueOf(sprice+".000");
                            }

                            if(prf.contains(".")){
                                profit=Double.valueOf(prf+"000");
                            }else{
                                profit=Double.valueOf(prf+".000");
                            }
                            
                            
                            Paragraph para=new Paragraph(rs.getString("productname"),bodyFont);
                            Paragraph para2=new Paragraph(String.valueOf(dec.format(price)),bodyFont);
                            Paragraph para3=new Paragraph(rs.getString("quantity"),bodyFont);
                            Paragraph para4=new Paragraph(String.valueOf(dec.format(profit)),bodyFont);

                            table.addCell(para);
                            table.addCell(para2);
                            table.addCell(para3);
                            table.addCell(para4);
                            document.add(table);
                        }
                        document.add(new Paragraph("\r\n"));
                        Paragraph profit= new Paragraph("Profit made out of this transaction: "+TotProfit.getText(), headerFont);
                        profit.setAlignment(Element.ALIGN_CENTER);
                        document.add(profit);
                    }else{
                        JOptionPane.showMessageDialog(null, "No data to show");
                    }
                }

                document.close();//closing all opened documents
                JOptionPane.showMessageDialog(null, "Report saved");
            }catch(Exception ex){
                JOptionPane.showMessageDialog(null, ex);
            }
        }else{
            JOptionPane.showMessageDialog(null, "Select Invoice from the left table");
        }
    }

   
     private void expiredProducts(){
        createFolders();
        try{
            Document document = new Document(PageSize.A4, 36, 36, 0, 180);
            //Document document = new Document();
            
            //setting report name
            if(desktop.isDirectory()) {
                PdfWriter.getInstance(document, new FileOutputStream(desktop+"\\"+ "Expired-Products.pdf"));
            }else{
                PdfWriter.getInstance(document, new FileOutputStream(deskOneDrive+"\\"+ "Expired-Products.pdf"));
            }
            document.open();
            
            
             //For showing the date the pdf is saved
            Paragraph printHeader= new Paragraph("\r\n Created on: "
                    +date_Time.getText() +"  "+ time.getText()+"\r\n \r\n", footerFont);
            printHeader.setAlignment(Element.ALIGN_CENTER);
            document.add(printHeader);
            
            //setting page heading
            Paragraph header=new Paragraph(Menu.businessname.getText()+"\r\n"+ Menu.businessAddress.getText()+"\r\n"+ Menu.businessLocation.getText()
                +"\r\n"+Menu.businessPhone.getText()+"\r\n" ,headerFont);
            header.setAlignment(Element.ALIGN_CENTER);
            document.add(header);
            
            document.add(new Paragraph("\r\n"));
            Paragraph desc=new Paragraph("Expired Products \r\n ",headerFont);
            desc.setAlignment(Element.ALIGN_CENTER);
            document.add(desc);
            
            Paragraph heading= new Paragraph("                          Product             Cost Price (GHS)     "
                    + "Selling Price (GHS)        Expired Date \r\n \r\n", headerFont);
            heading.setAlignment(Element.ALIGN_LEFT);
            document.add(heading);
            
            
            Date d = new Date();
            SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
            String current_date=String.valueOf(s.format(d));
            //getting data into table
            String query="select count(product_ID) from products where expiry_date=?";
            pst=con.prepareStatement(query);
            pst.setString(1, current_date);
            rs=pst.executeQuery();
            int i=1;
            if(rs.next()){
                String count=rs.getString("count(product_ID)");
                int counter=Integer.parseInt(count);
                if(counter>0){
                    String query1="select * from products where expiry_date=? order by productname ASC";
                    pst=con.prepareStatement(query1);
                    pst.setString(1, current_date);
                    rs=pst.executeQuery();
                    while(rs.next()){
                        PdfPTable table= new PdfPTable(4);// setting the colums to 2
                        //Paragraph desc=new Paragraph(rs.getString("List of all "),font);
                        
                        
                        DecimalFormat dec= new DecimalFormat("0.00");
                            
                        String sprice=rs.getString("selling_price");
                        String cprice=rs.getString("original_price");

                        double price, cost_px ;

                        if(sprice.contains(".")){
                            price=Double.valueOf(sprice+"000");
                        }else{
                            price=Double.valueOf(sprice+".000");
                        }

                        if(cprice.contains(".")){
                            cost_px=Double.valueOf(cprice+"000");
                        }else{
                            cost_px=Double.valueOf(cprice+".000");
                        }
                        
                        Paragraph para=new Paragraph(rs.getString("productname"),bodyFont);
                        Paragraph para2=new Paragraph(String.valueOf(dec.format(cost_px)),bodyFont);
                        Paragraph para3=new Paragraph(String.valueOf(dec.format(price)),bodyFont);
                        Paragraph para4=new Paragraph(rs.getString("expiry_date"),bodyFont);
                        
                        table.addCell(para);
                        table.addCell(para2);
                        table.addCell(para3);
                        table.addCell(para4);
                        document.add(table);
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "No data to show");
                }
            }
            
            document.close();//closing all opened documents
            JOptionPane.showMessageDialog(null, "Report saved");
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    private void minStockLevel(){
        createFolders();
        try{
            Document document = new Document(PageSize.A4, 36, 36, 0, 180);
            //Document document = new Document();
            
            //setting report name
            if(desktop.isDirectory()) {
                PdfWriter.getInstance(document, new FileOutputStream(desktop+"\\"+ "Products_below_min_qty.pdf"));
            }else{
                PdfWriter.getInstance(document, new FileOutputStream(deskOneDrive+"\\"+ "Products_below_min_qty.pdf"));
            }
            document.open();
            
            
             //For showing the date the pdf is saved
            Paragraph printHeader= new Paragraph("\r\n Created on: "
                    +date_Time.getText() +"  "+ time.getText()+"\r\n \r\n", footerFont);
            printHeader.setAlignment(Element.ALIGN_CENTER);
            document.add(printHeader);
            
            //setting page heading
            Paragraph header=new Paragraph(Menu.businessname.getText()+"\r\n"+ Menu.businessAddress.getText()+"\r\n"+ Menu.businessLocation.getText()
                +"\r\n"+Menu.businessPhone.getText()+"\r\n" ,headerFont);
            header.setAlignment(Element.ALIGN_CENTER);
            document.add(header);
            
            document.add(new Paragraph("\r\n"));
            Paragraph desc=new Paragraph("Products Below Minimum Stock Quantity \r\n ",headerFont);
            desc.setAlignment(Element.ALIGN_CENTER);
            document.add(desc);
            
            Paragraph heading= new Paragraph("                          Product             Cost Price (GHS)     "
                    + "Selling Price (GHS)        Qty Left \r\n \r\n", headerFont);
            heading.setAlignment(Element.ALIGN_LEFT);
            document.add(heading);
            
            
            Date d = new Date();
            SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
            String current_date=String.valueOf(s.format(d));
            //getting data into table
            String query="select count(product_ID) from products where qty_left=min_level";
            pst=con.prepareStatement(query);
            rs=pst.executeQuery();
            int i=1;
            if(rs.next()){
                String count=rs.getString("count(product_ID)");
                int counter=Integer.parseInt(count);
                if(counter>0){
                    String query1="select * from products where qty_left=min_level order by productname ASC";
                    pst=con.prepareStatement(query1);
                    rs=pst.executeQuery();
                    while(rs.next()){
                        PdfPTable table= new PdfPTable(4);// setting the colums to 2
                        //Paragraph desc=new Paragraph(rs.getString("List of all "),font);
                        
                        DecimalFormat dec= new DecimalFormat("0.00");
                            
                        String sprice=rs.getString("selling_price");
                        String cprice=rs.getString("original_price");

                        double price, cost_px ;

                        if(sprice.contains(".")){
                            price=Double.valueOf(sprice+"000");
                        }else{
                            price=Double.valueOf(sprice+".000");
                        }

                        if(cprice.contains(".")){
                            cost_px=Double.valueOf(cprice+"000");
                        }else{
                            cost_px=Double.valueOf(cprice+".000");
                        }
                        
                        Paragraph para=new Paragraph(rs.getString("productname"),bodyFont);
                        Paragraph para2=new Paragraph(String.valueOf(dec.format(cost_px)),bodyFont);
                        Paragraph para3=new Paragraph(String.valueOf(dec.format(price)),bodyFont);
                        Paragraph para4=new Paragraph(rs.getString("qty_left"),bodyFont);
                        
                        table.addCell(para);
                        table.addCell(para2);
                        table.addCell(para3);
                        table.addCell(para4);
                        document.add(table);
                    }
                }else{
                    JOptionPane.showMessageDialog(null, "No data to show");
                }
            }
            
            document.close();//closing all opened documents
            JOptionPane.showMessageDialog(null, "Report saved");
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    //for key even codes for products table mouse click
    private void getsupplier(){
        try{
            int row=suppliers_TBL.getSelectedRow();
            String supplierNum=(suppliers_TBL.getModel().getValueAt(row, 2).toString());
            String sql="select * from supliers where suplier_contact=? ";
            pst=con.prepareStatement(sql);
            pst.setString(1, supplierNum);
            rs=pst.executeQuery();
            if(rs.next()){
                
                suppName.setText(rs.getString("suplier_name"));
                supAddress.setText(rs.getString("suplier_address"));
                supContact.setText(rs.getString("suplier_contact"));
                cotPerson.setText(rs.getString("contact_person"));
                totalAmt.setText(rs.getString("amount"));
                suppNotes.setText(rs.getString("note"));
                supPhone.setText(rs.getString("suplier_contact"));
                saveSupp.setText("Update");
            }
        }catch(NumberFormatException | SQLException ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
   
//for key even codes for products table mouse click
    private void getCustomer(){
       
        try{
            int row=custTbl.getSelectedRow();
            String custNum=(custTbl.getModel().getValueAt(row, 2).toString());
            String sql="select * from customer where contact=? ";
            pst=con.prepareStatement(sql);
            pst.setString(1, custNum);
            rs=pst.executeQuery();
            if(rs.next()){
                
                custname.setText(rs.getString("customer_name"));
                custAddress.setText(rs.getString("address"));
                custContact.setText(rs.getString("contact"));
                custProduct.setText(rs.getString("prod_name"));
                custAmt.setText(rs.getString("total"));
                custNote.setText(rs.getString("note"));
                payDate.setDateFormatString(rs.getString("expected_date"));
                custPhone.setText(rs.getString("contact"));
                saveCust.setText("Update");
            }
        }catch(NumberFormatException | SQLException ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }

    private void addSupplierKeyEvt(){
    
         if("".equals(custname.getText()) || "".equals(custAddress.getText())||
           "".equals(custContact.getText()) ||"".equals(custProduct.getText())||"".equals(custAmt.getText())
          ||"".equals(custNote.getText())){
           JOptionPane.showMessageDialog(null, "Fields cannot be empty");
       }else if("".equals(((JTextField)payDate.getDateEditor().getUiComponent()).getText())){
             JOptionPane.showMessageDialog(null, "Select due date");
        }else{
            if (JOptionPane.showConfirmDialog(null,
                "Do you want to save?", "Really Saving?",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE) == JOptionPane.YES_OPTION){

              addCustomer();//
           }
        }
    }
    
    
    private void addCustomer(){
        String dateD=(((JTextField)payDate.getDateEditor().getUiComponent()).getText());
        
        if("".equals(custname.getText()) || "".equals(custAddress.getText()) || "".equals(custContact.getText()) || 
                "".equals(custProduct.getText()) || "".equals(custAmt.getText()) ||"".equals(custNote.getText()) ||
                 "".equals(dateD)){
            JOptionPane.showMessageDialog(null, "Fields cannot be blank");
        }else{
            if("Save".equalsIgnoreCase(saveCust.getText())){
                try{
                    String add="insert into customer(customer_name, address, contact,"
                            + "prod_name, expected_date, note, total) values(?,?,?,?,?,?,?)";
                    pst=con.prepareStatement(add);
                    pst.setString(1, custname.getText());
                    pst.setString(2, custAddress.getText());
                    pst.setString(3, custContact.getText());
                    pst.setString(4, custProduct.getText());
                    pst.setString(5,((JTextField)payDate.getDateEditor().getUiComponent()).getText());
                    pst.setString(6, note.getText());
                    pst.setString(7, total.getText());
                    pst.execute();

                    JOptionPane.showMessageDialog(null, "Customer successfully added");
                    customers();
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }  
            }else{
                try{
                    String update="update customer set customer_name=?, address=?, contact=?,"
                            + " prod_name=?, expected_date=?, note=?, total=? where contact=?";
                    pst=con.prepareStatement(update);
                    pst.setString(1, suppName.getText());
                    pst.setString(2, supAddress.getText());
                    pst.setString(3, supContact.getText());
                    pst.setString(4, cotPerson.getText());
                    pst.setString(5, suppNotes.getText());
                    pst.setString(6, totalAmt.getText());
                    pst.setString(7, supPhone.getText());
                    pst.setString(8, custPhone.getText());
                    pst.execute();
                    JOptionPane.showMessageDialog(null, "Record updated successfully");
                    saveSupp.setText("Save");
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(null, ex);
                }
            }
        }
    }
    
    
    //getting daily amount and profit for accounts
    private void accountPer_Tran(){
        double totaLAmt=0, totProfit=0;
        int  rows = reportTracerTbl.getRowCount();
        for(int i = 0; i<rows; i++){
            totaLAmt +=( Double.parseDouble(reportTracerTbl.getValueAt(i, 3).toString())) ;
            totProfit +=( Double.parseDouble(reportTracerTbl.getValueAt(i, 4).toString())) ;
        }
        String myAmt=String.valueOf(totaLAmt);
        String myProfit=String.valueOf(totProfit);
        
        DecimalFormat dec= new DecimalFormat("0.00");
        
        double tranAmt, tranPrf ;
        
        if(myAmt.contains(".")){
            tranAmt=Double.valueOf(myAmt+"000");
        }else{
            tranAmt=Double.valueOf(myAmt+".000");
        }

        if(myProfit.contains(".")){
            tranPrf=Double.valueOf(myProfit+"000");
        }else{
            tranPrf=Double.valueOf(myProfit+".000");
        }
        
         
        totAmtLbl.setText("Amt Received: GHS"+String.valueOf(dec.format(tranAmt)));
        totProfitLbl.setText("Total Profit GHS"+String.valueOf(dec.format(tranPrf)));
        
        /*Font font = TotProfit.getFont();
        Map attributes = font.getAttributes();
             
        attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
        totAmtLbl.setFont(font.deriveFont(attributes));
        totProfitLbl.setFont(font.deriveFont(attributes));
        totAmtLbl.show();
        totProfitLbl.show();
        LBL.show();*/
    }
    
    //for sales Report panel
    private void allTransactions(){
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
        String current_date=String.valueOf(s.format(d));
        
        
        int use;
        try{
            String sqlQuery="select count(transaction_id) from sales where date=?";
            pst=con.prepareStatement(sqlQuery);
            pst.setString(1, current_date);
            rs=pst.executeQuery();
            if(rs.next()){
                String totID=rs.getString("count(transaction_id)");
                int totalID=Integer.parseInt(totID);
                if(totalID<=0){
                    use=1;
                }else{
                     try{
                        String query="select count(transaction_id) from sales where date=?";
                        pst=con.prepareStatement(query);
                        pst.setString(1, current_date);
                        rs=pst.executeQuery();
                        if(rs.next()){
                            String count=rs.getString("count(transaction_id)");
                            int counter=Integer.parseInt(count);

                            //setting table model to total number of transactions
                            DefaultTableModel dtm = (DefaultTableModel) reportTbl.getModel();
                            int rowcount=counter;
                            dtm.setRowCount(rowcount); // instead you can use your textfiled value here
                            reportTbl.setModel(dtm);

                            //setting data into the table
                            int i=0;
                            try{
                                String query2="select * from sales where date=?";
                                pst=con.prepareStatement(query2);
                                pst.setString(1, current_date);
                                rs=pst.executeQuery();
                                while(rs.next()){
                                    DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
                                    centerRenderer.setHorizontalAlignment( JLabel.CENTER );
                                    reportTbl.getColumnModel().getColumn(0).setCellRenderer(centerRenderer);
                                    reportTbl.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
                                    reportTbl.getColumnModel().getColumn(2).setCellRenderer(centerRenderer);
                                    reportTbl.getColumnModel().getColumn(3).setCellRenderer(centerRenderer);
                                    reportTbl.getColumnModel().getColumn(4).setCellRenderer(centerRenderer);
                                    reportTbl.getColumnModel().getColumn(5).setCellRenderer(centerRenderer);

                                    reportTbl.setDefaultRenderer(String.class, centerRenderer);
                                    
                                    DecimalFormat dec= new DecimalFormat("0.00");
                                    
                                    String tran_amt=rs.getString("amount");
                                    String tran_bal=rs.getString("balance");
                                    String tran_prf=rs.getString("profit");

                                    double tranAmt,tranBal, tranPrf ;

                                    if(tran_amt.contains(".")){
                                        tranAmt=Double.valueOf(tran_amt+"000");
                                    }else{
                                        tranAmt=Double.valueOf(tran_amt+".000");
                                    }

                                    if(tran_bal.contains(".")){
                                        tranBal=Double.valueOf(tran_bal+"000");
                                    }else{
                                        tranBal=Double.valueOf(tran_bal+".000");
                                    }

                                    if(tran_prf.contains(".")){
                                        tranPrf=Double.valueOf(tran_prf+"000");
                                    }else{
                                        tranPrf=Double.valueOf(tran_prf+".000");
                                    }
                                    
                                    
                                    
                                    reportTbl.setValueAt(rs.getString("invoice_number"), i, 0);
                                    reportTbl.setValueAt(String.valueOf(dec.format(tranAmt)), i, 1);
                                    reportTbl.setValueAt(String.valueOf(dec.format(tranBal)), i, 2);
                                    reportTbl.setValueAt(String.valueOf(dec.format(tranPrf)), i, 3);
                                    reportTbl.setValueAt(rs.getString("date"), i, 4);
                                    reportTbl.setValueAt(rs.getString("userid"), i, 5);
                                    i++;
                                }
                                totalProfit();
                                totalamt();
                            }catch(Exception ex){
                                JOptionPane.showMessageDialog(null, ex);
                            }
                        }
                    }catch(Exception ex){
                        JOptionPane.showMessageDialog(null, ex);
                    }
                }
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    //Getting the profit per day
    private void totalProfit(){
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
        String current_date=String.valueOf(s.format(d));

         try{
            String query="select sum(profit) from sales where date=?";
            pst=con.prepareStatement(query);
            pst.setString(1, current_date);
            rs=pst.executeQuery();
            if(rs.next()){
                DecimalFormat dec= new DecimalFormat("0.00");
                
                String totalPFT=rs.getString("sum(profit)");
                double prf= Double.valueOf(totalPFT);
                double profit;
                if(prf>0){
                    if(totalPFT.contains(".")){
                        profit=Double.valueOf(totalPFT+"000");
                    }else{
                        profit=Double.valueOf(totalPFT+".000");
                    }
                    
                    TotProfit.setText("GHS"+String.valueOf(dec.format(profit)));
                }else{
                     TotProfit.setText("GHS"+0.00);
                }
                /*Font font = TotProfit.getFont();
                Map attributes = font.getAttributes();
                attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
                TotProfit.setFont(font.deriveFont(attributes));*/
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
    //Getting the profit per day
    private void totalamt(){
        Date d = new Date();
        SimpleDateFormat s = new SimpleDateFormat("yyy-MM-dd");
        String current_date=String.valueOf(s.format(d));

        try{
            String query="select sum(amount) from sales where date=?";
            pst=con.prepareStatement(query);
            pst.setString(1, current_date);
            rs=pst.executeQuery();
            if(rs.next()){
                DecimalFormat dec= new DecimalFormat("0.00");
                
                String totAMOUNT=rs.getString("sum(amount)");
                Float prf=Float.valueOf(totAMOUNT);
                double amount;
                if(prf>0){
                    
                    if(totAMOUNT.contains(".")){
                        amount=Double.valueOf(totAMOUNT+"000");
                    }else{
                        amount=Double.valueOf(totAMOUNT+".000");
                    }
                    TotAmt.setText("GHS"+ String.valueOf(dec.format(amount)));
                    
                }else{
                    TotAmt.setText("GHS"+ 0.00);
                }
              /*Font font = TotAmt.getFont();
               Map attributes = font.getAttributes();
               attributes.put(TextAttribute.UNDERLINE, TextAttribute.UNDERLINE_ON);
               TotAmt.setFont(font.deriveFont(attributes));*/
            }
        }catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    
    }
    
}
