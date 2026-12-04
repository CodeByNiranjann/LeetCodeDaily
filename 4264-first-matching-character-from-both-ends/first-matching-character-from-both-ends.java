class Solution {
    public int firstMatchingIndex(String s) {

        char ch[]=s.toCharArray();

        int l=0;
        int r=s.length()-1;

        while(l<=r){
            if(ch[l]==ch[r]){
                return l;
            }
            l++;
            r--;
        }
         return -1;
    }
}