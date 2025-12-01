package utility;
import components.*;

public class Auto {
    public static int returnPrecedence(char ch) {
		switch(ch) {
			case ')' : return -1;
			case '(' : return -1;
			case '%' : return 20;
			case '/' : return 19;
			case '*' : return 18;
			case '+' : return 17;
			case '-' : return 16;
			case '&' : return 7;
			case '^' : return 6;
			case '|' : return 5;
			default  : return 0;
		}
    }
	
	/*public static double makeOperation(char op, int a, int b) {
		
	}*/
	
	/*public static int integerCharMap(char ch) {
		switch(ch) {
			case '0': return 0;
			case '1': return 1;
			case '2': return 2;
			case '3': return 3;
			case '4': return 4;
			case '5': return 5;
			case '6': return 6;
			case '7': return 7;
			case '8': return 8;
			case '9': return 9;
			default: return 0;
		}
	}
	
	public static int strToInt(String str) {
		int tens = 1;
		int num = 0;
		for(int i=str.length()-1;i>=0;i--) {
			num += tens * integerCharMap(str.charAt(i));
			tens *= 10;
		}
		return num;
	}*/
	
	public static double evalExp(double a, double b, char op) {
		switch(op) {
			case '+': return a + b;
			case '-': return a - b;
			case '*': return a * b;
			case '/': return a / b;
			case '%': return a % b;
			case '&': return (double)(((int)a) & ((int)b));
			case '|': return (double)(((int)a) & ((int)b));
			case '^': return (double)(((int)a) & ((int)b));
			default: return 0;
		}
	}
	
	public static double postfixEvaluation(String exp) {
		int i=0;
		Stack<Double> st = new Stack<Double>(exp.length());
		while(i<exp.length()) {
			if(exp.charAt(i) == ' ') while(i < exp.length() && exp.charAt(i) == ' ') i++; // Removing Gaps
			else if(Character.isDigit(exp.charAt(i))) {
				String str = "";
				while(i < exp.length() && (Character.isDigit(exp.charAt(i)) || exp.charAt(i) == '.')) {
					str+=exp.charAt(i);
					i++;
				}
				double val = Double.parseDouble(str);
				st.push(val);
			} else {
				if(returnPrecedence(exp.charAt(i)) != 0) {
					double a = st.pop();
					char ch = exp.charAt(i);
					double b = st.pop();
					double eval = evalExp(a,b,ch);
					st.push(eval);
				}
				i++;
			}
		}
		return st.pop();
	}
	
	public static String infixToPostfix(String exp) {
		Stack<String> st = new Stack<String>(exp.length());
		String buffer = "";
		
		for(int i=0;i<exp.length();i++) {
			char ch = exp.charAt(i);
			// Operator
			// Negative check 
			if(ch == '-' &&(i == 0 || returnPrecedence(exp.charAt(i-1)) != 0)) {
				buffer += ch;
			}
			// Operators Handling			
			else if(returnPrecedence(ch) != 0) {
				buffer += " ";
				// Basic Bounds Condition
				if (ch == ')') {
					while (st.curr > 0 && st.peek().charAt(0) != '(') {
						buffer += " "+st.pop()+" ";
					}
					if (st.curr > 0 && st.peek().charAt(0) == '(') {
						st.pop(); // remove the '('
					}
				} else if(ch == '(') {
					st.push(ch+"");
				} else if (st.curr > 0 && returnPrecedence(st.peek().charAt(0)) >= returnPrecedence(ch)) {
					buffer += " "+st.pop().charAt(0)+" ";
					st.push(ch+"");
				} else {
					st.push(ch+"");
				}
			}
			// Number
			else {
				buffer += ch;
			}
		}
		
		while(st.curr > 0) buffer += " "+st.pop();
		
		return buffer;
	}
	
	public static void menu(int choice) {
		String exp;
		System.out.println("Note: Enter non negative integer expression We will update that option soon!");
		Components.askInput("Enter your expression: ");
		Components.getString();
		exp = Components.getString();
		String postFix = infixToPostfix(exp);
		double val = postfixEvaluation(postFix);
		Components.showOutput("Answer: "+val);
	}
	
	public static void autoMenu() {
		int choice;
		String title = "AUTO MENU";
		String subtitle = "";
		String[] options = {
			"Expression Evaluations",
			"Exit to Windows"
		};
		do {
			Components.printMenu(title, subtitle, options);
			Components.askInput("Enter your option between (0 - 1): ");
			choice = Components.getInt();
			if (choice == 1) menu(choice);
			else if(choice == 0) System.out.println("Exiting to Main Menu...");
			else Components.showAlert("Invalid Input! Try Again :(");
		} while(choice != 0);
	}
}