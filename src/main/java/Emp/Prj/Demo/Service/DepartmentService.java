package Emp.Prj.Demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Emp.Prj.Demo.Entity.Department;
import Emp.Prj.Demo.Entity.Employee;
import Emp.Prj.Demo.Repository.DepartmentRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class DepartmentService {

    @Autowired
    private DepartmentRepository drepo;

    public List<Department> getAllDepartment() {
        return drepo.findAll();
    }

    public Department createDepartment(Department d) {
        return drepo.save(d);
    }

    public Department getDepartment(Long id) {
        return drepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found"));
    }

    public Department updateDepartment(Long id, Department d) {
        Department ex = getDepartment(id);
        ex.setName(d.getName());
        ex.setBudget(d.getBudget());
        ex.setLocation(d.getLocation());
        ex.setHead(d.getHead());
        return drepo.save(ex);
    }
    
    public String deleteDepartment(Long id) {

        Department dept = getDepartment(id);

        if (dept.getEmployees() != null && !dept.getEmployees().isEmpty()) {
            throw new RuntimeException("Department has employees");
        }

        drepo.delete(dept);
        return "Deleted";
    	
//    	 drepo.deleteById(id);
//    	 return "Emp deleted succcessfully";
        
        
    }

    //  BULK RAISE
    @Transactional
    public String raiseSalary(Long id, Double percent) {

        Department dept = getDepartment(id);

        for (Employee e : dept.getEmployees()) {
            double newSalary = e.getSalary() + (e.getSalary() * percent / 100);
            e.setSalary(newSalary);
        }

        return "Salary updated";
    }
    
    public String stats(Long id) {

        Department d = getDepartment(id);

        int total = d.getEmployees().size();

        double salary = d.getEmployees().stream()
                .mapToDouble(Employee::getSalary)
                .sum();

        return "Employees: " + total + ", Salary: " + salary;
    }
    
}