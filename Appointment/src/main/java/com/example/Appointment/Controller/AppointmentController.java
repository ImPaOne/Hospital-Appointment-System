package com.example.Appointment.Controller;

import com.example.Appointment.Model.Appointment;
import com.example.Appointment.Service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AppointmentController {

    @Autowired
    private AppointmentService service;

    // =========================
    // LOAD UI PAGE (FRONTEND)
    // =========================
    @GetMapping({"/", "/index"})
    public String showHomePage(Model model) {

        // send data from backend → UI
        model.addAttribute("appointments", service.getAllAppointments());

        return "index"; // must match index.html
    }

    // =========================
    // ADD APPOINTMENT (FORM → BACKEND)
    // =========================
    @PostMapping("/add")
    public String addAppointment(@RequestParam int id,
                                 @RequestParam String patientName,
                                 @RequestParam String doctorName,
                                 @RequestParam String date,
                                 @RequestParam String time,
                                 @RequestParam String status) {

        Appointment appointment = new Appointment(
                id,
                patientName,
                doctorName,
                date,
                time,
                status
        );

        service.addAppointment(appointment);

        // redirect back to UI
        return "redirect:/";
    }

    // =========================
    // DELETE APPOINTMENT
    // =========================
    @GetMapping("/delete/{id}")
    public String deleteAppointment(@PathVariable int id) {

        service.deleteAppointment(id);

        // refresh UI after delete
        return "redirect:/";
    }
}