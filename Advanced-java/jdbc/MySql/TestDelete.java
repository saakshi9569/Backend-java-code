import java.sql.*;
import java.util.*;
class TestDelete{
    public static void main(String args[]){
        try {
            System.setProperty("jdbc.drivers", "com.mysql.cj.jdbc.Driver");
            Properties dbProp = new Properties();
            dbProp.put("user","root");
            dbProp.put("password","password");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc",dbProp);
            String t5 = "10004";
            Statement s = c.createStatement();
            int a = s.executeUpdate("DELETE FROM emp101 WHERE name ='"+t5+"'");
            System.out.println(a);
            ResultSet result1 = s.executeQuery("SELECT * FROM emp101");
            while(result1.next()){
                System.out.println(result1.getString(1));
                System.out.println(result1.getString(2));
            }
        } catch(SQLException e){
            System.out.println(e);
        } catch (Exception i) {
            System.out.println(i);
        }
    }
}
/*
2
lalu
rabari
*/
