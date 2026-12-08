class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int[] remc = new int[k];
        remc[0]=1;
        int sum=0;
        int c=0;
        for(int num : nums){
            sum+=num;
            int rem = sum%k;
            if(rem<0){
                rem+=k;
            }
            c+=remc[rem];
            remc[rem]++;
        }
        return c;
        
    }
}