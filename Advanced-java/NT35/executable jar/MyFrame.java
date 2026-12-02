import java.awt.*;
import javax.swing.*;
class MyFrame{
   MyFrame(){
       JFrame f=new JFrame("dd");
       f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       f.setSize(400,400);
       f.setVisible(true);
   }
   public static void main(String s[]){
       new MyFrame();
       System.out.println("aaa");
   }
}
//jar cvfm t.jar my.mf *.class
//only Swing/Awt Based classes can be executed via executable jar file


/*
 jar cvfm t.jar my.mf *.class
 o/p----
added manifest
adding: MyFrame.class(in = 622) (out= 425)(deflated 31%)
*/

/*
# Create an executable JAR file using a manifest and all compiled class files
jar cvfm t.jar my.mf *.class

# Display the contents of the JAR file
jar tf t.jar

# Execute the JAR file
java -jar t.jar
*/
