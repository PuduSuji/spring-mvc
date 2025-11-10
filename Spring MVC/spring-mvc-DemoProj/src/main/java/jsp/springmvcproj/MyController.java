package jsp.springmvcproj;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MyController {
    @GetMapping("/homepage")
	public String homePage() {
		return "home.jsp";
	}
}
