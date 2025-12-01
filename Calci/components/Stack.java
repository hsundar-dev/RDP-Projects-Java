package components;

public class Stack<T> {
	public T[] stack;
	public int maxLen;
	public int curr = 0;
	
	@SuppressWarnings("unchecked")
	public Stack(int len) {
		this.maxLen = len;
		this.stack = (T[]) new Object[maxLen];
	}
	
	public void push(T ch) {
		if(curr >= maxLen) Components.showAlert("STACK OVERFLOW");
		else stack[curr++] = ch;
	}

	public void display() {
		int temp = curr;
		System.out.print("STACK DISPLAY: ");
		while(temp > 0) {
			System.out.print(stack[temp]+" | ");
			temp--;
		}
		System.out.println("");
	}
	
	public T pop() {
		if(curr <= 0) {
			Components.showAlert("STACK UNDERFLOW");
			return null;
		}
		return stack[--curr];
	}
	
	public T peek() {
		if(curr <= 0) {
			Components.showAlert("STACK UNDERFLOW");
			return null;
		}
		return stack[curr - 1];
	}
}