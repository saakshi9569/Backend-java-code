package ByteStream.DataIOStream;
import java.io.*;

public class DataStream2 {
    public static void main(String s1[])throws IOException
    {
        DataInputStream din = new DataInputStream(System.in);
        FileOutputStream fout = new FileOutputStream("appsquadz4.txt");
        PrintStream dout = new PrintStream(fout);
        String s=" ";
        while (!s.equals("stop")) {
            s = din.readLine();
            dout.println();
        }
        din.close();
        dout.close();
    }
}
