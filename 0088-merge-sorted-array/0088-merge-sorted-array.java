class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] nums=new int[m+n];
        for(int i=0,j=m;i<n;i++)
        {
            nums1[j]=nums2[i];
            j++;
        }
        Arrays.sort(nums1);
    }
}