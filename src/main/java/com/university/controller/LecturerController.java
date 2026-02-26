package com.university.controller;

import com.university.model.Lecturer;
import com.university.service.DepartmentService;
import com.university.service.LecturerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/lecturers")
public class LecturerController {

    @Autowired
    private LecturerService lecturerService;
    @Autowired
    private DepartmentService departmentService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("lecturers", lecturerService.getAllLecturers());
        model.addAttribute("activePage", "lecturers");
        return "lecturers/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("lecturer", new Lecturer());
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("activePage", "lecturers");
        model.addAttribute("formTitle", "Add New Lecturer");
        return "lecturers/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Lecturer lecturer, RedirectAttributes ra) {
        lecturerService.addLecturer(lecturer);
        ra.addFlashAttribute("successMsg", "Lecturer added successfully!");
        return "redirect:/lecturers";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        model.addAttribute("lecturer", lecturerService.getLecturerById(id));
        model.addAttribute("departments", departmentService.getAllDepartments());
        model.addAttribute("activePage", "lecturers");
        model.addAttribute("formTitle", "Edit Lecturer");
        return "lecturers/form";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Lecturer lecturer, RedirectAttributes ra) {
        lecturerService.updateLecturer(lecturer);
        ra.addFlashAttribute("successMsg", "Lecturer updated successfully!");
        return "redirect:/lecturers";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") int id, RedirectAttributes ra) {
        lecturerService.deleteLecturer(id);
        ra.addFlashAttribute("successMsg", "Lecturer deleted successfully!");
        return "redirect:/lecturers";
    }
}
