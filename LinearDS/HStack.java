import java.util.*;

public class HStack extends HArrayList {
	public HStack() {}

	public boolean push(int element) {
		return add(element);
	}

	public int pop() {
		int top = pointer;
		return deleteAt(top);
	}

	public int peek() {

	}
	
}