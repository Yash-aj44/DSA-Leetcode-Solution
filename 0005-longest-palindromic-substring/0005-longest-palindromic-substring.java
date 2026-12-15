class Solution {
    public String longestPalindrome(String s) {
        int start=0;
        int maxlength=0;

        for(int i=0;i<s.length();i++){
            int oddlength=expandAroundCenter(s,i,i);
            int evenlength=expandAroundCenter(s,i,i+1);

            int currentlength=Math.max(oddlength,evenlength);
            if(currentlength>maxlength){
                maxlength = currentlength;

                start=i-(currentlength-1)/2;
            }        
        }
        return s.substring(start,start+maxlength);
    }

        private int expandAroundCenter(String s, int left,int right){
            while (left >= 0 &&
               right < s.length() &&
               s.charAt(left) == s.charAt(right)){
                left--;
                right++;
            }
            return right-left-1;
        }    

        
    }
