class Solution {
    public boolean isValid(String ss) {
        char[] charArray = ss.toCharArray();
        if(charArray.length % 2 != 0){
            return false;
        }
        Stack<Character> s = new Stack<>();
        for(char c : charArray){
           switch(c) {
                case '{' : s.push('}'); break;
                case '[' : s.push(']'); break;
                case '(' : s.push(')'); break;
                default:
                    if(s.isEmpty()){
                        return false;
                    } 
                    else {
                        var top = s.pop();
                        if(top != c){
                            return false;
                        }
                    }
           }
        }
        return s.isEmpty();
    }
}
