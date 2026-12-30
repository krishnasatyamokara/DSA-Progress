class Solution {
    public int minAddToMakeValid(String s) {

        // Stack<Character> st = new Stack<>();
        // int cnt =0;
        // for(char ch : s.toCharArray()){
        //     if(ch == '('){
        //         st.push(ch);
        //     }else{
        //         if(st.size() == 0) cnt++;
        //         else st.pop();
        //     }
        // }

        // return cnt+st.size(); -->stack approch and it uses extra space ie., o(n)

        // Greedy approach --> without extraspace

        int open = 0;
        int close = 0;
        for(char ch : s.toCharArray()){
            if(ch == '(') open++;
            else{
                if(open > 0) open--;
                else close++;
            }
        }

        return open+close;
    }
}
