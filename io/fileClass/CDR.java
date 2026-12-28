package fileClass;
import java.io.File;
//create Delete Rename

public class CDR {
    public static void main(String args[])throws Exception
    {
        File newFile = new File("my_new_file.txt");
        printFileDetails(newFile);
        //Create a new File
        boolean fileCreated = newFile.createNewFile();
        if(!fileCreated){
            System.out.println(newFile + "could not be created");
        }
    }
}
