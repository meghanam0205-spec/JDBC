
public class EmployeeService {

    EmployeeDAO dao = new EmployeeDAO();

    public void addEmployee() {
        dao.addEmployee();
    }

    public void viewEmployees() {
        dao.viewEmployees();
    }

    public void searchEmployee() {
        dao.searchEmployee();
    }

    public void updateEmployee() {
        dao.updateEmployee();
    }

    public void updateSalary() {
        dao.updateSalary();
    }

    public void deleteEmployee() {
        dao.deleteEmployee();
    }

    public void displayByDepartment() {
        dao.displayByDepartment();
    }

    public void highestPaidEmployee() {
        dao.highestPaidEmployee();
    }

    public void averageSalary() {
        dao.averageSalary();
    }
}
