class Solution {
    public boolean isPalindrome(String s) {
        String lower=s.toLowerCase();
        int left=0;
        int right=lower.length()-1;
        while(left<right){
            if (!(Character.isLetterOrDigit(lower.charAt(left)))){
                left++;
            }
            else if (!(Character.isLetterOrDigit(lower.charAt(right)))){
                right--;
            }
            else if(lower.charAt(left)!=lower.charAt(right)){
                return false;
            }
            else{
                left++;
                right--;
            }
        }
        return true;
    }
}
