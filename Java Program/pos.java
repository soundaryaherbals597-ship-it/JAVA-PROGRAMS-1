import java.util.Scanner;
class pos
{
 public static void main(String[] args)
 {
  Scanner myObj=new Scanner(System.in);
  System.out.println("enter number:");
  int number=myObj.nextInt();
  if(number>0)
  {
   System.out.println("Positive");
  }
  else if(number<0)
  {
   System.out.println("Negative");
  }
  else
  {
   System.out.println("Zero");
  }
 }
}