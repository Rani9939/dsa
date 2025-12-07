package question2;

import java.util.Scanner;

public class Tester {

	
    public static int menu() {
    	 Scanner sc = new Scanner(System.in);
        int choice;
        System.out.println("***********************************");
        System.out.println("1. Add New Employee (AddFirst)");
        System.out.println("2. Display All Employees");
        System.out.println("3. Search Employee by Name");
        System.out.println("4. Delete Employee by ID");
        System.out.println("5. Update Employee Salary by ID");
        System.out.println("6. Sort List by Salary (Ascending)");
        System.out.println("0. Exit");
        System.out.println("***********************************");
        System.out.print("Enter your choice: ");
        choice = sc.nextInt();
        return choice;
    }
    
	public static void main(String[] args) {
		
        
       
            EmployeeList list = new EmployeeList();
            int choice;
            System.out.println("Initial data added (Shreyas, Sahil, Rushi).");
            Scanner sc = new Scanner(System.in);
            
            while((choice=menu())!=0) {
                switch(choice) {
                    case 1: // Add New Employee
                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Employee Salary: ");
                        double salary = sc.nextDouble();
                        // Consume the leftover newline character
                        sc.nextLine(); 
                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();
                        
                        list.addEmp(new Employee(id, salary, name));
                        System.out.println("Employee added successfully.");
                        break;
                        
                    case 2: // Display All Employees
                        list.display();
                        break;
                        
                    case 3: 
                        
                        System.out.print("Enter Name to Search: ");
                        String searchName = sc.nextLine();
                        Employee emp = list.searchEmployeeByName(searchName);
                        
                        if(emp != null) {
                            System.out.println("Employee Found: " + "EmpId : " + emp.getEmpid() + " Name : " + emp.getName()+ " Salary : " + emp.getSalary());
                        } else {
                            System.out.println("Employee not found with name: " + searchName);
                        }
                        break;
                        
                    case 4: // Delete Employee by ID
                        System.out.print("Enter Employee ID to Delete: ");
                        int deleteId = sc.nextInt();
                        list.deleteEmployeeById(deleteId);
                        break;
                        
                    case 5: // Update Employee Salary by ID
                        System.out.print("Enter Employee ID to Update Salary: ");
                        int updateId = sc.nextInt();
                        System.out.print("Enter New Salary: ");
                        double newSalary = sc.nextDouble();
                        list.updateSalary(updateId, newSalary);
                        break;
                        
                    case 6: // Sort List by Salary
                        list.sortBySalary();
                        break;

                    case 0: // Exit
                        System.out.println("Exiting the program. Goodbye!");
                        break;
                        
                    default:
                        System.out.println("Invalid choice. Please try again.");
                        break;
                }
            }

        
	}
}