package jsp.springmvc;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;

@Controller
public class FormController {
   
	@GetMapping("/form")
	public String triggerForm() {
		return "form.jsp";
	}
	
	@PostMapping("/save")
	public ModelAndView saveStudent(@ModelAttribute Student student) {  //HttpServletRequest request
 //	    String id=request.getParameter("sid");
//		String name=request.getParameter("sname");
//		String age=request.getParameter("sage");
//		String gender=request.getParameter("sgender");
	
		ModelAndView view = new ModelAndView("display.jsp");
//		view.addObject("sid", id);
//		view.addObject("sname", name);
//		view.addObject("sage", age);
//		view.addObject("sgender", gender);
		return view;
	}
}
