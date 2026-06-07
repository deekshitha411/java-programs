//arr={134,674,454,901} find the reverse of the array {431,476,454,109}
import java.util.*;
class Arr
{
    public static int revArr(int arr[])
    {
        int rev=0;
        for(int ele: arr)
        { 
            ele=ele%10;
            rev+=ele;
            ele=ele/10;
        }
        return rev;
    }
    public static void main(String args[])
    {
        int[] arr={134,674,454,901};
        System.out.println(revArr(arr));
    }

}