package Emp.Prj.Demo.Controller;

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

import Emp.Prj.Demo.Entity.LeaveRequest;
import Emp.Prj.Demo.Service.LeaveService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/leaves")
@AllArgsConstructor
public class LeaveController {

    @Autowired
    private LeaveService ls;

    @PostMapping("/request")
    public LeaveRequest apply(@RequestBody LeaveRequest l) {
        return ls.applyLeave(l);
    }

    @PutMapping("/{id}/status")
    public LeaveRequest updateStatus(@PathVariable Long id, @RequestParam String status) {
        return ls.updateStatus(id, status);
        
        
     
    }
    
    @PutMapping("/{id}/set-leave")
    public String setLeave(@PathVariable Long id,
                           @RequestParam int total) {
        return ls.setLeave(id, total);
    }
    
    @GetMapping("/{id}/leave-balance")
    public String getBalance(@PathVariable Long id) {
        return ls.getLeaveBalance(id);
    }
    
    
   @DeleteMapping("/{id}/deleteleave")
    public String deleteLeave(@PathVariable Long id) {
        return ls.deleteleave(id);
    }
}