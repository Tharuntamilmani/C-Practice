class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        int n1=nums1.length,n2=nums2.length;
        int[] re= new int[n1];
        for(int i=0;i<n1;i++){
            re[i]=-1;
            int l=0;
            for(int j=0;j<n2;j++){
                if(nums1[i]==nums2[j]){
                    l=j;
                    break;
                }
            }
            for(int k=l+1;k<n2;k++){
                if(nums1[i]<nums2[k]){
                    re[i]=nums2[k];
                    break;
                }
            }
        }
        return re;
    }
}