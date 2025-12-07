package Question3;



public class LinkedList {
	
	private static class Node
	{
		int data;
		Node next;
		
		public Node(int data)
		{
	      this.data=data;
	      this.next=null;
		}
	}
	
    private Node head;
    
    public LinkedList()
	{
		this.head=null;
	}
    
 
	
	public void addSorted(int val)
	{
		Node node = new Node(val);
		
		if(head==null)
		{
			head=node;
			return;
		}
		
		else {
		Node curr = head;
		Node prev = null;
		
		while(curr!=null)
		{
			if(curr.data>=val)break;
		    prev=curr;
		    curr=curr.next;
		}
		    
		if(prev==null)
		{
			node.next=curr;
			head=node;
			return;
		}
		node.next = curr;
		prev.next = node;
		}
	   
	}
	public void display()
	{
		Node trav = head;
		System.out.print("List : ");
		while(trav!=null)
		{
			System.out.print(trav.data + " ");
			trav=trav.next;
		}
		System.out.println();
	}
	
}
