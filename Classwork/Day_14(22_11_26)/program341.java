import java.util.Scanner;
class program341
{
    public static void main(String A[])
    {
        int Arr[5] = {0}; //Not Allowed
        int iCnt = 0;
        int iSize = 0;

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter Number of Elemets: ");
        iSize = scanner.nextInt();

         
        for(iCnt =0; iCnt<Arr.length; iCnt++) 
        {
            System.out.println(Arr[iCnt]);
        }
        System.out.println( );
         
    }
}