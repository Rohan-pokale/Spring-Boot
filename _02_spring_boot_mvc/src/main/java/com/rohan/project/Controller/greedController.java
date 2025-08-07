package com.rohan.project.Controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class greedController {

    @GetMapping("/greed")
    public ModelAndView greedController() {
        ModelAndView modelAndView = new ModelAndView("greedview");
        return modelAndView;
    }
}
