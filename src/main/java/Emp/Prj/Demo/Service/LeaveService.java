package Emp.Prj.Demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import Emp.Prj.Demo.Entity.Employee;
import Emp.Prj.Demo.Entity.LeaveBalance;
import Emp.Prj.Demo.Entity.LeaveRequest;
import Emp.Prj.Demo.Repository.EmployeeRepository;
import Emp.Prj.Demo.Repository.LeaveBalanceRepository;
import Emp.Prj.Demo.Repository.LeaveRepository;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
public class LeaveService {

    @Autowired
    private LeaveRepository lrepo;

    @Autowired
    private EmployeeRepository erepo;
    
    @Autowired
    private LeaveBalanceRepository lbrepo;

    // APPLY LEAVE
    public LeaveRequest applyLeave(LeaveRequest l) {

        Employee e = erepo.findById(l.getEmployee().getId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        l.setEmployee(e);
        l.setStatus("PENDING");

        return lrepo.save(l);
    }

    // GET LEAVE
    public LeaveRequest getLeave(Long id) {
        return lrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));
    }

    //s UPDATE STATUS (Approve or Reject)
    public LeaveRequest updateStatus(Long id, String status) {

        LeaveRequest leave = lrepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Leave not found"));

        leave.setStatus(status);

        if (status.equals("APPROVED")) {

            LeaveBalance lb = lbrepo.findByEmployeeId(
                    leave.getEmployee().getId()
            );

            lb.setLeaveTaken(lb.getLeaveTaken() + 1);

            lbrepo.save(lb);
        }

        return lrepo.save(leave);
    }
    
    
    
    public String getLeaveBalance(Long empId) {

        LeaveBalance lb = lbrepo.findByEmployeeId(empId);

        int remaining = lb.getTotalLeave() - lb.getLeaveTaken();

        return "Total: " + lb.getTotalLeave() +
               ", Taken: " + lb.getLeaveTaken() +
               ", Remaining: " + remaining;
    }
    
    

	public String deleteleave(Long id) {
		lrepo.deleteById(id);
		return "deleted";
	}
	
	public String setLeave(Long id, int total) {

	    Employee e = erepo.findById(id)
	            .orElseThrow(() -> new RuntimeException("Employee not found"));

	    e.setTotalLeave(total);

	    erepo.save(e);

	    return "Leave set successfully";
	}
	
	


public LeaveRequest updateLeaveStatus(Long id, String status) {

    LeaveRequest leave = lrepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Leave not found"));

    leave.setStatus(status);

    if(status.equals("APPROVED")) {

        Employee e = leave.getEmployee();

        e.setUsedLeave(e.getUsedLeave() + 1);

        erepo.save(e);
    }

    return lrepo.save(leave);
}
}