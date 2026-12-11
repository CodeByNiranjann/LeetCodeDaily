class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        ArrayList<Integer> res = new ArrayList<>();
        int pcount[] = new int[26];
        int n=s.length();
        int k=p.length();
        for(char c : p.toCharArray()){
            pcount[c-'a']++;
        }

        for(int i=0;i<=n-k;i++){
            int scount[]= new int[26];
            for(int j=i;j<i+k;j++){
                scount[s.charAt(j)-'a']++;
            }

            if(Arrays.equals(scount,pcount)){
                res.add(i);
            }
        }
        return res;
    }
}