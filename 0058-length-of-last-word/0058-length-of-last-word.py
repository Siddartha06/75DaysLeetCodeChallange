class Solution:
    def lengthOfLastWord(self, s: str) -> int:
        m = s.strip().split(" ")
       
        return len(m[-1])
        