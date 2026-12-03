class Solution {
    public int[] productExceptSelf(int[] nums) {
        int c=1;
        int[] pre = new int[nums.length];
        int[] suf = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            pre[i]=c;
            c=c*nums[i];
        }
        c=1;
        for(int i=nums.length-1;i>=0;i--){
            suf[i]=c;
            c=c*nums[i];
        }
        int[] res = new int[nums.length];
        for(int i=0;i<nums.length;i++){
            res[i]=pre[i]*suf[i];
        }
        return res;
    }
}