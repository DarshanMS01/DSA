class Solution {
    public int longestOnes(int[] nums, int k) {
        int left=0;
        int maxlength=0;
        int zerocount=0;
  
        for(int right=0;right<nums.length;right++){
            if(nums[right]==0){
                zerocount++;
            }
            
      
          if(zerocount>k){
           if(nums[left]==0){
               zerocount--;
           }
            left++;
          }
           if(zerocount<=k){
            maxlength=Math.max(maxlength,right-left+1);
           }

        }
        return maxlength;
    }

public static void main(String[] args){
     Solution  obj=new Solution ();
   int[] nums = new int[]{1, 1, 1, 0, 0, 0,  1, 1, 1};
int k = 2;
    int result=obj.longestOnes(nums,k);
    System.out.println("max consecutive once="+" "+result);
}
}