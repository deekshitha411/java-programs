//finding anagram (same characters should be present in two given strings)

import java.util.*;
class Anagram
{
    public static void main(String args[])
    {
        String s1 = "mat";
        char[] ch1 = s1.toCharArray();
        Arrays.sort(ch1);
        String res1 = new String(ch1);

        String s2 = "atm";
        char[] ch2 = s2.toCharArray();
        Arrays.sort(ch2);
        String res2 = new String(ch2);

        if(res1.equals(res2))
        {
            System.out.println("Anagram");
        }
        else
        {
            System.out.println("Not Anagram");
        }


    }
}