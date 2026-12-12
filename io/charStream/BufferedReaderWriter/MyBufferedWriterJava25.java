import java.io.*;
class MyBufferedWriter
{
    public static void main(String s1[])throws IOException
    {
        FileWriter fw = new FileWriter("abc.txt");
        PrintWriter pw = new PrintWriter(fw);
        String s=" ";
        while (!s.equals("stop")) {
            //s=IO.readIn();
            s = IO.readln("Enter the value");
            pw.println(s);
        }
        fw.close();
    }
}
class MyBufferedReader
{
    public static void main(String s1[])throws IOException
    {
        FileReader fr = new FileReader("abc.txt");
        BufferedReader br=new BufferedReader(fr);
        String s =" ";
        while (s!=null) {
            s=br.readLine();
            if(s!=null)
            {
                System.out.println(s);
            }
        }
    }
}