class Solution {
    public boolean isPalindrome(int x) {

        if(x < 0)
            return false;

        int u = 0, sum = 0;
        int x1 = x;

        while(x != 0)
        {
            u = x % 10;
            sum = sum * 10 + u;
            x /= 10;
        }

        if(x1 == sum)
        {
            return true;
        }
        else
        {
            return false;
        }
    }
}
