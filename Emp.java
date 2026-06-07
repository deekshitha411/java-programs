class Emp1
{
 String name;
 int id;
 float salary;
 String role;
    public Emp1(String name,int id,float salary,String role) 
    {
        this.name=name;
        this.id=id;
        this.salary=salary;
        this.role=role;

    }
    public void display()
    {
        System.out.println("Name is :"+this.name);
        System.out.println("id is :"+this.id);
        System.out.println("salary is :"+this.salary);
        System.out.println("role is :"+this.role);
    }
}
 public class Emp
{
    public static void main(String args[])
    {
        Emp1 e1 = new Emp1("Deeksha",114,70000f,"Dev");
        e1.display();
    }
}