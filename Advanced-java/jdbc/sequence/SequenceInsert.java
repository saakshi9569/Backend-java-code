// package jdbc.sequence;
import java.sql.*;
import java.io.*;

public class SequenceInsert {
    public static void main(String args[])
    {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c =DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","password");
            Statement s = c.createStatement();
            s.executeUpdate("INSERT INTO emp22 VALUES ()");
            s.close();
        } catch (Exception e) {
            // TODO: handle exception
            System.out.println(e);
        }
    }
}
