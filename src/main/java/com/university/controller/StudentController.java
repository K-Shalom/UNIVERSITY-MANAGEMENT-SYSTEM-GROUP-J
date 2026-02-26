package com.university.controller;

import com.university.model.Student;
import com.university.service.DepartmentService;
import com.university.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;
    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        model.addAttribute("activePage", "students");
        return "students/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("activePage", "students");
        model.addAttribute("formTitle", "Add New Student");
        return "students/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Student student, RedirectAttributes ra) {
        studentService.addStudent(student);
        ra.addFlashAttribute("successMsg", "Student added successfully!");
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("activePage", "students");
        model.addAttribute("formTitle", "Edit Student");
        return "students/form";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Student student, RedirectAttributes ra) {
        studentService.updateStudent(student);
        ra.addFlashAttribute("successMsg", "Student updated successfully!");
        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id, RedirectAttributes ra) {
        studentService.deleteStudent(id);
        ra.addFlashAttribute("successMsg", "Student deleted successfully!");
        return "redirect:/students";
    }
}
