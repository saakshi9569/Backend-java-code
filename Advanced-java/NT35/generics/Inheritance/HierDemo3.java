class Gen<T>
{
    T ob;
    Gen(T o){
        ob=o;
    }
    //Return ob
    T getob(){
        return ob;
    }
}
//A subclass of GEn
class Gen2<T> extends Gen<T> {
    Gen2(T o){
        super(o);
    }
}
public class HierDemo3
{
    public static void main(String args[]){
        //Create a Gen object for Integers.
        Gen<Integer> iOb= new Gen<Integer>(88);
        //CReate a Gen2 object for Integers
        Gen2<Integer> iOb2 = new Gen2<Integer>(99); 
        //CReate a GEn2 object for Strings
        Gen2<String> strOb2= new Gen2<String>("Generic Test");
        if(iOb2 instanceof Gen2<?>)
            System.out.println("iOb2 is instance of Gen2" );
        if(iOb2 instanceof Gen<?>)
            System.out.println("iOb2 is instance of Gen" );
        System.out.println();
        if(strOb2 instanceof Gen2<?>)
            System.out.println("strOb2 is instance of Gen2" );
        if(strOb2 instanceof Gen<?>)
            System.out.println("strOb2 is instance of Gen" );
        System.out.println();
        //See if iOb is an instance of Gen2, which its not.
        if(iOb instanceof Gen2<?>)
            System.out.println("iOb is instance of Gen2" );
        if(iOb instanceof Gen<?>)
            System.out.println("iOb is instance of Gen" );

        //The following can't be compiled because generic type info does not exist at runtime
        if(iOb2 instanceof Gen<Integer>)
            System.out.println("iOb2 is instance of Gen2<Integer>");

    }
}
/*
iOb2 is instance of Gen2
iOb2 is instance of Gen

strOb2 is instance of Gen2
strOb2 is instance of Gen

iOb is instance of Gen
iOb2 is instance of Gen2<Integer>
 */