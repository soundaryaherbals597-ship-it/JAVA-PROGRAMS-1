import java.util.Scanner;
class largest
{
 public static void main(String[] args)
 {
  Scanner myObj=new Scanner(System.in);
  System.out.println("Enter First Number:");
  int a=myObj.nextInt();

  System.out.println("Enter Second Number:");
  int b=myObj.nextInt();

  System.out.println("Enter Third Number:");
  int c=myObj.nextInt();

  if(a>=b && a>=c)
  { 
   System.out.println(a+ "is largest");
  }
  else if(b>=a && b>=c)
  {
   System.out.println(b+"is largest");
  }
  else
  {
   System.out.println(c+"is largest");
  }
 } 
}