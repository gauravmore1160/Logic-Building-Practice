 //Approch 3

import java.util.Scanner;




 class Program38
{
   
    public static void main(String A[])
    {

           Scanner scanner=null;
           Arithmetic arithmetic=null;
            int iValue1=0,iVlaue2=0,iResult=0;

           scanner=new Scanner(System.in);

           System.out.println("Enter first number");
           iValue1=scanner.nextInt();

           System.out.println("Enter second number");
           iVlaue2=scanner.nextInt();

           
           arithmetic=new Arithmetic();

         iResult=arithmetic.Addition(iValue1,iVlaue2);       //Bussiness logic 

         System.out.println("Addition is: "+iResult);
           
           
           
            scanner.close();
    }
    
}

class Arithmetic
{
     public  int Addition(int iNo1,int iNo2)
    {
            int iAns=0;
            iAns=iNo1+iNo2;
            return iAns;
    }

}
 
    

