import java.io.*;
import java.util.*;
class program660
{
    public static void main(String A[])
    {
        String str = "  abc   de  fgh   ";
        System.out.println(str);
        str = str.trim();
        System.out.println(str);
        str = str.replaceAll("  "," ");
        System.out.println(str);
         
    }    
}
