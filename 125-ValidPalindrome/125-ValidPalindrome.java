// Last updated: 12/28/2026, 2:31:44 PM
1class Solution {
2    public boolean isPalindrome(String s) {
3        s=s.toLowerCase();
4        int left=0;
5        int right=s.length() - 1;
6        while(left<right) {
7            if(!Character.isLetterOrDigit(s.charAt(left))) {
8                left++;
9                continue;
10            }
11            if(!Character.isLetterOrDigit(s.charAt(right))) {
12                right--;
13                continue;
14            }
15            if (s.charAt(left) != s.charAt(right)) {
16                return false;
17            }
18            left++;
19            right--;
20        }
21        return true;
22    }
23}
24
25