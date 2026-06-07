//sum of n natural numbers using recursion (n=5 1+2+3+4+5=15)
class RecurAdd
{
    public static int fact(int n)
    {
        //base case
        if(n==1)
        {
            return 1;
        }
        else
        {
            //recursive call
            return n+fact(n-1);
        }
    }
    public static void main(String args[])
    {
        System.out.println(fact(10));
    }
}