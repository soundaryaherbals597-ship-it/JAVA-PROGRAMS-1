import java.util.Scanner;
class discount
{
 public static void main(String[] args)
 {
  Scanner myObj=new Scanner(System.in);
  System.out.println("Enter price:");
  float price=myObj.nextFloat();
  if(price>1000)
  { 
   System.out.println("Discount is Applicable");
  }
  else
  {
   System.out.println("Discount is not Applicable");
  }
 }
}