class Solution {
    public int[] rowAndMaximumOnes(int[][] mat) {
        int max = 0;
        int k = 0;
        for(int i =0;i<mat.length;i++)
        {
            int cnt = 0;
            for(int j =0;j<mat[i].length;j++)
            {
                if(mat[i][j]==1)
                {
                    cnt++;
                }
            }
            if(max<cnt)
            {
                max = cnt;
                k = i;
            }
        }
        return new int[] {k,max};
    }
}