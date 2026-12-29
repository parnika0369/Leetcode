class Solution {
    public long findPermutationDifference(String s, String t) {
        int[]  next = new int[26];
        String target = t;
        long total =0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int j = target.indexOf(ch,next[ch-'a']);
            total+=Math.abs(i-j);
            next[ch-'a']=j+1;
        }
        return total;
    }
}