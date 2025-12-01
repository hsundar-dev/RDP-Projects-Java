import java.util.*;

public class HArrayList implements LinearDS {
	int[] array;
	int MAX_SIZE = 10;
	int pointer = 0;

	public HArrayList() {
		this.array = new int[MAX_SIZE];
	}

	public boolean add(int element) {
		ensureGrowth(); // Growth
		if(pointer >= MAX_SIZE) {
			return false;
		}
		array[pointer] = element;
		pointer++;
		return true;
	}

	private void ensureGrowth() {
		if(pointer == MAX_SIZE) {
			MAX_SIZE = MAX_SIZE + (MAX_SIZE >> 1); // 50% Increase
			shiftToNewArray();
			System.out.println("Array Grown To: "+MAX_SIZE);
		}
	}

	private void shiftToNewArray() {
		int[] newArray = new int[MAX_SIZE];
		for(int i=0;i<pointer;i++) {
			newArray[i] = array[i];
		}
		array = newArray;
	}

	public boolean add(int position, int element) {
		ensureGrowth();
		if(pointer+1 >= MAX_SIZE || position > pointer) {
			return false;
		} else if(position == pointer) {
			add(element);
		} else {
			for(int i=++pointer;i>position;i--) {
				array[i] =  array[i-1];
			}
			array[position] = element;
		}
		return true;
	}

	private int search(int element) {
		for(int i=0;i<array.length;i++) {
			if(array[i] == element) return i;
		}
		return -1;
	}

	public boolean update(int extNum, int newNum) {
		int i = search(extNum);
		if(i == -1) return false;
		array[i] = newNum;
		return true;
	}

	public void print() {
		System.out.print("[");
		for(int i=0;i<pointer;i++) {
			System.out.print(array[i]);
			if(i == pointer - 1) break;
			System.out.print(",");
		}
		System.out.println("]");
	}

	public boolean delete(int element) {
		int i = search(element);
		if(i == -1) return false;
		while(i+1 < pointer) {
			array[i] = array[i+1];
			i++;
		}
		pointer--;
		return true;
	}

	protected int deleteAt(int index) {
		pointer--;
		return array[index];
	}

	public Iterator<Integer> iterator() {
		return new Iterator<Integer>() {
			int current = 0;
			
			public boolean hasNext() {
				return current < pointer;
			}

			public Integer next() {
				return array[current++];
			}
		};
	}
}