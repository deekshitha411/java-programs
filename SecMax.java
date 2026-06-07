//second maximum element in the array
class SecMax
{
    public static void main(String args[])
    {
        int fmax=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;

        int[] arr={74,42,77,43};

        for(int ele : arr)
        {
            if(ele > fmax)
            {
                
                smax=fmax;
                fmax=ele;
            }
            else if(ele > smax && ele != fmax)
            {
                smax = ele;
            }
        }
        System.out.println(smax);

    }
}