import java.util.*;
class Temper
{
   public static void main(String args[])
   {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Temperature");
    String temp=sc.next();

    if(temp.equals("high"))
    {
        System.out.println("There is no chance to play");
    }
    else if(temp.equals("medium"))
    {
        System.out.println("Cloudy:");
        boolean cloudy =sc.nextBoolean();
        if(cloudy==true)
        {
          System.out.println("There is a chance to play");
        }
        else
        {
           System.out.println("There is a chance to play");
        }
        
       
    }
    else if(temp.equals("low"))
    { 
       System.out.println("Rainy:");
       boolean rain=sc.nextBoolean();
       if(rain==true)
       {
        System.out.println("There is no chance to play");
       }
       else
       {
        System.out.println("There is a chance to play");
       }
    }
   }
}