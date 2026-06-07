class Game
{
    public static void main(String args[])
    {
        int[] virat={1,2,7};
        int[] RaPa ={9,2,3};
        
        int acount=0,bcount=0;
        for (int i=0;i<virat.length;i++){
            if(virat[i] > RaPa[i])
            {
                acount++;
            }
            else if(RaPa[i] > virat[i])
            {
                bcount++;
            }
        }
        System.out.println("Virat count is: "+acount);
        System.out.println("RaPa count is: "+bcount);

    }
}