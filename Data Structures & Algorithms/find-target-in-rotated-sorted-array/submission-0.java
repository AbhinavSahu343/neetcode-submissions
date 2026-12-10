class Solution {
    public int search(int[] nums, int target) {
        int pivotPosition = pivot(nums);
        int ans = search(nums , 0 , pivotPosition , target);
        if(ans == -1)
        return search(nums , pivotPosition + 1 , nums.length - 1 , target);
        else
        return ans;
    }
    static int pivot(int[] nums)
    {
        int s = 0;
        int e = nums.length - 1;
        int m = 0;
        while(s <= e)
        {
            m = s + (e - s)/2;
            if(m<e && nums[m]>nums[m+1])
            return m;
            else if(m>s && nums[m]<nums[m-1])
            return m-1;
            else if(nums[s]>=nums[m])
            e = m -1;
            else if(nums[s]<nums[m])
            s = m + 1;
        }
        return -1;
    }
    static int search(int[] nums , int s , int e , int target)
    {
        int m = 0;
        while(s <= e)
        {
            m = s + (e - s)/2;
            if(nums[m] == target)
            return m;
            else if(nums[m] > target)
            e = m - 1;
            else
            s = m + 1;
        }
        return -1;
    }
}
