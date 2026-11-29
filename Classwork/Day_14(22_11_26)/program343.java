import java.util.Scanner;
class program343
{
    public static void main(String A[])
    {
         
         
        int iCnt = 0,iSize =0;
        int ptr[] = null;  //In c/cpp, int *ptr = NULL;
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the NUmber of Elements: ");
        iSize = scanner.nextInt();
        
        //Step 1 : Allocate the memory.
        ptr = new int[iSize];
        
        //Step2 : Use the memory.

        System.out.println("Enter the Elemets: ");
         

        for(iCnt =0; iCnt<ptr.length; iCnt++) 
        {
            ptr[iCnt] = scanner.nextInt();
        }
         

        System.out.println("Elements of the Array are : ");
        for(iCnt =0; iCnt<ptr.length; iCnt++) 
        {
            System.out.println(ptr[iCnt]);
        }
         
        //Step 3 : Deallocate the memory.
         
    }
}