import java.io.*;
import java.util.*;
class program681
{
    public static void main(String A[]) throws Exception
    {   
        String FolderName = "Demo";
        File fobj = new File(FolderName);

        if(fobj.exists() && fobj.isDirectory())
        {
            System.err.println("Folder is Present");
        }
        else
        {
            System.out.println("There is No such folder");
        }
            



        


        
         
         
    }    
}
