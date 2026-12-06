class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        char[] c=s.toCharArray();
        for(int i=0;i<n;i++)
        {
            if(c[i]==c[n-i-1])
            {
                return i;
            }
        }
        return -1;
    }
}