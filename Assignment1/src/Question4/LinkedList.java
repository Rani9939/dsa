package Question4;

public class LinkedList 
{
	
	private static class Node
	{
	   private int data;
	   private Node next;
	   
	   public Node(int data)
	   {
		   this.data=data;
		   this.next=null;
	   }
	    
	}
	
	private Node head;
	private Node tail;
	
	public LinkedList()
	{
		this.head=null;
		this.tail=null;
	}
	
	public boolean isEmpty()
	{
		return head==null;
	}
	
	public void addFirst(int val)
	{
		Node node = new Node(val);
		if(head==null)tail= node;
		node.next=head;
		head=node;
	}
	
	public void addLast(int val)
	{
		Node node = new Node(val);
		if(head==null)
		{
			head=node;
			tail=node;
		}
		else
		{
			tail.next=node;
			tail=node;
		}	  
	}
	
	public void addAtPosition(int val, int pos)
	{
		Node node = new Node(val);
		if(head==null)
		{
			head=node;
			return;
		}
		else if(pos<=1)
		{
			node.next=head;
		    head=node;
		}
		else
		{
			Node trav = head;
			int i=1;
			while(i<pos-1 && trav.next !=null)
			{
				trav=trav.next;
				i++;
			}
			node.next = trav.next;
			trav.next =node;
			if(node.next==null)tail=node;
			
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
	
	
	public void deleteFirst()
	{
		if(head!=null)head=head.next;
		else return ;
	}
	
	public void deleteLast()
	{
		if(head==null)
		{
			return ;
		}
		else if(head.next==null)
		{
			head=null;
			tail=null;
		}
		else
		{
			Node trav = head;
			while(trav.next.next!=null)trav=trav.next;
			trav.next = null;
		}
	}
	
	public void deleteFromPosition(int pos)
	{
		
		if(head==null)return;
		else if(pos == 1)head = head.next;
		else if(pos < 1)return;
        else
		{
			Node trav = head;
			int i=1;
			while(i<pos-1 && trav.next !=null)
			{
				trav=trav.next;
				i++;
			}
			
			if(trav.next==null)return;
			
			trav.next =trav.next.next;
			
		}
	}
	
	public void deleteAll()
	{
		head=null;
	}

}
