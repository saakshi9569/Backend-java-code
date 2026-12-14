import java.sql.*;

public class TestInsert1
{
    public static void main(String ss[])
    {
        try {
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","password");
            String t1 = "MGHector";
            int t2= 1003;
            Statement s = c.createStatement();
            s.executeUpdate("DROP TABLE IF EXISTS emp55");
            s.executeUpdate("CREATE TABLE emp55(name VARCHAR(10), id INT)");
            int x=s.executeUpdate("INSERT INTO emp55 VALUES('"+t1+"',"+t2+")");
            System.out.println(x);
            ResultSet result=s.executeQuery("SELECT * FROM emp55");
            while( result.next()){
                System.out.println(result.getString(1));
                System.out.println(result.getString(2));
            }
        }catch(SQLException e){
            System.out.println(e);
        } catch (Exception i) {
            System.out.println(i);

        }
    }
}
/*
1
MGHector
1003
*/
