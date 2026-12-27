import java.io.*;
import java.util.*;
class program677
{
    public static void main(String A[]) throws Exception
    {   
        File SrcFile = null, DestFile = null;
        FileInputStream fiobj = null;
        FileOutputStream foobj = null;
        Scanner scanner = null;
        String SrcFileName = null, DestFileName = null;
        byte Buffer[] = new byte[1000];
        int iRet = 0;


        scanner = new Scanner(System.in);
         

        System.out.println("Enter the name of source file : ");
        SrcFileName = scanner.nextLine();

        System.out.println("Enter the name of destination file : ");
        DestFileName = scanner.nextLine();

        SrcFile = new File(SrcFileName);
        DestFile = new File(DestFileName);

        fiobj = new FileInputStream(SrcFile);
        foobj = new FileOutputStream(DestFile);

        if(! SrcFile.exists())
        {
            System.out.println("Unable to proceed as  source file is missing");
            return;
        }
        DestFile.createNewFile();

        while((iRet = fiobj.read(Buffer)) != -1)
        {
            foobj.write(Buffer,0,iRet);
        }
        fiobj.close();
        foobj.close();




        


        
         
         
    }    
}
