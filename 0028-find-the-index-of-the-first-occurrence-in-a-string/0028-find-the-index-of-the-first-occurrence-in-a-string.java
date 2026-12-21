class Solution {
    public int strStr(String h, String n) {
        // if(h.length() < n.length())
        //     return -1;
        // for(int i=0;i<= h.length()-n.length();i++){
        //     int j=0;
        //     while(j<n.length() && h.charAt(i+j)==n.charAt(j))
        //         j++;
        //     if(j==n.length()){
        //         return i;
        //     }
        // }
        if(h.contains(n))
        return h.indexOf(n);
        return -1;
    }
}