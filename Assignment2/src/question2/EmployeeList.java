package question2;


class Employee
{
	private int empid;
	private double salary;
	private String name;
	public Employee(int empid, double salary, String name) {
		super();
		this.empid = empid;
		this.salary = salary;
		this.name = name;
	}
	public int getEmpid() {
		return empid;
	}
	public void setEmpid(int empid) {
		this.empid = empid;
	}
	public double getSalary() {
		return salary;
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}	
}
public class EmployeeList 
{
    private static class Node
    {
    	private Employee emp;
    	private Node next;
    	
    	public Node(Employee emp)
    	{
    		this.emp=emp;
    		this.next=null;
    	}
   
    }
    private Node head ;
    public EmployeeList()
    {
    	this.head=null;
    }
    
    public boolean isEmpty()
    {
    	return head==null;
    }
    
    public void addEmp(Employee emp)
    {
    	Node node = new Node(emp);
    	
    	if(head==null)
    	{
    		head=node;
    	}
    	else
    	{
    		node.next=head;
    		head=node;
    	}	
    }
    
    public void display()
    {
    	if(head==null)return;
    	else
    	{
    		Node trav = head;
    		while(trav!=null)
    		{
    			System.out.println("EmpId : " + trav.emp.getEmpid() + " Name : " + trav.emp.getName()+ " Salary : " + trav.emp.getSalary());
    			trav=trav.next;
    		}
    		System.out.println();
    	}
    }
    
    public Employee searchEmployeeByName(String name)
    {
    	if(head==null)return null;
    	else
    	{
    		Node trav = head;
    		Employee result=null;
    		while(trav!=null)
    		{
    			if(trav.emp.getName().equals(name))
    			{
    				result= trav.emp;
    			}
    			trav=trav.next;
    		}
    		return result;
    	}
    }
    
    public void deleteEmployeeById(int id)
    {
    	boolean notFound=true;
    	if(head==null)
    	{
    		
    		System.out.println("List is Empty");
    		return;
    	}
    	else {
    		Node trav = head;
    		Node prev = null;
    		
    		while(trav!=null)
    		{
    			if(trav.emp.getEmpid()==id)
    			{
    				notFound=false;
    				if(prev==null)
    				{
    					head=head.next;
    				}
    				else {
    					prev.next=trav.next;
    				}
    				System.out.println("Employee Deleted");
    			}
    			prev=trav;
    			trav=trav.next;
    		}
    		
    		if(notFound)System.out.println("Employee Not Found");
    	}
    }
    
    public void updateSalary(int id,double newSalary)
    {
    	boolean notFound=true;
    	if(head==null)
    	{
    		
    		System.out.println("List is Empty");
    		return;
    	}
    	else {
    		Node trav = head;
    		while(trav!=null)
    		{
    			if(trav.emp.getEmpid()==id)
    			{
    				notFound=false;
    		        trav.emp.setSalary(newSalary);
    				System.out.println("Employee Updated");
    			}
    			trav=trav.next;
    		}
    		
    		if(notFound)System.out.println("Employee Not Found");
    	}
    }
    
    public void sortBySalary()
    {
        if (head == null || head.next == null)return; 
        boolean swapped;
        Node current;
        Node last = null;

        do {
            swapped = false;
            current = head;

            while (current.next != last) {
                
                if (current.emp.getSalary() > current.next.emp.getSalary()) {
                    Employee temp = current.emp;
                    current.emp = current.next.emp;
                    current.next.emp = temp;
                    swapped = true;
                }
                current = current.next;
            }
            last = current; 
        } while (swapped);
        
        System.out.println("List sorted by salary.");
    }
    
    
      
}
