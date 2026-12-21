class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if len(s) != len(t):
            return False

        char1 = list(s);
        char2 = list(t);
        
        char1.sort()
        char2.sort()
        
        for i in range (len(char1)):
            if char1[i] != char2[i]:
                return False;
        return True;
    