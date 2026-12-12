class Solution {
    public int maxVowels(String s, int k) {
        int count=0;
        int left=0;
        int maxCount=0;
        for(int right=0; right<s.length();right++){
            char ch=s.charAt(right);
            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
    count++;
            }
        
        
        if(right-left+1>k){
   if (s.charAt(left) == 'a' || s.charAt(left) == 'e' ||
    s.charAt(left) == 'i' || s.charAt(left) == 'o' ||
    s.charAt(left) == 'u') {

    count--;
 
}
        left++;
        }
        if(right-left+1==k){

            maxCount=Math.max(maxCount,count);
        }
        
        }
        return maxCount;
    }
}













// python
class Solution(object):
    def maxVowels(self, s, k):
     left=0
     count=0
     maxcount=0
     for right in range(len(s)):
         ch=s[right]
         if ch in "aeiou":
            count+=1
         if right-left+1>k:
            if s[left] in "aeiou":
                      count-=1
            left+=1

         maxcount=max(maxcount,count)
     return maxcount      
