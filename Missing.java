//finding the single missing element
class Missing
{
    public static void main(String args[])
    {
        int[] arr={3,1,5,2};
        int max=Integer.MIN_VALUE;

        for(int i=0;i<arr.length;i++)//finding max element
        {
            if(arr[i]>max)
            {
                max=arr[i];
            }
           
        }
        int n=max*(max+1)/2;//applying n formula
        int sum=0;
        for(int ele:arr)//sum of elements
        {
            sum+=ele;
        }
        int mis=n-sum;
        System.out.println(mis);

    }
}