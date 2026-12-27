package Packer_Unpacker;
import java.io.*;
class program629 
{
    public static void main(String A[])
    {
        File fobj = new File("demo.txt");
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
