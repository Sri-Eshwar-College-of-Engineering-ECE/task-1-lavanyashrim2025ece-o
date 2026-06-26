public class Employee {
    int employeeid;
    String name;
    double salary;
    private static int employeecount = 0;
     
    // FIXED: Changed constructor name from Employee1 to Employee
    public Employee(int employeeid, String name, double salary) {
         this.employeeid = employeeid;
         this.name = name;
         this.salary = salary;
         employeecount++;
    }
    
    public void display() {
         System.out.println("Employee ID: " + employeeid);
         System.out.println("Name: " + name);
         System.out.println("Salary: " + salary);
         System.out.println(); // Added for spacing to match sample output
    }
    
    public static void display1() {
         System.out.println("Total Employees: " + employeecount);
    }

    public static void main(String[] args) {
        // FIXED: Changed object types and instantiation to Employee
        Employee emp1 = new Employee(101, "Alice", 50000);
        Employee emp2 = new Employee(102, "John", 20000);
        Employee emp3 = new Employee(103, "Rosie", 15000);
        
        emp1.display();
        emp2.display();
        emp3.display();
        
        // FIXED: Called static method using Employee class name
        Employee.display1();
    }
}