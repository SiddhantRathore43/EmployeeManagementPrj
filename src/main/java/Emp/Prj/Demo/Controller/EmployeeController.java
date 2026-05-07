package Emp.Prj.Demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Emp.Prj.Demo.Entity.Employee;
import Emp.Prj.Demo.Service.EmployeeService;
import lombok.AllArgsConstructor;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/employees")
@AllArgsConstructor
public class EmployeeController {

    @Autowired
    private EmployeeService es;

    @PostMapping
    public Employee create(@RequestBody Employee e) {
        return es.createEmployee(e);
    }

    @GetMapping
    public List<Employee> getAll() {
        return es.getAllEmployee();
    }

    @GetMapping("/{id}")
    public Employee get(@PathVariable Long id) {
        return es.getEmployee(id);
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee e) {
        return es.updateEmployee(id, e);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return es.deleteEmployee(id);
    }

    // Transfer
    @PutMapping("/{id}/transfer")
    public Employee transfer(@PathVariable Long id, @RequestParam Long deptId) {
        
    	return es.transferEmployee(id, deptId);
    }
    
    @PutMapping("/{id}/set-leave")
    public String setLeave(@PathVariable Long id,
                           @RequestParam int total) {

        return es.setTotalLeave(id, total);
    }
    
    @GetMapping("/{id}/leave-balance") 
    public String getBalance(@PathVariable Long id) { 
    	return es.getLeaveBalance(id); 
    	}

    // Pagination
    @GetMapping("/page")
    public Page<Employee> getPaginated(Pageable pageable) {
        return es.getPaginated(pageable);
    }
}