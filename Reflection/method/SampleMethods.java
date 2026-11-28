package Reflection.method;
import java.lang.reflect.*;
import java.awt.*;

public class SampleMethods {
    public static void printMethods(Object o){
        Class c=o.getClass();
        Method m[]=c.getMethods();
        for(int i=0;i<m.length;i++){
            System.out.print(m[i].getReturnType().getName());
            System.out.print(" "+m[i].getName());
            System.out.print("(");
            Class type[]=m[i].getParameterTypes();
            for(int k=0;k<type.length;k++){
                System.out.print(type[k].getName()+",");
            }
            System.out.print(" ) ");
            System.out.println(" ");
        }
    }
    public static void main(String s[]){
        String t=new String("ss");
        printMethods(t);
    }
}
/*
boolean equals(java.lang.Object, )  
int length( )  
java.lang.String toString( )  
int hashCode( )  
void getChars(int,int,[C,int, )  
int compareTo(java.lang.String, )  
int compareTo(java.lang.Object, )  
int indexOf(int, )  
int indexOf(java.lang.String, )  
int indexOf(java.lang.String,int, )  
int indexOf(int,int, )  
java.lang.String valueOf(int, )  
java.lang.String valueOf([C, )  
java.lang.String valueOf(java.lang.Object, )  
java.lang.String valueOf(boolean, )  
java.lang.String valueOf([C,int,int, )  
java.lang.String valueOf(char, )  
java.lang.String valueOf(double, )  
java.lang.String valueOf(float, )  
java.lang.String valueOf(long, )  
char charAt(int, )  
int codePointAt(int, )  
int codePointBefore(int, )  
int codePointCount(int,int, )  
int offsetByCodePoints(int,int, )  
[B getBytes(java.nio.charset.Charset, )  
[B getBytes(java.lang.String, )  
void getBytes(int,int,[B,int, )  
[B getBytes( )  
boolean contentEquals(java.lang.CharSequence, )  
boolean contentEquals(java.lang.StringBuffer, )  
boolean regionMatches(boolean,int,java.lang.String,int,int, )  
boolean regionMatches(int,java.lang.String,int,int, )  
boolean startsWith(java.lang.String,int, )  
boolean startsWith(java.lang.String, )  
int lastIndexOf(java.lang.String, )  
int lastIndexOf(java.lang.String,int, )  
int lastIndexOf(int,int, )  
int lastIndexOf(int, )  
java.lang.String substring(int,int, )  
java.lang.String substring(int, )  
boolean isEmpty( )  
java.lang.String replace(char,char, )  
java.lang.String replace(java.lang.CharSequence,java.lang.CharSequence, )  
boolean matches(java.lang.String, )  
java.lang.String replaceFirst(java.lang.String,java.lang.String, )  
java.lang.String replaceAll(java.lang.String,java.lang.String, )  
[Ljava.lang.String; split(java.lang.String, )  
[Ljava.lang.String; split(java.lang.String,int, )  
java.lang.String join(java.lang.CharSequence,[Ljava.lang.CharSequence;, )  
java.lang.String join(java.lang.CharSequence,java.lang.Iterable, )  
java.lang.String toLowerCase( )  
java.lang.String toLowerCase(java.util.Locale, )  
java.lang.String toUpperCase( )  
java.lang.String toUpperCase(java.util.Locale, )  
java.lang.String trim( )  
java.lang.String strip( )  
java.lang.String stripLeading( )  
java.lang.String stripTrailing( )  
java.util.stream.Stream lines( )  
java.lang.String repeat(int, )  
boolean isBlank( )  
[C toCharArray( )  
java.lang.String format(java.lang.String,[Ljava.lang.Object;, )  
java.lang.String format(java.util.Locale,java.lang.String,[Ljava.lang.Object;, )  
java.lang.Object resolveConstantDesc(java.lang.invoke.MethodHandles$Lookup, )  
java.lang.String resolveConstantDesc(java.lang.invoke.MethodHandles$Lookup, )  
java.util.stream.IntStream codePoints( )  
boolean equalsIgnoreCase(java.lang.String, )  
int compareToIgnoreCase(java.lang.String, )  
boolean endsWith(java.lang.String, )  
java.lang.CharSequence subSequence(int,int, )  
java.lang.String concat(java.lang.String, )  
boolean contains(java.lang.CharSequence, )  
java.lang.String indent(int, )  
java.lang.String stripIndent( )  
java.lang.String translateEscapes( )  
java.util.stream.IntStream chars( )  
java.lang.Object transform(java.util.function.Function, )  
java.lang.String formatted([Ljava.lang.Object;, )  
java.lang.String copyValueOf([C,int,int, )  
java.lang.String copyValueOf([C, )  
java.lang.String intern( )  
java.util.Optional describeConstable( )  
void wait(long,int, )  
void wait( )  
void wait(long, )  
java.lang.Class getClass( )  
void notify( )  
void notifyAll( ) 
 */
