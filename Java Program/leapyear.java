import java.util.Scanner;
class leapyear
{
 public static void main(String[] args)
 { 
  Scanner myObj=new Scanner(System.in);
  System.out.println("enter year:");
  int year=myObj.nextInt();
  if(year%400==0)
  { 
   System.out.println("It is a leap year");
  }
  else if(year%100==0)
  {
   System.out.println("Not a leap year");
  }
  else if(year%4==0)
  {
   System.out.println("It is  leap year");
  }
  else
  {
   System.out.println("Not a leap year");
  }
 }
}