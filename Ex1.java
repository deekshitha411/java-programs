//create a function to find the area of a circle and return by taking user input
import java.util.*;
class Ex1
{
    public static float areaCir(int r){
        //Scanner sc = new Scanner(System.in);
        //double r =sc.nextDouble();

        return 3.14f*r*r;
    }
    public static void main(String args[])
    {
        System.out.println(areaCir(3));
    }
}