package com.scm_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class PageController {
    //as we entered the url it will redirect to the home page
    @RequestMapping("/home") 
    public String home(Model model)  //model is used for sending dynamic data on html page
    {
        System.out.println("Home Page Handler...********************************************");
        model.addAttribute("name","Tejas");
        model.addAttribute("url","https://linkedin.com/in/tejasdasnur");
        return "home";
    }
    @RequestMapping("/about")
    public String about()
    {
        System.out.println("About page....********");
        return "about"; 
    }
    @RequestMapping("/services")
    public String services()
    {
        System.out.println("Services page loading.....");
        return "services";
    }

}
