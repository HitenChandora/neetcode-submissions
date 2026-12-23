class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        for(int i=0; i<operations.length; i++){
            switch (operations[i]){
                case "+":
                int top = stack.pop();
                int newScore = top + stack.peek();
                stack.push(top);
                stack.push(newScore);
                    break;
                case "D":
                    int peek = 2 * stack.peek();
                    stack.push(peek);
                    break;
                case "C":
                    stack.pop();
                    break;
                default:
                    stack.push(Integer.parseInt(operations[i]));
            }
        }

        int sum = 0;
        for(int num: stack){
            sum += num;
        }
        return sum;
    }
}