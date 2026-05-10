package pos.system;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
public class DBConnectionFactory {
    private static DBConnectionFactory instance = new DBConnectionFactory();
    private static final String USER = "root";
    private static final String PASSWORD = "";
    private static final String DRIVER = "com.mysql.jdbc.Driver";
    private static final String DATABASENAME = "salesmanager";
    private static final String DB_URL = "jdbc:mysql://localhost:3306/" + DATABASENAME;

    DBConnectionFactory() {
        try {
            Class.forName(DRIVER).newInstance();
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException ex) {
            Logger.getLogger(DBConnectionFactory.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    Connection createConnection() {
        Connection conn = null;
        try {
            conn=   DriverManager.getConnection(DB_URL, USER, PASSWORD);
            
            //checking connection was success
            if(conn==null){
               JOptionPane.showMessageDialog(null, "System down, try later");
            }else{
              //JOptionPane.showMessageDialog(null, "Success");
            }
            
            
        } catch (SQLException ex) {
            Logger.getLogger(DBConnectionFactory.class.getName()).log(Level.SEVERE, null, ex);
        }
        return conn;
    }

    public static Connection getDBConnect() {
        if (instance == null) {
            instance = new DBConnectionFactory();
        }
        return instance.createConnection();
    }
}
