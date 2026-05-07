package Emp.Prj.Demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import Emp.Prj.Demo.Entity.Project;
import Emp.Prj.Demo.Service.ProjectService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/projects")
@AllArgsConstructor
public class ProjectController {

    @Autowired
    private ProjectService ps;

    @PostMapping
    public Project create(@RequestBody Project p) {
        return ps.createProject(p);
    }

    @GetMapping
    public List<Project> getAll() {
        return ps.getAllProject();
    }

    @PostMapping("/{id}/assign")
    public Project assign(@PathVariable Long id, @RequestBody List<Long> empIds) {
        return ps.assignEmployees(id, empIds);
    }

    @DeleteMapping("/{id}")
    public String deleteProject(@PathVariable Long id) {
        return ps.deleteProject(id);
    }
    
    @DeleteMapping("/{id}/employees/{eid}")
    public Project remove(@PathVariable Long id, @PathVariable Long eid) {
        return ps.removeEmployee(id, eid);
    }

    @GetMapping("/{id}/backlog")
    public String backlog(@PathVariable Long id) {
        return ps.backlog(id);
    }
}