class Marks
{
  public static void main(String args[])
  {
    int[] marks={14,23,31,67,32,75};
    int sum=0;
    char gen='b';
    if(gen=='g')
        {
        for(int i=0;i<marks.length;i+=2)
        {
            sum=sum+marks[i];
 
    }
  }
  else {
    for(int i=1;i<marks.length;i+=2)
        {
            sum=sum+marks[i];
 
    }
  }
  System.out.println(sum);
}
}