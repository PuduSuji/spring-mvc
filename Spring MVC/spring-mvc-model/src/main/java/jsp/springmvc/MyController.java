package jsp.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MyController {
    @GetMapping("/homepage")
	public String homePage() {
		return "home.jsp";
	}
    
    @GetMapping("/student")
    public String getStudentInfo(Model model) {
    	model.addAttribute("Sid", "101");
    	model.addAttribute("Sname", "Riya");
    	model.addAttribute("Marks", "98.9");
    	return "student.jsp";
    }
    @GetMapping("/employee")
    public String getEmployeeInfo(ModelMap map) {
    	map.put("eid", "1");
    	map.put("ename", "Smith");
    	map.put("salary", "50000");
    	return "employee.jsp";
    }
    
    @GetMapping("/application")
    public ModelAndView getAppInfo() {
    	ModelAndView view = new ModelAndView("app.jsp");
    	view.addObject("AppName", "Whatsapp");
    	view.addObject("AppVersion", "12.4");
    	return view;
    }
}
