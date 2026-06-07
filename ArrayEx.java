//maximum  element in the array
//for minimum element replace greater than with less than symbol
class ArrayEx
{
    public static void main(String args[])
    {
        int[] arr={65,7,47,78,89};
        int max=arr[0];

        for(int i=1;i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
           
        }
        System.out.println(max); 
    }
}   