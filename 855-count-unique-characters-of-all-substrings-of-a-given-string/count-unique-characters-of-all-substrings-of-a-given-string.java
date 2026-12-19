class Solution {
    public int uniqueLetterString(String S) {
        List<Integer>[] record = new List[128];
        int M = 1000000007;
        int n = S.length();
        for (int i = 0; i < 128; i++) {
            record[i] = new ArrayList<>();
        }
        for (int i = 0; i < S.length(); i++) {
            record[S.charAt(i)].add(i);
        }
        long result = 0;
        for (int i = 0; i < 128; i++) {
            int size = record[i].size();
            for (int j = 0; j < size; j++) {
                int index = record[i].get(j);
                int left = j == 0 ? -1 : record[i].get(j - 1);
                int right = j == size - 1 ? n : record[i].get(j + 1);
                result += (index - left) * (right - index);
                result %= M;
            }
        }
        return (int)result;
    }
}