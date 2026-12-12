
import java.util.HashSet;

class Solution {
    public int lengthOfLongestSubstring(String s) {

        HashSet<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            while (set.contains(ch)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(ch);

            maxLength = Math.max(maxLength, right - left + 1);
        }

        return maxLength;
    }
}














//using python
class Solution(object):
    def lengthOfLongestSubstring(self, s):
        set1=set()
        left=0
        maxLength=0
        for right in range(len(s)):
            while s[right] in set1:
                 set1.remove(s[left])
                 left+=1
            set1.add(s[right])
            maxLength=max(maxLength,right-left+1)
        return maxLength
           
      