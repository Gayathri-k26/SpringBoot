package com.example.MiniProject.controller;

import com.example.MiniProject.model.Course;
import com.example.MiniProject.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CourseController {

    @Autowired
    CourseService courseService;

    @GetMapping("/")
    public String viewHomePage(Model model){
        model.addAttribute("listCourses",courseService.getAllCourse());
        return "index";
    }

    @GetMapping("/showNewCourseForm")
    public String showNewCourseForm(Model model){
        model.addAttribute("course",new Course());
        return "new_course";
    }

    @PostMapping("/saveCourse")
    public String saveCourse(@ModelAttribute("course") Course course){
        courseService.saveCourse(course);
        return "redirect:/";
    }

    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable int id, Model model){
        model.addAttribute("course", courseService.getCourseById(id));
        return "update_course";
    }

    @GetMapping("/deleteCourse/{id}")
    public String deleteCourse(@PathVariable int id){
        courseService.deleteCourse(id);
        return "redirect:/";
    }


}
