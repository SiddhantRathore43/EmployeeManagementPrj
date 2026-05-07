package Emp.Prj.Demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Emp.Prj.Demo.Entity.Employee;
import Emp.Prj.Demo.Entity.Project;
import Emp.Prj.Demo.Repository.EmployeeRepository;
import Emp.Prj.Demo.Repository.ProjectRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class ProjectService {

    @Autowired
    private ProjectRepository prepo;

    @Autowired
    private EmployeeRepository erepo;

    public List<Project> getAllProject() {
        return prepo.findAll();
    }

    public Project createProject(Project p) {
        return prepo.save(p);
    }

    public Project getProject(Long id) {
        return prepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Project not found"));
    }

    public Project assignEmployees(Long id, List<Long> empIds) {

        Project p = getProject(id);
        List<Employee> emp = erepo.findAllById(empIds);

        p.setEmployees(emp);

        return prepo.save(p);
    }

    public Project removeEmployee(Long pid, Long eid) {

        Project p = getProject(pid);

        p.getEmployees().removeIf(e -> e.getId().equals(eid));

        return prepo.save(p);
    }

    public String backlog(Long id) {
        return "Milestone1 → Milestone2 → Milestone3";
    }

	public String deleteProject(Long id) {
		prepo.deleteById(id);
		return "Project Deleted Sucessfully";
		
	}
}