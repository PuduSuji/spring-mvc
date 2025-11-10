package jsp.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class EmployeeController {
    @GetMapping("/loginverify")
	public String loginCheck(HttpServletRequest request) {
    	String empid="21ru1a0546";
    	String password="Suji@123";
    	String id=request.getParameter("eid");
    	String passwd=request.getParameter("epasswd");
    	if(empid.equals(id) && password.equals(passwd)) {
    		return "Employeeleave.jsp";
    	}
    	else {
    		return "Employeeform.jsp";
    	}
		
	}
    @PostMapping("/leave")
    public ModelAndView leaveApplication(@ModelAttribute Employee employee) {
    	ModelAndView view=new ModelAndView("LeaveConfirm.jsp");
    	return view;
    }
}
