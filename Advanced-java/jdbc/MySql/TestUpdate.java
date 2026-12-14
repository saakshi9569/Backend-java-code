import java.sql.*;
import java.util.*;
public class TestUpdate{
    public static void main(String []args){
        try {
            Driver d=new com.mysql.cj.jdbc.Driver();
            Properties dbProp = new Properties();
            dbProp.put("user","root");
            dbProp.put("password","password");
            Connection c=d.connect("jdbc:mysql://localhost:3306/jdbc",dbProp);
            String z="bmwx4";
            String t4="10004";
            Statement s = c.createStatement();
            int z1 = s.executeUpdate("UPDATE emp101 SET pass='"+z+"' WHERE name='"+t4+"'");
            System.out.println(z1);
            ResultSet result1 = s.executeQuery("SELECT * FROM emp101 WHERE name='"+t4+"'");
            while(result1.next()){
                System.out.println(result1.getString(1));
                System.out.println(result1.getString(2));
            }
        } catch(SQLException e){
            System.out.println(e);
        }catch (Exception i) {
            System.out.println(i);
        }
    }
}
/*
2
10004
bmwx4
10004
bmwx4
*/
