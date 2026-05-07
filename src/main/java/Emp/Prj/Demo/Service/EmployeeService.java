package Emp.Prj.Demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import Emp.Prj.Demo.Entity.Department;
import Emp.Prj.Demo.Entity.Employee;
import Emp.Prj.Demo.Entity.LeaveBalance;
import Emp.Prj.Demo.Repository.DepartmentRepository;
import Emp.Prj.Demo.Repository.EmployeeRepository;
import Emp.Prj.Demo.Repository.LeaveBalanceRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

  
@Service
@AllArgsConstructor
public class EmployeeService {

    @Autowired
    private EmployeeRepository erepo;
    
    @Autowired
    private LeaveBalanceRepository lbrepo;

    @Autowired
    private DepartmentRepository drepo;

    // GET ALL
    public List<Employee> getAllEmployee() {
        return erepo.findAll();
    }

    // CREATE
    
    public Employee createEmployee(Employee e) {

        if (e.getDepartment() != null) {
            Department dept = drepo.findById(e.getDepartment().getId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            e.setDepartment(dept);
        }

        if (e.getProfile() != null) {
            e.getProfile().setEmployee(e);
        }

        // SAVE EMPLOYEE FIRST
        Employee saved = erepo.save(e);

        //  CREATE LEAVE BALANCE ENTRY
        LeaveBalance lb = new LeaveBalance();
        lb.setEmployee(saved);
        lb.setTotalLeave(10);   // default
        lb.setLeaveTaken(0);

        lbrepo.save(lb);

        return saved;
    }
    // GET BY ID
    public Employee getEmployee(Long id) {
        return erepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));
    }

    // UPDATE
    public Employee updateEmployee(Long id, Employee e) {

        Employee ex = getEmployee(id);

        ex.setName(e.getName());
        ex.setEmail(e.getEmail());
        ex.setSalary(e.getSalary());
        ex.setDesignation(e.getDesignation());
        ex.setGender(e.getGender());

        if (e.getDepartment() != null) {
            Department dept = drepo.findById(e.getDepartment().getId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            ex.setDepartment(dept);
        }

        return erepo.save(ex);
    }
    


    // DELETE
    public String deleteEmployee(Long id) {
        erepo.delete(getEmployee(id));
        return "Employee deleted";
    }

    // TRANSFER
    @Transactional
    public Employee transferEmployee(Long empId, Long deptId) {
        Employee emp = getEmployee(empId);
        Department dept = drepo.findById(deptId)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        emp.setDepartment(dept);
        return erepo.save(emp);
    }

    // PROMOTION
    public Employee promoteEmployee(Long id, Employee e) {
        Employee ex = getEmployee(id);
        ex.setSalary(e.getSalary());
        ex.setDesignation(e.getDesignation());
        return erepo.save(ex);
    }

    // LEAVE BALANCE
    public String leaveBalance(Long id) {
        Employee emp = getEmployee(id);

        long used = emp.getLeaves().stream()
                .filter(l -> "APPROVED".equals(l.getStatus()))
                .count();

        return "Remaining Leaves: " + (20 - used);
    }

    // PAGINATION
    public Page<Employee> getPaginated(Pageable pageable) {
        return erepo.findAll(pageable);
    }
    
    //set leave
    public String setTotalLeave(Long id, int total) {

        Employee e = getEmployee(id);

        e.setTotalLeave(total);

        erepo.save(e);

        return "Total leave updated";
    }
    
    //get leave balance
    public String getLeaveBalance(Long id) {

        Employee e = getEmployee(id);

        int remaining = e.getTotalLeave() - e.getUsedLeave();

        return "Total Leave: " + e.getTotalLeave()
                + ", Used Leave: " + e.getUsedLeave()
                + ", Remaining Leave: " + remaining;
    }
    
//    public String setBonusLeave(Long id) {
//    	Employee e = getEmployee(id);
//    	
//    	
//    	
//    	//bonus add 
//    	
//    	
//    	
//    	
//    			}
    
    
    
}