package com.example.Appointment.Service;

import com.example.Appointment.Model.Appointment;
import com.example.Appointment.Repository.AppointmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository repository;

    public void addAppointment(Appointment appointment) {

        repository.addAppointment(appointment);
    }

    public List<Appointment> getAllAppointments() {

        return repository.getAllAppointments();
    }

    public Appointment getAppointmentById(int id) {

        return repository.getAppointmentById(id);
    }

    public void deleteAppointment(int id) {

        repository.deleteAppointment(id);
    }
}