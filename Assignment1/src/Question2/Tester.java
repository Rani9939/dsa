package Question2;

public class Tester {

	public static void main(String[] args) {
      LinkedList list = new LinkedList();
		
		list.addFirst(20);
		list.addFirst(10);
		list.addFirst(30);
		list.addFirst(40);
		list.addFirst(50);
		list.addFirst(60);
		
		list.display();
		
		list.insertAfterGivenData(100, 10);
		
		list.insertBeforeGivenData(200, 20);
		
		list.display();
	}

}
