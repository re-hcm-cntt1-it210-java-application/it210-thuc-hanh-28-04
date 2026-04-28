package com.company.controller;

import com.company.model.Employee;
import com.company.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping
    public String list(@RequestParam(name = "keyword", required = false) String keyword, Model model) {
        model.addAttribute("employees", service.search(keyword));
        model.addAttribute("keyword", keyword);
        return "employee-list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("employee", new Employee());
        return "employee-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("employee") Employee e,
                       BindingResult result) {

        if (service.isEmailDuplicate(e.getEmail(), null)) {
            result.rejectValue("email", "error.email", "Email đã tồn tại");
        }

        if (result.hasErrors()) {
            return "employee-form";
        }

        service.save(e);
        return "redirect:/employees";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("employee", service.findById(id));
        return "employee-form";
    }

    @PostMapping("/update")
    public String update(@Valid @ModelAttribute("employee") Employee e,
                         BindingResult result) {

        if (service.isEmailDuplicate(e.getEmail(), e.getId())) {
            result.rejectValue("email", "error.email", "Email đã tồn tại");
        }

        if (result.hasErrors()) {
            return "employee-form";
        }

        service.update(e);
        return "redirect:/employees";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        service.delete(id);
        return "redirect:/employees";
    }
}