
package question2;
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
	
	public void addNode(int val)
	{
		Node newNode = new Node(val);
		
		if(root==null)root=newNode;
		else
		{
			Node trav=root;
			
			while(true)
			{
				if(trav.data<val)
				{
					if(trav.right==null)
					{
						trav.right=newNode;
						break;
					}
					else trav=trav.right;
					
				}
				else
				{
					if(trav.left==null)
					{
						trav.left=newNode;
						break;
					}
					else trav=trav.left;
				}
			}
		}
	}
	
	

	
	public int depth(int key)
	{
	  int depth=0;
      if(root==null)return depth;
	  else
		{
			Node trav=root;
			while(trav!=null)
			{
				if(trav.data==key)return depth;
				else if(key<trav.data)
				{
					trav=trav.left;
					depth++;
				}
				else 
				{
					trav=trav.right;
					depth++;
				}
			}
		}
		
		return -1;
	}
	

}
