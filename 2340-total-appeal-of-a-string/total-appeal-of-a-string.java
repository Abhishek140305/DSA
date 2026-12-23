class Solution {
    public long appealSum(String s) {
        int n = s.length();
        long res = 0;
        
        int[] nearest = new int[26];


        for (int i=0;i<n;i++){
            nearest[s.charAt(i)-'a'] = i+1;
            for (int j='a';j<='z';j++){
                res+= nearest[j-'a'];
            }
        }

        return res;
    }
}