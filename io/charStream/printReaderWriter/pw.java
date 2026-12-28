package charStream.printReaderWriter;
import java.io.*;

public class pw {
    public static void main(String s1[])throws IOException {
        PrintWriter pw = new PrintWriter(new FileWriter("abc1.txt"));
        pw.println("hello");
        pw.println("hey");
        pw.close();
        System.out.println("File CReated");
    }
}
//PrintWriter(Writer t);
