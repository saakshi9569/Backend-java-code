package Scanner;
import java.io.FileInputStream;
import java.util.Scanner;

public class CreateTable {
    public static void main(String s[])
    {
        try{
            //FileINputsTream fin = FileINputSTream("tables_sql.txt");
            FileInputStream fin = new FileInputStream("lalu.txt");
            Scanner sc =new Scanner(fin);
            sc.useDelimiter("/");
            String name = " ";
            while (sc.hasNext()) {
                name = sc.next();
                System.out.println(name);
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
