class Solution {
    public int secondHighest(String s) {
        int second = -1;
        int first = -1;

        for(char ch : s.toCharArray()){
            if(ch >= '0' && ch <= '9'){
                int digit = ch-'0';
                if(digit > first){
                    second = first;
                    first = digit;
                }else if (digit < first && digit > second) {
                    second = digit;
                }
            }
        }
        return second;
    }
}