import java.io.*;
import java.util.*;
class program682
{
    public static void main(String A[]) throws Exception
    {   
        String FolderName = "Demo";
        File fobj = new File(FolderName);

        if(fobj.exists() && fobj.isDirectory())
        {
            System.err.println("Folder is Present");

            File fArr[] = fobj.listFiles();

            System.out.println("Number of files in the Folder : "+fArr.length);
            for(int i =0;i<fArr.length;i++)
            {
                System.out.println("FileName : "+fArr[i].getName()+"File size: "+fArr[i].length());


            }


            
        }
        else
        {
            System.out.println("There is No such folder");
        }
            



        


        
         
         
    }    
}
