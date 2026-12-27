package Packer_Unpacker;
import java.io.*;
class program636 
{
    public static void main(String A[]) // throws Exception
    {   
        try
        {
            File fobj = new File("PPA.txt");  
           
            fobj.createNewFile();
        }
        catch(IOException iobj)   //Specific catch
        {
            System.out.println("Eception occured : "+iobj);
        }
        catch(Exception eobj)   //Generic catch
        {
            System.out.println("Eception occured : "+eobj);  
        }
           
         

    }    
}
