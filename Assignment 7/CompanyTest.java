import com.company.accounts.Account;
import com.company.hr.Employee;

public class CompanyTest {
    public static void main(String[] args) {
        System.out.println("Testing Company Classes:");
        
        Account account = new Account();
        account.displayAccountDetails();

        Employee employee = new Employee();
        employee.displayEmployeeDetails();
    }
}
