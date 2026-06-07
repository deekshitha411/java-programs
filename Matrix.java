//for transpose matrix just change i to j and j to i in 13 line (rows become columns and columns becomes rows)
class Matrix
{
    public static void main(String args[])
    {
        int[][] mat = {{10,20,30},{40,50,60},{70,80,90}};
        //System.out.println(mat[1][2]); 

        for(int i=0;i<3;i++)
        {
           for(int j=0;j<3;j++) 
           {
            System.out.print(mat[i][j]+" ");
           }
           System.out.println();
        }
    }
}