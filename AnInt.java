interface Animal
{ 
    //in interface abstract methods doesn't have body
    public void eat();//by deafault variables or methods delcared in interface they are public static final and abstract
    public void sound();//they cannot modified
}
class Cat implements Animal
{
   public void eat()
   {
    System.out.println("Cats eats fish");
   }
   public void sound()
   {
    System.out.println("Meow Meow!");
   }
   
}
class Lion implements Animal
{
   public void eat()
   {
    System.out.println("Lion eats Flesh");
   }
   public void sound()
   {
    System.out.println("Roar!");
   }
}
class AnInt
{
   public static void main(String args[])
   {
    Cat c = new Cat();
    c.eat();
    c.sound();

    Lion l = new Lion();
    l.eat();
    l.sound();
   } 
}
