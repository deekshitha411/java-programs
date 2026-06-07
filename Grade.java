import java.util.*;
class Grade
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks:");
        int n=sc.nextInt();

        if(n>=91)
        {
            System.out.println("Grade O");
        }
        else if(n<=90 && n>=81)
        {
            System.out.println("Grade A+");
        }
        else if(n<=80 && n>=71)
        {
            System.out.println("Grade A");
        }
        else if(n<=70 && n>=61)
        {
            System.out.println("Grade B+");
        }
        else if(n<=60 && n>=51)
        {
            System.out.println("Grade B");
        }
        else
        {
            System.out.println("Fail");
        }

    }
}