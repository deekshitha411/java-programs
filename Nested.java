import java.util.*;
class Nested
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        float cgpa=sc.nextFloat();
        
        
        
        if(cgpa>=7.5)
        {   int back=sc.nextInt();
            if(back<=2)
            {   int coding=sc.nextInt();
                if(coding>=2)
                {   int com=sc.nextInt();
                    if(com>=60)
                    {
                       System.out.println("Eligible for placement!");
                    }
                    else{
                       System.out.println("Improve Your Communication Skills"); 
                    }
                }
                else {
                    System.out.println("Sorry, you need to solve atleast 2 codes"); 

                }
            }
            else {
                System.out.println("Sorry, you have more than 2 backlogs!"); 
            }
        }
        else
        {
            System.out.println("Sorry, your cgpa is not sufficient"); 
        }
    }
}