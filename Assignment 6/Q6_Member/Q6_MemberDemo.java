// Question 6: Create a class named 'Member' having the following members:
// Data members: 1 – Name, 2 – Age, 3 - Phone number, 4 – Address, 5 - Salary
// It also has a method named 'printSalary' which prints the salary of the members.
// Two classes 'Employee' and 'Manager' inherits the 'Member' class. The 'Employee' and 'Manager'
// classes have data members 'specialization' and 'department' respectively. Now, assign name, age,
// phone number, address and salary to an employee and a manager by making an object of both of
// these classes and print the same.
public class Q6_MemberDemo {
    public static void main(String[] args) {
        Q6_Employee emp = new Q6_Employee();
        emp.name = "John Doe";
        emp.age = 25;
        emp.phoneNumber = "1234567890";
        emp.address = "123 Street A";
        emp.salary = 45000;
        emp.specialization = "Software Development";

        Q6_Manager mgr = new Q6_Manager();
        mgr.name = "Jane Smith";
        mgr.age = 35;
        mgr.phoneNumber = "0987654321";
        mgr.address = "456 Street B";
        mgr.salary = 85000;
        mgr.department = "IT";

        System.out.println("Employee: " + emp.name + ", " + emp.age + ", " + emp.phoneNumber + ", " + emp.address + ", " + emp.specialization);
        emp.printSalary();

        System.out.println("Manager: " + mgr.name + ", " + mgr.age + ", " + mgr.phoneNumber + ", " + mgr.address + ", " + mgr.department);
        mgr.printSalary();
    }
}
