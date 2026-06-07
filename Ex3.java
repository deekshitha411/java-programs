//create a method and return the product  of odd numbers and pass the parameters as num array
class Ex3{
    public static int oddArrMul(int nums[])
    {
        int mul=1;
        for(int ele : nums)
        {
            if(ele%2==1)
            {
                mul*=ele;
            }
        }
        return mul;

    }
    public static void main(String args[])
    {  
        int[] nums={4,9,12,35,22,14};
        System.out.println("The odd product is: "+ oddArrMul(nums));
    }
}