import java.io.*;
import java.util.*;
class program675
{
    public static void main(String A[]) throws Exception
    {


        File fobj = new File("Pune.txt");
        FileOutputStream foobj = null;
        if(!fobj.exists())
        {
            fobj.createNewFile();
        }
        
         

        foobj = new FileOutputStream(fobj);

        foobj.write("Jay Ganesh...".getBytes());

        foobj.close();





        
         
         
    }    
}
