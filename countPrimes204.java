class Solution {
    public int countPrimes(int n) {
        int count = 0;

        for(int i = 2; i < n; i++)
        {
            if(i == 2 || i == 3)
            {
                count++;
                continue;
            }

            if(i % 2 == 0 || i % 3 == 0)
            {n
                continue;
            }

            boolean prime = true;

            for(int j = 5; j <= i/j; j += 6)
            {
                if(i % j == 0 || i % (j+2) == 0)
                {
                    prime = false;
                    break;
                }
            }

            if(prime == true)
            {
                count++;
            }
        }

        return count;
    }
}