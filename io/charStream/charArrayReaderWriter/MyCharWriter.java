package charStream.charArrayReaderWriter;
import java.io.*;

public class MyCharWriter {
    public static void main(String args[])throws IOException{
        CharArrayWriter fw = new CharArrayWriter();
        String s ="india is a good country ssss";
        char ch[] = s.toCharArray();
        for(int i=0;i<ch.length; i++){
            fw.write(ch[i]); //fw.write(ch)
        }
        //fw.writeTo(Writer t)
        fw.writeTo(new FileWriter("temp.txt"));
        System.out.println(fw.toString());
        char z[]=fw.toCharArray();
        CharArrayReader fr =new CharArrayReader(z);
        int i=0;
        while ((i=fr.read()) !=-1) {
            System.out.println((char)i);
        }
    }
}
