class Solution {
    public boolean judgeSquareSum(int c) {
        long i = 0;
        long j = 0;

        while((j+1)*(j+1) <= c)
        {
            j++;
        }

        while(i <= j)
        {
            long sum = i*i + j*j;

            if(sum == c)
            {
                return true;
            }
            else if(sum < c)
            {
                i++;
            }
            else
            {
                j--;
            }
        }

        return false;
    }
}