// Question 2: Define a base class Person and a derived class employee with single inheritance.
// Define SetData() member functions in each of the class with different signatures to set the data
// members and demonstrate overloading of member functions. Define GetData() member functions in each
// of the class with same signatures to display data and demonstrate overriding of member functions.
public class Q2_PersonEmployeeDemo {
    public static void main(String[] args) {
        Q2_Person p = new Q2_Person();
        p.SetData("Alice", 30);
        p.GetData();
        
        Q2_Employee e = new Q2_Employee();
        e.SetData("Bob", 25, 50000);
        e.GetData();
    }
}
