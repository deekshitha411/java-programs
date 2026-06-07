//password validation
class Pass
{
    public static void main(String args[])
    {
        String s="Bits@2001";
        int len=s.length();
        char[] let=s.toCharArray();
        int ucount=0,lcount=0,dcount=0,scount=0;
        if(len >= 8)
          {
             for(char ch : let)
                {                  
                    if(ch>='A' && ch<='Z')
                    {
                        ucount++;
                    }
                     else if(ch>='a' && ch<='z')  
                        {
                             lcount++;
                        }
                         else if(ch>='0' && ch<='9')
                            {
                              dcount++;
                            }
                               else
                                {
                                  scount++;
                                }                                
                    
                }
            }
            else{
                System.out.println("Please enter atleast 8 letters");
            }
            if(ucount>0 && lcount>0 && dcount>0 && scount>0)
            {
                System.out.println("Valid!");
            }
            else
            {
                System.out.println("In Valid!");
            }

    }
}
