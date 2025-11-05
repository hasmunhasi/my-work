 
package a5;  
 class Employee { 
    private int salary; 
    public Employee(int salary) {
        this.salary = salary;
    } 
    public void work() { 
        System.out.println("working as an employee!");
    } 
    public int getSalary() {
        return salary;
    }
}  
 class HRManager extends Employee { 
    public HRManager(int salary) { 
        super(salary);
    } 
    public void work() { 
        System.out.println("\nManaging employees");
    } 
    public void addEmployee() { 
        System.out.println("\nAdding new employee!");
    }
}
public class A5 { 
    public static void main(String[] args) { 
        Employee emp = new Employee(35000); 
        HRManager mgr = new HRManager(85000);
        emp.work(); 
        System.out.println("Employee salary: " + emp.getSalary()); 
        mgr.work(); 
        System.out.println("Manager salary: " + mgr.getSalary()); 
        mgr.addEmployee();
    }
}
