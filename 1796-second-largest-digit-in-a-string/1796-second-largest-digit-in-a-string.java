class Solution {
    public int secondHighest(String s) {
    int max =-1;
    int max1 =-1;
    for (int i = 0; i < s.length(); i++) {
    char ch = s.charAt(i);
    if (Character.isDigit(ch)) {
        int ans = ch - '0';
        if(ans> max){
             max1 = max;
            max = ans;

        }
       else if(ans< max && ans > max1){
        max1 = ans;
       }

    }
}
return max1;
    }
}