class Solution {
    public int secondHighest(String s) {
        int mx = -1, smx = -1;
        for(int i=0; i<s.length(); i++){
            char c = s.charAt(i);
            if(c >= 'a' && c <='z') continue;
            int digit = c-'0';
            if(digit > mx){
                smx = mx;
                mx = digit;
            }
            else if(digit < mx && digit > smx){
                smx = digit;
            }
        }
        return smx;
    }
}