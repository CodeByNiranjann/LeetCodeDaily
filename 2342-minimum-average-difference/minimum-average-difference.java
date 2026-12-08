class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n=nums.length;
        long tot=0;
        long lsum=0;
        int ans=0;
        long mindff=Long.MAX_VALUE;
        for(int x:nums){
            tot+=x;
        }
        for(int i=0;i<n;i++){
            lsum+=nums[i];
            long rsum=tot-lsum;
            long lavg=(lsum/(i+1));
            long ravg=(i==n-1)? 0 : rsum/(n-i-1);
            long diff=Math.abs(lavg-ravg);
            if(diff<mindff){
                mindff=diff;
                ans=i;
            }

        }
        return ans;
    }
}