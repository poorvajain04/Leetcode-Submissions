class Solution {
    public boolean checkString(String s) {
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i) == 'a')
                continue;
            else{
                while(i < s.length())
                if(s.charAt(i) == 'a')
                    return false;
                else
                    i++;
            }
        }
        return true;     
    }
}