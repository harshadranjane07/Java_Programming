package Packer_Unpacker;
import java.io.*;
import java.util.*;
class program638
{
    public static void main(String A[]) throws Exception
    {   
        
        Scanner scanner = null;
        String FileName = null;
        File fobj = null;


        scanner = new Scanner(System.in);
        
        System.out.println("Enter the File Name : ");
        FileName = scanner.nextLine();

        fobj = new File(FileName);
        if(fobj.exists())
        {
            System.out.println("File is already present");
        }
        else
        {
            fobj.createNewFile();
            System.out.println("File gets successfully created");
        }


         

    }    
}
