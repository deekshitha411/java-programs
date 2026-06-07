//for static methods use classname.name than this.name
class Cricket
{
    String name;
    int jno;
    int runs;
    String role;
    public Cricket(String name,int jno,int runs,String role)
    {
        this.name=name;
        this.jno=jno;
        this.runs=runs;
        this.role=role;
    }
    public void show()
    {
        System.out.println("Name is :"+this.name);
        System.out.println("jno is :"+this.jno);
        System.out.println("runs is :"+this.runs);
        System.out.println("role is :"+this.role);
    }
}
class Cric{
    public static void main(String args[])
    {
        Cricket c1=new Cricket("Virat",18,10000,"Batter");
        Cricket c2=new Cricket("Patidhar",21,6000,"Batter");
        c1.show();
        c2.show();
    }
}