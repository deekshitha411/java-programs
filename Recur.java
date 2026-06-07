//Note : in recursion we dont use break because it is not an loop
//if use recursion then we no need of loops
//drawback is consumes more time
//loops are more efficient than recursive
//adv of recursive simple and easy 
class Recur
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
            return n*fact(n-1);
        }
    }
    public static void main(String args[])
    {
        System.out.println(fact(5));
    }
}