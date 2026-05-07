package Emp.Prj.Demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Emp.Prj.Demo.Entity.Project;

@Repository
public interface ProjectRepository extends JpaRepository<Project, Long> {
}
