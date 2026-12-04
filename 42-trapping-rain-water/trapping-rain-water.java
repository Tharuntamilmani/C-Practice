class Solution {
    public int trap(int[] height) {
        int l=0,r=height.length-1;
        int lm=0,rm=0;
        int an=0;
        while(l<r){
            lm=Math.max(lm,height[l]);
            rm=Math.max(rm,height[r]);
            if(lm<rm){
                an+=lm-height[l];
                l++;                
            }
            else{
                an+=rm-height[r];
                r--;
            }
        }
        return an;
    }
}