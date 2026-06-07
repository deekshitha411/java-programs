//for accessing the data or method from one class to another class it should be static and the function
//should be non void
class Employee
{
    int id=114;
    String name="Deeksha";
    float salary=50000f;
    String email="deeksha@gmail.com";
    String role="Developer";
    
    public static String display()
    {
        // System.out.println("Name is: "+name);
        // System.out.println("id is: "+id);
        // System.out.println("salary is: "+salary);
        // System.out.println("email is: "+email);
        // System.out.println("role is: "+role);
        return name;
    } 


}
class EmpData
{
    public static void main(String args[])
    {
        Employee e1 = new Employee();
        System.out.println(e1.display());
    }
}