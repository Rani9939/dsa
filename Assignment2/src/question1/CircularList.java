package question1;

public class CircularList 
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
	
	private Node tail;
	
	public CircularList()
	{
		this.tail=null;
	}
	
    public void addFirst(int val)
    {
    	Node node = new Node(val);
    	if(tail==null)
    	{
    		tail=node;
    		tail.next=tail;
    		
    	}
    	else
    	{
    		node.next=tail.next;
    		tail.next=node;
    	}
    }
    public void addLast(int val)
    {
    	Node node = new Node(val);
    	if(tail==null)
    	{
    		tail=node;
    		tail.next=tail;   		
    	}
    	else
    	{
    		node.next=tail.next;
    		tail.next=node;
    		tail=node;
    	}
    }
    
    public void display()
    {
    	if(tail==null)return;
    	else
    	{
    		Node trav=tail.next;
        	
        	do
        	{	
        		System.out.print(trav.data+" ");
        		trav=trav.next;
        	}while((trav!=tail.next));	
        	System.out.println();
    	}
    	
    }
    
    public void deleteFirst()
    {
    	if(tail==null)return;
    	else if(tail.next==tail)
    	{
    	   tail=null;
    	}
    	else
    	{
    		tail.next=tail.next.next;
    	}
    }
    
    public void deleteLast()
    {
    	if(tail==null)return;
    	else if(tail.next==tail)
    	{
    	   tail=null;
    	}
    	else
    	{
    		Node trav = tail.next;
    		while(trav.next!=tail)trav=trav.next;
    		trav.next=trav.next.next;
    		tail=trav;
    	}
    }

}
