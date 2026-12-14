//create table emp101(name varchar2(100), pass varchar2(100));
//insert into emp101 values('lalu','rabari');

import java.sql.*;
public class TestRetrieve {
    public static void main(String []ss){
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/jdbc","root","password");
            Statement s = c.createStatement();
            ResultSet result1 = s.executeQuery("SELECT * FROM emp101");
            while (result1.next()) {
                System.out.println(result1.getString("name")+ "="+ result1.getString(2));
            }
        } catch(SQLException e){
            System.out.println(e);
        } catch (Exception i) {
            System.out.println(i);
        }
    }
}
/*
lalu=rabari
10004=hector
10004=hector
 */
