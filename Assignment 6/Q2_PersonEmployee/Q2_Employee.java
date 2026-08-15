public class Q2_Employee extends Q2_Person {
    double salary;
    
    public void SetData(String name, int age, double salary) {
        SetData(name, age);
        this.salary = salary;
    }
    
    @Override
    public void GetData() { System.out.println("Employee Name: " + name + ", Age: " + age + ", Salary: " + salary); }
}
