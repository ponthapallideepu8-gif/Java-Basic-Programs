import java.util.Scanner;
public class Factorial
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the value of a");
        int a=sc.nextInt();
        int fact=1;
        if(a>=0)
        {
           for( int i=1;i<=a;i++)
            {
              fact = fact*i;
            }
        System.out.println(fact);
        }
        else
        {
            System.out.println("No factorial");
        }

        
    }
}