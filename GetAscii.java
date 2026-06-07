//finding the position of characters and strings in alphabetical order
class GetAscii
{
    public static void main(String args[])
    {
        char c1='z';
        System.out.println(c1-96);
        String s="virat";
        
        char[] chs=s.toCharArray();
        for(char c: chs)
        {
            
            System.out.println(c+"->"+(c-96));
        }

        //to get ascii value of characters

        char ch='D';
        System.out.println((int)ch);

    }
}