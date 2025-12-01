import java.util.*;

public class HLinkedList implements LinearDS {
	private class Node {
		int data;
		Node next;
		Node() {}
		Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	Node head;

	public HLinkedList() {
		this.head = null;
	}

	public boolean add(int element) {
		Node newNode = new Node(element);
		if(head == null) {
			head = newNode;
		} else {
			Node temp = head;
			while(temp.next != null) {
				temp = temp.next;
			}
			temp.next = newNode;
		}
		return true;
	}

	public boolean add(int position, int element) {
		Node newNode = new Node(element);
		if(head == null) {
			head = newNode;
		} else if(position == 0) {
			newNode.next = head;
			head = newNode;
		} else {
			boolean isEntered = false;
			Node temp = head;
			int i = 0;
			while(temp.next != null) {
				if(i+1 == position) {
					isEntered = true;
					break;
				}
				temp = temp.next;
				i++;
			}
			if(i+1 >= position && !isEntered) {
				temp.next = newNode;
			} else if(!isEntered) {
				return false;
			} else {
				newNode.next = temp.next;
				temp.next = newNode;
			}
		}
		return true;
	}

	public boolean update(int extNum, int newNum) {
		if(head == null) {
			return false;
		}
		if(head.data == extNum) {
			head.data = newNum;
		}
		Node temp = search(head, extNum);
		if(temp == null) {
			return false;
		}
		temp.next.data = newNum;
		return true;
	}

	private Node search(Node temp, int element) {
		boolean isFound = false;
		while(temp.next != null) {
			if(temp.next.data == element) {
				isFound = true;
				break;
			}
			temp = temp.next;
		}
		if(!isFound) {
			return null;
		}
		return temp;
	}

	public boolean delete(int element) {
		if(head == null) {
			return false;
		}
		if(head.data == element) {
			head = head.next;
		}
		Node temp = search(head, element);
		if(temp == null) {
			return false;
		}
		if(temp.next.next == null) {
			temp.next = null;
		} else {
			temp.next = temp.next.next;
		}
		return true;
	}

	public void print() {
		if(head == null) {
			System.out.println("Empty Linked List");
		} else {
			Node temp = head;
			while(temp != null) {
				System.out.print(temp.data);
				if(temp.next != null) System.out.print("->");
				temp = temp.next;
			}
		}
		System.out.println();
	}

	public Iterator<Integer> iterator() {
		return new Iterator<Integer>() {
			Node temp = head;
			
			public boolean hasNext() {
				return temp.next != null;
			}

			public Integer next() {
				int data = temp.data;
				temp = temp.next;
				return data;
			}
		};
	}
}