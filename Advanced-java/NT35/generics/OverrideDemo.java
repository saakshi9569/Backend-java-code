class Gen<T>{
    T ob;
    //Pass the constructor a reference to an object of Type T
    Gen(T o){
        ob=o;
    }
    //REturn ob
    T getob(){
        System.out.println("Gen's getob(): ");
        return ob;
    }
}
//A subclass of gen that overrides getob()
class Gen2<T> extends Gen<T>{
    Gen2(T o){
        super(o);
    }
    //Override getob()
    T getob(){
        System.out.print("Gen2's getob(): ");
        return ob;
    }
}
public class OverrideDemo{
    public static void main(String args[]){
        //Create a GEn object for Integers
        Gen<Integer> iOb= new Gen<Integer>(88);
        //Create a gen2 object for INtegers.
        Gen2<Integer> iOb2 = new Gen2<Integer>(99);
        //Create a Gen2 object for Strings.
        Gen2<String> strOb2 = new Gen2<String>("Generics Test");
        System.out.println(iOb.getob());
        System.out.println(iOb2.getob());
        System.out.println(strOb2.getob());
    }
}
/*
Gen's getob(): 
88
Gen2's getob(): 99
Gen2's getob(): Generics Test
 */
