class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int e = 0;
         for (int pile : piles) {
            e = Math.max(e, pile);
        }
        int s=1  , m=0;
        int ans = 0;
        while(s<=e)
        {
            m = s + (e - s)/2;
            if(checkTime(piles , m , h)){
            e=m-1;
            ans=m;}
            else
            s = m + 1;

        }
        return ans;
    }
    static boolean checkTime(int[] piles , int k , int h)
    {        
        long temp = 0;
        for(int i=0 ; i<piles.length ; i++)
        {
            temp += (piles[i] + k - 1) / k;//use this instead of ceil(piles[i] / mid)
        }
        if(temp<=h)
        return true;
        else 
        return false;
    }
}