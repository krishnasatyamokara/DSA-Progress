class Solution {
    public String reverseWords(String s) {
        List<String> arr= new ArrayList<>();
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            
            if(ch == ' '){
                if(sb.length() > 0){
                    arr.add(sb.toString());
                    sb = new StringBuilder();
                }
                
            }
            else{
                sb.append(ch);
            }
            
        }

        if(sb.length() > 0){
            arr.add(sb.toString());
        }

        Collections.reverse(arr);
        sb = new StringBuilder();
        for(String str : arr){
            sb.append(str);
            sb.append(' ');
        }

        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        

        return sb.toString();
    }
}