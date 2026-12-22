class Solution {
    public boolean isPalindrome(String s) {
        s = s.toLowerCase();
        String temp1=new String();
        String temp2=new String();
        for(int i=0; i < s.length(); i++){
            if(Character.isLetterOrDigit(s.charAt(i))){
                temp1+=s.charAt(i);
            }
        }
        for(int i=s.length()-1;i>=0; i--){
             if(Character.isLetterOrDigit(s.charAt(i))){
                temp2+=s.charAt(i);
            }
        }
        return temp1.equals(temp2);

    }
}
