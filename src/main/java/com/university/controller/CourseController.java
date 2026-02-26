package com.university.controller;

import com.university.model.Course;
import com.university.service.CourseService;
import com.university.service.DepartmentService;
import com.university.service.LecturerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/courses")
public class CourseController {

    @Autowired
    private CourseService courseService;
    @Autowired
    private DepartmentService departmentService;
    @Autowired
    private LecturerService lecturerService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        model.addAttribute("activePage", "courses");
        return "courses/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("lecturers", lecturerService.getAllLecturers());
        model.addAttribute("activePage", "courses");
        model.addAttribute("formTitle", "Add New Course");
        return "courses/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Course course, RedirectAttributes ra) {
        courseService.addCourse(course);
        ra.addFlashAttribute("successMsg", "Course added successfully!");
        return "redirect:/courses";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("lecturers", lecturerService.getAllLecturers());
        model.addAttribute("activePage", "courses");
        model.addAttribute("formTitle", "Edit Course");
        return "courses/form";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Course course, RedirectAttributes ra) {
        courseService.updateCourse(course);
        ra.addFlashAttribute("successMsg", "Course updated successfully!");
        return "redirect:/courses";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id, RedirectAttributes ra) {
        courseService.deleteCourse(id);
        ra.addFlashAttribute("successMsg", "Course deleted successfully!");
        return "redirect:/courses";
    }
}
