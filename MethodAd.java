//if method is non void use return and call by using print statement
//if method is void dont use return and call directly by method name
import java.util.*;
class MethodAd
{
    public static int add(int x,int y,int z)//int
    {
        //System.out.println("Addition is: "+(x+y+z));
        return x+y+z;

    }
    public static int mult(int a,int b) //int
    {
        //System.out.println("Multiplication "+(a*b));
        return a*b;
    }
    public static void main(String args[])
    {
        
        System.out.println(add(10,20,30));
        System.out.println(mult(10,20));




    }
}