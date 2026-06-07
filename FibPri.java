//printing fibonacci series if the term is given(n=5 0 1 1 2 3)
class FibPri
{
    public static int fib(int n)
    {
        if(n==0 || n==1)
        {
            return n;
        }
        else
        {
            return fib(n-2)+fib(n-1);
        }
    }
    public static int series(int n)
    {
        System.out.println(n);
        for(int i=0;i<=n;i++)
        {
            System.out.print(fib(i) + " ");
            s=fib(i);
        }
        return s;
    }
    
    public static void main (String args[])
    {
        int n=6;
        //series(n);
        System.out.println(fib(n));
    }
}