package Reflection.constructor;
import  java.lang.reflect.*;
import java.awt.*;

public class SampleConstructor {
    public static void printConstructor(Object o){
        Class c=o.getClass();
        Constructor cs[]=c.getConstructors();
        for(int i=0;i<cs.length;i++){
            System.out.println(c.getName()+" ( ");
            Class type[]=cs[i].getParameterTypes();
            for(int k=0;k<type.length;k++){
                System.out.println(type[k].getName()+",");
            }
            System.out.print(" ) ");
            System.out.println(" ");
        }
    }
    public static void main(String s[]){
        Thread t=new Thread("ss");
        String s1=new String("hh");
        printConstructor(t);
    }
}

/*
java.lang.Thread ( 
java.lang.ThreadGroup,
java.lang.Runnable,
 )  
java.lang.Thread ( 
java.lang.String,
 )  
java.lang.Thread ( 
java.lang.Runnable,
 )  
java.lang.Thread ( 
 )  
java.lang.Thread ( 
java.lang.ThreadGroup,
java.lang.Runnable,
java.lang.String,
long,
boolean,
 )  
java.lang.Thread ( 
java.lang.ThreadGroup,
java.lang.Runnable,
java.lang.String,
long,
 )  
java.lang.Thread ( 
java.lang.ThreadGroup,
java.lang.Runnable,
java.lang.String,
 )  
java.lang.Thread ( 
java.lang.Runnable,
java.lang.String,
 )  
java.lang.Thread ( 
java.lang.ThreadGroup,
java.lang.String,
 )  
 */
