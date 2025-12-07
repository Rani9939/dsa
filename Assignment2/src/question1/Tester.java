package question1;

public class Tester {

	public static void main(String[] args) {
		CircularList list = new CircularList();
		list.addFirst(30);
		list.addFirst(20);
		list.addFirst(10);
		list.addLast(40);
		list.addLast(50);
		
		list.deleteFirst();
		list.deleteLast();
		list.display();

	}

}
