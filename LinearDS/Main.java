public class Main {
	public static void instructionSet(LinearDS array) {
		array.add(10);
		array.add(12);
		array.add(13);
		array.add(15);
		array.add(16);
		array.print();
		array.delete(16);
		array.print();
		array.update(15, 14);
		array.print();
		array.add(1, 11);
		array.print();
		array.add(5, 16);
		array.print();
		array.add(10);
		array.add(12);
		array.add(13);
		array.add(15);
		array.add(16);
		array.print();
		for(int i: array) {
			System.out.print(i+" . ");
		}
	}

	public static void testingSet(LinearDS array) {
		array.add(10);
		array.add(11);
		array.add(12);
		array.add(13);
		array.add(14);
		array.add(15);
		array.print();
		array.add(2, 19);
		array.print();
	}


	public static void main(String[] args) {
		//LinearDS array = new HArrayList();
		LinearDS array = new HLinkedList();
		instructionSet(array);
		//testingSet(array);
	}
}