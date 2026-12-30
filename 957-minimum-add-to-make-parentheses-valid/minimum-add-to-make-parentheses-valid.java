class Solution {
    public int minAddToMakeValid(String s) {

        Stack<Character> st = new Stack<>();
        int cnt =0;
        for(char ch : s.toCharArray()){
            if(ch == '('){
                st.push(ch);
            }else{
                if(st.size() == 0) cnt++;
                else st.pop();
            }
        }

        return cnt+st.size();
    }
}
