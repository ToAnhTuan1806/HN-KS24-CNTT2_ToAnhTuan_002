package com.example.hck_002.controller;

import com.example.hck_002.model.Employee;
import com.example.hck_002.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/employee")
public class EmployeeController {
    @Autowired
    private EmployeeService service;


    @GetMapping
    public String list(@RequestParam(name = "keyword", required = false) String keyword,
                       @RequestParam(name = "position", required = false) String position,
                       Model model) {
        model.addAttribute("list", service.search(keyword, position));
        model.addAttribute("keyword", keyword);
        model.addAttribute("position", position);
        return "list";
    }

    // them
    @GetMapping("/add")
    public String add(Model model) {
        model.addAttribute("employee", new Employee());
        return "form";
    }

    // sua
    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        Employee employee = service.findById(id);

        if(employee==null){
            return "redirect:/employee";
        }
        model.addAttribute("employee", employee);
        return "form";
    }

    // luu
    @GetMapping("/save")
    public String save(@Valid @ModelAttribute Employee employee, BindingResult result,
                       @RequestParam("file") MultipartFile file) {
        if(result.hasErrors()){
            return "form";
        }
        service.save(employee);
        return "redirect:/employee";
    }

    // xoa
    @GetMapping("/delete/{id}")
    public String delete(@RequestParam("id") Long id) {
        service.delete(id);
        return "redirect:/employee";
    }
}

