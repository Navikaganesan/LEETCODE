// Practice | https://leetcode.com/problems/maximum-number-of-balloons/
class Solution {
    public int maxNumberOfBalloons(String text) {
        String target="balloon";
        int[] freq=new int[26];
        for(char ch:text.toCharArray()){
            freq[ch-'a']++;
        }
        int res=freq['b'-'a'];
        for(char ch:target.toCharArray()){
            if(ch=='l' || ch=='o'){
                int index=ch-'a';
                if(freq[index]<2){
                    return 0;
                }
                else{
                    res=Math.min(res,freq[index]/2);
                }
            }
            else res=Math.min(res,freq[ch-'a']);
        }
        return res;
    }
}
