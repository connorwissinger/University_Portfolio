
/**
 * This class contains two method stubs:
 * 
 * int valueOf(String post) returns the value of a valid postfix expression.
 * 
 * String inToPost(String infix) converts a valid infix expression into to its
 * postfix equivalent as a string.
 * 
 * @author Rick Mercer and Arsha Wissinger
 * 
 */

import java.util.EmptyStackException;
import java.util.Stack;

public class Expressions {

	// Return the value of a valid postfix expression. If post is not valid,
	// there could be an EmptyStackException thrown. We have assertions for this.
	//
	// valueOf("2 2 +") returns 4
	// valueOf("15 4 % 5 %") returns 3
	//
	// Precondition: All tokens are separated by whitespace and each token is
	// either a valid integer or one of the five arithmetic operands: + - * / or %.
	// post must be a valid postfix expression.
	//
	public int valueOf(String post) throws EmptyStackException {
		Stack<String> myStack = new Stack<String>();
		String[] items = post.split(" ");
		for (int i = 0; i < items.length; i++) {
			if (items[i].equals("+") || items[i].equals("-") || items[i].equals("*") || items[i].equals("/")
					|| items[i].equals("%")) {
				if (myStack.size() == 0) {
					throw new EmptyStackException();
				}
				if (items[i].equals("+")) {
					String right = myStack.pop();
					String left = myStack.pop();
					myStack.push(String.valueOf(Integer.valueOf(left) + Integer.valueOf(right)));
				}
				if (items[i].equals("-")) {
					String right = myStack.pop();
					String left = myStack.pop();
					myStack.push(String.valueOf(Integer.valueOf(left) - Integer.valueOf(right)));
				}
				if (items[i].equals("*")) {
					String right = myStack.pop();
					String left = myStack.pop();
					myStack.push(String.valueOf(Integer.valueOf(left) * Integer.valueOf(right)));
				}
				if (items[i].equals("/")) {
					String right = myStack.pop();
					String left = myStack.pop();
					myStack.push(String.valueOf(Integer.valueOf(left) / Integer.valueOf(right)));
				}
				if (items[i].equals("%")) {
					String right = myStack.pop();
					String left = myStack.pop();
					myStack.push(String.valueOf(Integer.valueOf(left) % Integer.valueOf(right)));
				}
			} else {
				myStack.push(String.valueOf(items[i]));
			}
		}
		return Integer.valueOf(myStack.peek());
	}

	// Given a valid infix expression, return the equivalent postfix expression
	//
	// e.inToPost("2 * 3")) returns "3 2 *"
	//
	// Precondition: infix has at least one space between each token. This means
	// you do not have to tokenize infix expressions into integers, parenthesis, and
	// operators. However, infix may not be a valid infix expression like "3 + 4 -"
	// or "(3 + 4 * (9 - 2)", both of which should be an error.
	//
	// Yes, you may use private helper methods
	//
	public String inToPost(String infix) {
		Stack<String> myStack = new Stack<String>();
		String[] items = infix.split(" ");
		String answer = "";
		for (int i = 0; i < items.length; i++) {
			if (items[i].equals("")) {
				continue;
			}
			if (this.isNumber(items[i])) {
				answer += items[i] + " ";
			} else if (items[i].charAt(0) == '(') {
				myStack.push(items[i]);
			} else if (items[i].charAt(0) == ')') {

				while (!myStack.isEmpty() && myStack.peek().charAt(0) != '(') {
					answer += myStack.pop() + " ";
				}
				myStack.pop();

			} else {
				while (!myStack.isEmpty() && myStack.peek().charAt(0) != '(' && precedenceInUse(items[i], myStack)) {
					answer += myStack.pop() + " ";
				}
				myStack.push(items[i]);
			}
		}
		while (!myStack.isEmpty()) {
			answer += myStack.pop() + " ";
		}
		return answer.trim();
	}

	private boolean isNumber(String item) {
		if (item.length() == 2) {
			return true;
		} else {
			return (item.charAt(0) >= '0' && item.charAt(0) <= '9');
		}
	}

	private int precedence(String item) {

		if (item.equals("*")) {
			return 2;
		}
		if (item.equals("/")) {
			return 2;
		}
		if (item.equals("-")) {
			return 1;
		}
		if (item.equals("+")) {
			return 1;
		}
		return 2;
	}

	private boolean precedenceInUse(String item, Stack<String> myStack) {
		return precedence(item) < precedence(myStack.peek()) || precedence(item) == precedence(myStack.peek());
	}
}