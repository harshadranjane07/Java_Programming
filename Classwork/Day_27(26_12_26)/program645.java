package Packer_Unpacker;
import java.io.*;
import java.util.*;
class program645
{
    public static void main(String A[]) throws Exception
    {   
        
        Scanner scanner = null;
        String FileName = null;
        File fobj = null;
        FileOutputStream foobj = null;


        scanner = new Scanner(System.in);
        
        System.out.println("Enter the File Name : ");
        FileName = scanner.nextLine();

        fobj = new File(FileName);
        if(fobj.exists())
        {
            foobj = new FileOutputStream(fobj);    
            foobj.write("Hello");  //Error
            foobj.close();
        }
        else
        {
             
            System.out.println("File gets successfully created");
        }


         

    }    
}
