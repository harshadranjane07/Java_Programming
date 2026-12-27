package Packer_Unpacker;
import java.io.*;
class program637
{
    public static void main(String A[]) // throws Exception
    {   
        try
        {
            File fobj = new File("demo.txt");  
           
            fobj.createNewFile();
        }
        catch(IOException iobj)    
        {
            System.out.println("Eception occured : "+iobj);
        }
        catch(Exception eobj)    
        {
            System.out.println("Eception occured : "+eobj);  
        }
           
         

    }    
}
