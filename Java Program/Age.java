import java.util.Scanner;
class Age
{
 public static void main(String[] args)
 {
  Scanner myObj=new Scanner(System.in);
  System.out.println("enter age:");
  int age=myObj.nextInt();
  if(age>=18)
  {
   System.out.println("Eligible to vote");
  }
  else
  {
   System.out.println("not eligible to vote");
  }
 }
}

