abstract class Bank
{
     abstract public void loan(float perc);//abstract method
    
    public void netBanking()//non abstract method
    {
        System.out.println("yes,net banking service available");
    }
}
class HDFC extends Bank
{
    public void loan(float perc)
    {
        System.out.println("HDFC gives loan on "  +perc+ "ROI");
    }
}
class SBI extends Bank
{
    public void loan(float perc)
    {
        System.out.println("SBI gives loan on "  +perc+ "ROI");
    }
    
}
class Bank1
{
    public static void main(String args[])
    {
        
        HDFC h = new HDFC();
        h.loan(6.9f);

        SBI s = new SBI();
        s.loan(12.9f);
        s.netBanking();
        

    }
}