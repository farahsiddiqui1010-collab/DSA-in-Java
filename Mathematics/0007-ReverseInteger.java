class Solution {
    public int reverse(int x) {

        int u = 0, sum = 0;

        while(x != 0)
        {
            u = x % 10;

             //overflow check
            if(sum > Integer.MAX_VALUE / 10 ||
               (sum == Integer.MAX_VALUE / 10 && u > 7))
                return 0;

            if(sum < Integer.MIN_VALUE / 10 ||
               (sum == Integer.MIN_VALUE / 10 && u < -8))
                return 0;

            sum = sum * 10 + u;
            x /= 10;
        }

        return sum;
    }
}
