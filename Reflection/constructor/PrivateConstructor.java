package Reflection.constructor;
import java.lang.reflect.Constructor;

class Temp{
    private Temp(){
        System.out.println("Default Constructor");
    }
    void show(){
        System.out.println("show");
    }
    private Temp(int x){
        System.out.println(x+" via parameter Constructor");
    }
}
public class PrivateConstructor {
    public static void main(String args[]){
        try {
            //Temp t1=new Temp(10);
            Class c1=Temp.class;
            // Default constructor
            Constructor c=c1.getDeclaredConstructor();
            c.setAccessible(true);//solution
            Temp t1=(Temp)c.newInstance();
            t1.show();
            // Parameterized constructor
            Constructor c2=c1.getDeclaredConstructor(int.class);
            c2.setAccessible(true);//solution
            Temp t2=(Temp)c2.newInstance(10);
            t2.show();

        } catch (Exception e) {
            // TODO: handle exception
        }
    }
}
/*
Default Constructor
show
10 via parameter Constructor
show
 */
