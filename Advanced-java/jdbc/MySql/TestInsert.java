import java.sql.*;
public class TestInsert {
    public static void main(String []ss) {
        try {
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","password");
            String t1 = "10004";
            String t2 = "hector";
            Statement s = c.createStatement();
            int x=s.executeUpdate("INSERT INTO emp101 VALUES('"+t1+"','"+t2+"')");
            System.out.println(x);
            ResultSet result1 = s.executeQuery("SELECT * FROM emp101");
            while (result1.next()) {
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
1
lalu
rabari
10004
hector
10004
*/
