package Emp.Prj.Demo.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import Emp.Prj.Demo.Entity.LeaveRequest;

@Repository
public interface LeaveRepository extends JpaRepository<LeaveRequest, Long> {
	List<LeaveRequest> findByEmployeeIdAndStatus(Long id, String status);
}
