//program to convert binary to decimal
import java.lang.*;
class Binary
{
    public static int bin(int n)
    {
        int sum = 0,e=0;
        int rem,value;

        while(n>0)
        {
            rem=n%10;
            value=rem*((int)Math.pow(2,e));
            sum+=value;
            e++;
            n=n/10;
        }
        return sum;
    }
    public static void main(String args[])
    {
        System.out.println(bin(1010));
    }
}