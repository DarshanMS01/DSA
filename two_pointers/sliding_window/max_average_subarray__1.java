class Solution {
    public double findMaxAverage(int[] nums, int k) {
        int sum=0;
        int left=0;
       double maxAverage = Double.NEGATIVE_INFINITY;
        for(int right=0;right<nums.length;right++){
            sum+=nums[right];
   
            if(right-left+1>k){
                sum-=nums[left];
                left++;
            }
            if(right-left+1==k){
             double currentAverage=(double)sum/k;
                maxAverage=Math.max(maxAverage,currentAverage);
            }
        }
        return maxAverage;
    }
}