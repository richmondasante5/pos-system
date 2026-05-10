
package pos.system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;


public class POSSYSTEM {

   
    public static void main(String[] args) {
        Connection con;
       ResultSet rs;
       PreparedStatement pst;
       con=DBConnectionFactory.getDBConnect();
        try{
            String query="select count(id) from settings";
            pst=con.prepareStatement(query);
            rs=pst.executeQuery();
            if(rs.next()){
                String counter=rs.getString("count(id)");
                int cnt=Integer.parseInt(counter);
                if(cnt<=0){
                    AddBusiness name= new AddBusiness();
                    name.setVisible(true);
                }else{
                    String query1="select count(id) from user";
                    pst=con.prepareStatement(query1);
                    rs=pst.executeQuery();
                    if(rs.next()){
                        int i=Integer.parseInt(rs.getString("count(id)"));
                        if(i<1){
                            AdminRegistration admin= new AdminRegistration();
                            admin.setVisible(true);
                        }else{
                            UserLogin log= new UserLogin();
                            log.setVisible(true);
                        }
                    }
                }
            }
        } catch(Exception ex){
            JOptionPane.showMessageDialog(null, ex);
        }
    }
    
     private static void company(){
       
    }
    
}
