class Solution {
    public String countAndSay(int n) {
        String s = "1";

        for (int j = 2; j <= n; j++) {
            StringBuilder newStr = new StringBuilder();
            int count = 1;

            for (int i = 1; i < s.length(); i++) {
                if (s.charAt(i) == s.charAt(i - 1)) {
                    count++;
                } else {
                    newStr.append(count);
                    newStr.append(s.charAt(i - 1));
                    count = 1;
                }
            }

            newStr.append(count);
            newStr.append(s.charAt(s.length() - 1));

            s = newStr.toString();
        }

        return s;
    }
}
