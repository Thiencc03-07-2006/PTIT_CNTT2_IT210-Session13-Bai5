package com.example.bai5.controller;

import com.example.bai5.model.Medicine;
import com.example.bai5.model.Prescription;
import com.example.bai5.model.PrescriptionDetail;
import com.example.bai5.service.MedicineService;
import com.example.bai5.service.PatientService;
import com.example.bai5.service.PrescriptionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    @Autowired
    private PrescriptionService service;

    @Autowired
    private PatientService patientService;

    @Autowired
    private MedicineService medicineService;

    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "list";
    }


    @GetMapping("/create")
    public String form(Model model) {
        model.addAttribute("prescription", new Prescription());
        model.addAttribute("patients", patientService.getAll());
        model.addAttribute("medicines", medicineService.getAll());
        return "form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("prescription") Prescription prescription,
                       BindingResult result,
                       @RequestParam("medicineId") int medicineId,
                       @RequestParam("quantity") int quantity,
                       Model model) {
        if (result.hasErrors() || quantity <= 0) {
            model.addAttribute("patients", patientService.getAll());
            model.addAttribute("medicines", medicineService.getAll());
            return "form";
        }
        Medicine medicine = new Medicine();
        medicine.setId(medicineId);
        PrescriptionDetail detail = new PrescriptionDetail();
        detail.setMedicine(medicine);
        detail.setQuantity(quantity);
        detail.setPrescription(prescription);
        List<PrescriptionDetail> details = new ArrayList<>();
        details.add(detail);
        prescription.setDetails(details);
        service.save(prescription);
        return "redirect:/prescriptions";
    }

    @GetMapping("/search")
    public String search(@RequestParam("code") String code, Model model) {
        model.addAttribute("list", service.search(code));
        return "list";
    }

}