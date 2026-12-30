import java.util.Scanner;
class even
{
 public static void main(String[] args)
 {
  Scanner myObj=new Scanner(System.in);
  System.out.println("Enter number:");
  int n=myObj.nextInt();
  int sum=0;
  for(int i=1;i<=n;i++)
  {
   if(i%2==0)
   {
    sum=sum+i;
   }
  }
  System.out.println("Sum="+sum);
 }
}  
  
  