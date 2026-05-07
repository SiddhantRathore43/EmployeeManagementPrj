package Emp.Prj.Demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Emp.Prj.Demo.Entity.Department;
import Emp.Prj.Demo.Service.DepartmentService;
import lombok.AllArgsConstructor;


@RestController
@RequestMapping("/departments")
@AllArgsConstructor
public class DepartmentController {

    @Autowired
    private DepartmentService ds;

    @PostMapping
    public Department create(@RequestBody Department d) {
        return ds.createDepartment(d);
    }

    @GetMapping
    public List<Department> getAll() {
        return ds.getAllDepartment();
        		
    }

    @GetMapping("/{id}")
    public Department getById(@PathVariable Long id) {
        return ds.getDepartment(id);
    }

    @GetMapping("/{id}/stats")
    public String getStats(@PathVariable Long id) {
        return ds.stats(id);
    }
    
    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department d) {
        return ds.updateDepartment(id, d);
    }
    

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return ds.deleteDepartment(id);
    }
    

    
    @PutMapping("/{id}/raise")
    public String raiseSalary(@PathVariable Long id, @RequestParam Double percent) {
        return ds.raiseSalary(id, percent);
    }
    
    
}