class Solution {
    public int lengthOfLastWord(String s) {
       String k =  s.trim();
        StringBuilder sb = new StringBuilder(k);
        
        sb.reverse();
        String h = sb.toString();
       int count= h.indexOf(" ");
       if(count == -1){
        return h.length();
       }
        return count;
    }
}