class Solution {
    public int countConsistentStrings(String allowed, String[] words) {
        int count = 0;
        HashSet<Character> hs = new HashSet<>();
        for(char ch : allowed.toCharArray()){
           hs.add(ch);
        }
        int j =0;
        while(j<words.length){
            boolean found = true;
            for(int i =0;i<words[j].length();i++){
                char ch = words[j].charAt(i);
                if(!hs.contains(ch)){
                    found = false;
                    break;
                }
                
            }
            if(found){
                count++;
            }
            j++;
        }
        return count;
    }
}