// package jdbc.sequence;
import java.sql.*;
import java.io.*;

public class SequenceCreate {
    public static void main(String args[])
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c =DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","password");
            Statement s = c.createStatement();
            // s.executeUpdate("CREATE SEQUENCE seq7 START WITH 100 INCREMENT BY 1;");
            s.executeUpdate("DROP TABLE IF EXISTS emp22");
            s.executeUpdate(
                "CREATE TABLE emp22 (" +
                "id INT AUTO_INCREMENT PRIMARY KEY)"
            );
            s.executeUpdate(
                "ALTER TABLE emp22 AUTO_INCREMENT = 100"
            );
            s.executeUpdate("INSERT INTO emp22 VALUES (100)");
            s.close();
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e);
        }
    }
}
