class Solution {
    public boolean isPalindrome(String s) {
        String result =s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();

    StringBuilder ss = new StringBuilder(result);
    
    if(ss.reverse().toString().equals(result)){
        return true;
    }else{
        return false;
    }


    }
}
