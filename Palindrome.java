import java.util.Scanner;
public class Palindrome
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int n = sc.nextInt();
        int a=n;
        int rev=0;
        while(n>0)
        {
            rev=((rev*10) + n%10);
            n= n/10;
        }
        if(rev==a)
        {
            System.out.println("number is a palindeome");
        }
        else
        { 
            System.out.println("number is not a palindeome");

        }
    }
}
