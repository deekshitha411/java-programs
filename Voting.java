import java.util.*;
class Voting
{
    public static void main(String args[])
    {

        Scanner sc = new Scanner(System.in);
        int age=sc.nextInt();
        

        String res=(age>=18)?("Eligible for voting"):("not eligible to vote");
        System.out.println(res);
        
    }
    
}