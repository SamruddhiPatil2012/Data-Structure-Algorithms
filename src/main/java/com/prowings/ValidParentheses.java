package com.prowings;

import java.util.Stack;

public class ValidParentheses {

    public static void main(String[] args) {

        String s = "([])";

        Stack<Character> stack = new Stack<>();

        boolean isValid = true;

        for (char ch : s.toCharArray()) {

            // Opening brackets
            if (ch == '(' || ch == '{' || ch == '[') {
                stack.push(ch);
            }
            // Closing brackets
            else {

                if (stack.isEmpty()) {
                    isValid = false;
                    break;
                }

                char top = stack.pop();

                if ((ch == ')' && top != '(') ||
                        (ch == '}' && top != '{') ||
                        (ch == ']' && top != '[')) {

                    isValid = false;
                    break;
                }
            }
        }

        if (!stack.isEmpty()) {
            isValid = false;
        }

        System.out.println(isValid);
    }
}