class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int i=0,j=0,m=s.length();
        for(char ch:t.toCharArray()){
            if(s.charAt(i)==ch)
                i++;
            i=Math.max(i,j+1);
            if(s.charAt(j)==ch)
                j++;
            if(i==m || j==m)
                return true;
        }
        return false;
    }
}