package Emp.Prj.Demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Emp.Prj.Demo.Entity.Department;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
}
