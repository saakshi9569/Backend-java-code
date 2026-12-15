import java.sql.*;
import java.io.*;
class Oracle
{
    public static void main(String []ss){
        try{
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection c = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","root","password");
            int t1 = 123;
            String t2 = "lalu";
            Statement s = c.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
            s.executeUpdate("drop table emp66");
            s.executeUpdate("create table emp66(id number, name varchar(20))");
            s.close();
            PreparedStatement ps = c.prepareStatement("insert into emp66 values")
        }
    }
}
