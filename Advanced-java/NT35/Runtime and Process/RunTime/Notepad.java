class Notepad{
   public static void main(String[] args){
      Runtime rt=Runtime.getRuntime();
      try{
         //rt.exec("notepad.exe");//windows
         //For ubantu OS
         rt.exec("gnome-text-editor");
         rt.exec("gnome-calculator");
         rt.exec("google-chrome");
      }catch(Exception e){
         System.out.println(e);
         System.out.println("hello");
      }
   }
}
