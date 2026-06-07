//Methods
//Non-static methods can be called by using objects
//but whereas static methods can be called directly without creating a objects
class MethodEx
{
    public static void sayHello(String name)
    {
        System.out.println("Hello " +name);
    }
    public static void main(String args[])
    {
        sayHello("Deeksha");
        sayHello("Virat");
        sayHello("Rajat");
    }
}