class MyAssertion{
   public static void main(String s[]){
      assert s[0].equals("india"):"error  tu pagal hai";
      System.out.println("ok");
   }
}
//use java -ea switch to enable assertion
//use java -da switch to disable assertion

/*
disable assertion
ok
-------------------------------------------------------------------------------
-------------------------------------------------------------------------------
enble assertion

java -ea MyAssertion india
ok
-------------------------------------------------------------------------------
java -ea MyAssertion indiaiiiii
Exception in thread "main" java.lang.AssertionError: error  tu pagal hai
	at MyAssertion.main(MyAssertion.java:3)

*/
