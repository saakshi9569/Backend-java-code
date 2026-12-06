class Gen<T>{
   T ob;
   int z;
   Gen(T o, int z){
       ob = o;
       this.z=z;
   }
   T getob(){
       System.out.println("value of z= "+z);
       return ob;
   }
   void showType(){
       Class c=ob.getClass();
       System.out.println("Type of T is " +c.getName());
   }
}
public class GenDemo{
   public static void main(String args[]){
       Gen<Integer> iOb = new Gen<Integer>(98,100);
       iOb.showType();
       int v =iOb.getob();
       System.out.println("value: " +v);
       System.out.println();
       Gen<String> strObj = new Gen<>("Generics Test1", 200);
       //Gen<String> strObj = new Gen<String>("Generics Test",200); //Before java 8 <String> both sides
       strObj.showType();
       String str = strObj.getob();
       System.out.println("value: "+str);
       Emp e1=new Emp();
       Gen<Emp> eOb=new Gen<Emp>(e1,300);
       eOb.showType();
       Emp e2= eOb.getob();
       System.out.println("value: " + e2.x);
       //iOb = strOb;
   }
}
class Emp{
   int x=200;
}
/*
Type of T is java.lang.Integer
value of z= 100
value: 98

Type of T is java.lang.String
value of z= 200
value: Generics Test1
Type of T is Emp
value of z= 300
value: 200

*/
