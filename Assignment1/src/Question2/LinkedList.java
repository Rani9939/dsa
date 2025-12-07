package Question2;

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
	
	public void addFirst(int val)
	{
		Node node = new Node(val);
		node.next=head;
		head=node;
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
	
	
	//i. insert a new node after a given data
	
	public void insertAfterGivenData(int val,int insertAfter)
	{
		Node node = new Node(val);
		Node curr = head;
		
		if(head==null)
		{
			System.out.println("List is Empty");
			return ;
		}
		
		while(curr!=null)
		{
			if(curr.data==insertAfter)break;
			curr=curr.next;	
		}
		
		if(curr==null)
		{
			System.out.println("Given value Not found");
			return ;
		}
		
		node.next=curr.next;
		curr.next=node;
		
	}
	
	public void insertBeforeGivenData(int val,int insertBefore)
	{
		Node node = new Node(val);
		Node curr = head;
		Node prev = null;
		
		if(head==null)
		{
			System.out.println("List is Empty");
			return;
		}
		
		while(curr!=null)
		{
			if(curr.data==insertBefore)break;
			prev=curr;
			curr=curr.next;	
		}
		
		if(curr==null)
		{
			System.out.println("Given value Not found");
			return ;
		}
		
		
		if(prev==null)
		{
			node.next=head;
			head=node;
		}
		else
		{
			node.next=curr;
			prev.next=node;
		}
		
		
	}
}
