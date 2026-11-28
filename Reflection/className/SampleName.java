import java.lang.reflect.*;
import java.awt.*;

class SampleName{

    public static void printName(Object o){
        Class c=o.getClass();
        System.out.println(c.getName());
    }

    public static void printName(String s){
        try{
            Class c=Class.forName(s);
            System.out.println(c.getName());
            StringBuffer sb=(StringBuffer)c.newInstance();
            System.out.println(sb.length());//by default it is 0
            System.out.println(sb.capacity());//by default it is 16
        }catch(Exception e){
            System.out.println(e);
        }
    }

    public static void printName1(String s){
        try {
            Class c=Class.forName(s);
            System.out.println(c.getName());
            Temp sb=(Temp)c.newInstance();
            sb.show();
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String s[]){
        Button b=new Button("hh");
        printName(b);
        // printName("java.lang.StringBuffer");
        printName("java.awt.Frame");
        printName("Temp");
        Class c=java.lang.Thread.class;
        System.out.println(c.getName());
    }
}

class Temp{
    Temp(int x){
        System.out.println("Default constructor");
    }
    // Temp(){
    //     System.out.println("Default constructor");
    // }
    void show(){
        System.out.println("creation of object via reflection");
    }
}

/*
case 1: default constructor 
java.awt.Button
java.lang.StringBuffer
0
16
Temp
Default constructor
java.lang.ClassCastException: class Temp cannot be cast to class java.lang.StringBuffer (Temp is in unnamed module of loader 'app'; java.lang.StringBuffer is in module java.base of loader 'bootstrap')
java.lang.Thread

case 2: parameterized Constructor

java.awt.Button
java.awt.Frame
java.lang.ClassCastException: class java.awt.Frame cannot be cast to class java.lang.StringBuffer (java.awt.Frame is in module java.desktop of loader 'bootstrap'; java.lang.StringBuffer is in module java.base of loader 'bootstrap')
Temp
java.lang.InstantiationException: Temp
java.lang.Thread

 */