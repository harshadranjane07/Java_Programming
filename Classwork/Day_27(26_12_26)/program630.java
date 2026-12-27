package Packer_Unpacker;
import java.io.*;
class program630 
{
    public static void main(String A[])
    {
        File fobj = new File("PPA.txt");
        if(fobj.exists() == true)
        {
            System.out.println("File is Present in Current Directory");
        }
        else
        {
            System.out.println("There is No such File");
        }
         

    }    
}
