class Solution {
    public int countSubstrings(String s) {
        int count=0;
        for(int i=0;i<s.length();i++){
            for(int j=i;j<s.length();j++){
                
                if(ispalindrome(s,i,j)){
                    count++;
                }
            }
        }
        return count;
    }
    public boolean ispalindrome(String s,int l ,int r){
        while(l<r){
            if(s.charAt(l)!=s.charAt(r)) return false;
            l++;
            r--;
        }
        return true;
    }
}