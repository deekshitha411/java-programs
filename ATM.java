//access specifier example and to change the pin number
class ATM1
{
    
    String card_type="debit";
       private static int pin=7978;
       int card_no=53758789;
       int amount=10000;
    public void setPin(int newpin)
    {
        this.pin=newpin;
        System.out.println("Pin changed successfully");
    }
    public int getPin()
    {
        return this.pin;
    }
}
class ATM
{
    public static void main(String args[])
    {
     ATM1  a1 = new ATM1();
     System.out.println(a1.getPin());
     a1.setPin(1140);
     System.out.println(a1.getPin());
    }
}