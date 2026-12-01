package Reflection.method;
import java.lang.reflect.Method;

public class GetMethods {
    private double div(int numberA, int numberB){
        return numberA/numberB;
    }
}
class Main{
    public static void main(String[] args) throws Exception{
        GetMethods m1=new GetMethods();
        Class clazz=m1.getClass();
        // m1.div(10,10); //error
        // Method method = clazz.getMethod("div", new Class[]{int.class,int.class}); //old way
        Method method=clazz.getDeclaredMethod("div", int.class, int.class);
        method.setAccessible(true);
        System.out.println("Method name: "+method.getName());
        Double z=(Double)method.invoke(m1,10,5);
        System.out.println(z.doubleValue());
    }
}

/*
Reflection.method.Main
Method name: div
2.0
*/
