package Packer_Unpacker;
import java.io.*;
import java.util.*;
class program644
{
    public static void main(String A[]) throws Exception
    {   
        
         
        FileReader  fobj = new FileReader("python.txt");
        char Arr[] = new char[20];

        fobj.read(Arr,0,10);

        System.out.println(Arr);
         
        fobj.close(); 
           

         

         

    }    
}
