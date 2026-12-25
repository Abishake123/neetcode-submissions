class Solution {
    public boolean isPalindrome(String s) {

        int sp = 0;
        int lp = s.length() - 1;

        while(sp < lp){

            while(!Character.isLetterOrDigit(s.charAt(sp))){
                if(sp == lp) return true;
                sp++;
            }

            while(!Character.isLetterOrDigit(s.charAt(lp))){
                lp--;
            }

            if(Character.toLowerCase(s.charAt(sp)) != Character.toLowerCase(s.charAt(lp))){
                return false;
            }

            sp++;
            lp--;
        }

        return true;
        
    }
}
