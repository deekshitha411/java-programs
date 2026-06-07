class Electronics
{
    public void turnOn()
    {
        System.out.println("Devices are turned on...");
    }
}
class SmartPhone extends Electronics
{
    public void takeSelfie()     
    {
       System.out.println("Aww its nice pic!");
    }

}
class SiInh
{
    public static void main(String args[])
    {
        SmartPhone sp = new SmartPhone();
        sp.takeSelfie();
        sp.turnOn();
    }
}