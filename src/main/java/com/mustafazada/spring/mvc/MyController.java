package com.mustafazada.spring.mvc;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class MyController {

    @RequestMapping("/")
    public  String showfirstview() {

        return "first-view";
    }

    @RequestMapping("/askDetail")
    public String askNameEmployee(Model model){
        model.addAttribute("employee",new Employee());
        return "ask-detail-employee-view";
    }

        @RequestMapping("/showDetail")
    public String showNameEmployee(@ModelAttribute("employee") Employee employee){
        return "show-detail-employee-view";
   }
}
