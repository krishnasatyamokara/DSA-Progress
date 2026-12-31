// class Solution {
//     public String countAndSay(int n) {
//         String s = "1";

//         for (int j = 2; j <= n; j++) {
//             StringBuilder newStr = new StringBuilder();
//             int count = 1;

//             for (int i = 1; i < s.length(); i++) {
//                 if (s.charAt(i) == s.charAt(i - 1)) {
//                     count++;
//                 } else {
//                     newStr.append(count);
//                     newStr.append(s.charAt(i - 1));
//                     count = 1;
//                 }
//             }

//             newStr.append(count);
//             newStr.append(s.charAt(s.length() - 1));

//             s = newStr.toString();
//         }

//         return s;
//     }
// }



// optimized code

class Solution {
    public String countAndSay(int n) {
        StringBuilder curr = new StringBuilder("1");
        StringBuilder next = new StringBuilder();

        for (int j = 2; j <= n; j++) {
            next.setLength(0); // Clear buffer without freeing internal char[]
            int len = curr.length();
            int count = 1;

            for (int i = 1; i < len; i++) {
                if (curr.charAt(i) == curr.charAt(i - 1)) {
                    count++;
                } else {
                    next.append(count).append(curr.charAt(i - 1));
                    count = 1;
                }
            }

            next.append(count).append(curr.charAt(len - 1));

            // Swap references instead of allocating new objects
            StringBuilder temp = curr;
            curr = next;
            next = temp;
        }

        return curr.toString();
    }
}

