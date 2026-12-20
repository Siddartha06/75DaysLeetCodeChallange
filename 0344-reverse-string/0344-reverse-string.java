class Solution {
    public void reverseString(char[] s) {
        StringBuilder sb = new StringBuilder();
        for(int i =0;i<s.length;i++){
            sb.append(s[i]);
        }
        sb.reverse();
        String sh = sb.toString();
        for(int i =sh.length()-1;i>=0;i--){
           s[i] = sh.charAt(i);
       
        }
    }
}