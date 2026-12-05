class Solution {
    public String resultingString(String s) {
        Stack<Character> stack = new Stack<>();
        for (int i=0;i<s.length();i++) {
            char ch =s.charAt(i);
            if (!stack.isEmpty() && isConsecutive(stack.peek(),ch)) {
                stack.pop();
            } else {
                stack.push(ch);
            }
        }
        StringBuilder res = new StringBuilder();
        while (!stack.isEmpty()) {
            res.append(stack.pop());
        }
        res.reverse();
        return res.toString();

    }

    private static boolean isConsecutive(char a, char b) 
    {
        return (Math.abs(a - b) == 1) || (a == 'a' && b == 'z') ||
               (a == 'z' && b == 'a');
    }
}