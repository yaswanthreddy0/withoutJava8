package javacodingwithout8;

import java.util.Stack;


public class BalancedParentheses {
	public static void main(String[] args) {
		 String expr = "(a+b)*(c+d)";
		 Stack<Character> stack = new Stack<>();
		 boolean balanced = true;
		 for (char c : expr.toCharArray()) {
		 if (c == '(') stack.push(c);
		 else if (c == ')') {
		 if (stack.isEmpty()) {
		 balanced = false;
		 break;
		 }
		 stack.pop();
		 }
		 }
		 if (!stack.isEmpty()) balanced = false;
		 System.out.println("Balanced: " + balanced);
		 }

}
