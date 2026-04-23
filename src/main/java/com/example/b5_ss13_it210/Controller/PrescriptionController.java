package com.example.b5_ss13_it210.Controller;

import com.example.b5_ss13_it210.Service.PrescriptionService;
import com.example.b5_ss13_it210.entity.Prescription;
import com.example.b5_ss13_it210.entity.PrescriptionDetail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService service;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "prescription-list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "prescription-form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Prescription p, Model model) {
        try {
            // validate patient code
            if (p.getPatientCode() == null || p.getPatientCode().trim().isEmpty()) {
                model.addAttribute("error", "Mã benh nhân không duoc de tróng");
                return "prescription-form";
            }

            // validate só lue
            if (p.getDetails() != null) {
                for (PrescriptionDetail d : p.getDetails()) {
                    if (d.getQuantity() < 0) {
                        model.addAttribute("error", "Só lue không duoc âm");
                        return "prescription-form";
                    }
                }
            }

            service.save(p);
            return "redirect:/prescriptions";
        } catch (Exception e) {
            model.addAttribute("error", "Lói khi luu don thuoc: " + e.getMessage());
            return "prescription-form";
        }
    }

    @GetMapping("/search")
    public String search(@RequestParam(required = false) String code, Model model) {
        if (code == null || code.trim().isEmpty()) {
            model.addAttribute("list", service.getAll());
        } else {
            model.addAttribute("list", service.search(code.trim()));
        }
        return "prescription-list";
    }
}
