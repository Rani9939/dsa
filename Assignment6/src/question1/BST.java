package question1;

public class BST {
	
	public static class Node{
		
		private int data;
		private Node left,right;
		
		public Node(int data)
		{
			this.data=data;
			this.left=this.right=null;
		}
	}
	
	private Node root;
	public BST()
	{
		this.root=null;
	}
	
	public boolean isEmpty()
	{
		return root==null;
	}
	
	public void addNode(Node root ,int val)
	{
		Node newNode = new Node(val);
		
		if(root==null)
		{
			System.out.println("Entered in root");
			this.root=newNode;
			return ;
		}
		else
		{
					if(root.data<val)
				{
					if(root.right==null)
					{
						root.right=newNode;
						return;
						
					}
					else addNode(root.right,val);
					
				}
				else
				{
					if(root.left==null)
					{
						root.left=newNode;
						return ;
						
					}
					else addNode(root.left,val);
				}
			
		}
	}
	
	public void addNode(int val)
	{
		addNode(root,val);
	}
	
	public void inorder(Node root)
	{
		
		if(root==null)return;
		inorder(root.left);
		System.out.print(root.data + " ");
		inorder(root.right);
	}
	
	public void inorder()
	{
		inorder(root);
		System.out.println();
	}
	
	public Node binarySearch(Node root , int key)
	{
		if(root==null)return null;
		
		else
		{
				if(root.data==key)return root;
				else if(key<root.data)binarySearch(root.left ,key);
				else binarySearch(root.right ,key);
			
		}
		
		return null;
		
	}
	
	public Node binarySearch(int key)
	{
		return binarySearch(root,key);
	}
	
	public void deleteAll()
	{
		root=null;
	}
	
	public void delete(Node parent, Node trav,int key)
	{
		if(trav==null)return ;
		
	    if(key<trav.data)
		{
			delete(trav,trav.left,key);
		}
		else if(key>trav.data) {
			
            delete(trav,trav.right,key);	
		}
		else
		{
			if(trav==null)return;
			
			//Two Child
			if(trav.left!=null && trav.right!=null)
			{
	            parent = trav;
				Node pred = trav.left;
				
				while(pred.right!=null)
				{
					parent=pred;
					pred=pred.right;
				}
				
				trav.data=pred.data;
				
				if(pred==parent.left)
				{
					parent.left=pred.left;
				}
				else parent.right=pred.left;
			}
			
			//single left child
			
			else if(trav.right==null)
		    {
		    	if(trav==root)root=root.left;
		        else if(trav==parent.right)parent.right=trav.left;
		    	else parent.left=trav.left;
		    }
		  //single right child 
			else
		    {
		    	if(trav==root)root=root.right;
		        else if(trav==parent.right)parent.right=trav.right;
		    	else parent.left=trav.left;
		    }
		}
				
		


	}
	
	public void delete(int key)
	{
		delete(root,root,key);
	}
	
	
	

}
