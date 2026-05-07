package Emp.Prj.Demo.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import Emp.Prj.Demo.Entity.LeaveBalance;

public interface LeaveBalanceRepository extends JpaRepository<LeaveBalance, Long> {

    LeaveBalance findByEmployeeId(Long empId);

}
