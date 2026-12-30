class Solution {
    public List<String> commonChars(String[] words) {

        ArrayList<Character> li = new ArrayList<>();
        for(char ch : words[0].toCharArray()) {
            li.add(ch);
        }
        for(int i = 1; i < words.length; i++) {

            int[] freq = new int[26];
            for(char ch : words[i].toCharArray()) {
                freq[ch - 'a']++;
            }

            ArrayList<Character> temp = new ArrayList<>();
            for(char ch : li) {

                if(freq[ch - 'a'] > 0) {
                    temp.add(ch);
                    freq[ch - 'a']--;
                }
            }

            li = temp;
        }
        List<String> ans = new ArrayList<>();

        for(char ch : li) {
            ans.add(String.valueOf(ch));
        }

        return ans;
    }
}