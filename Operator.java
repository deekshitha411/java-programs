import java.util.*;
class Operator
{
    public static void main(String args[])
    {
        int a=5,b=7;
        Scanner sc = new Scanner(System.in);
        char op=sc.next().charAt(0);
        
        if(op=='+')
        {
            System.out.println("Addition: "+(a+b));
        }
        else if(op=='-')
        {
            System.out.println("Subtraction: "+(a-b));
        }
        else if(op=='*')
        {
            System.out.println("Multiplication: "+(a*b));
        }
        else if(op=='/')
        {
            if(b!=0){
                System.out.println("Division: "+(a/b));
            }else{
            System.out.println("Denominator cannot be Zero!");
        }
        }
        else
        {
            System.out.println("Invalid operator");
        }
    }
}