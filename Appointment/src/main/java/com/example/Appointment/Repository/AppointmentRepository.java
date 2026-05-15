package com.example.Appointment.Repository;

import com.example.Appointment.Model.Appointment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class AppointmentRepository {

    private List<Appointment> appointmentList = new ArrayList<>();

    public AppointmentRepository() {
        // seed sample data
        appointmentList.add(new Appointment(1, "Alice Smith", "Dr. Brown", "2026-05-20", "10:00", "Scheduled"));
        appointmentList.add(new Appointment(2, "Bob Jones", "Dr. Green", "2026-05-21", "14:30", "Scheduled"));
    }

    public void addAppointment(Appointment appointment) {
        appointmentList.add(appointment);
    }

    public List<Appointment> getAllAppointments() {
        return appointmentList;
    }

    public Appointment getAppointmentById(int id) {

        for (Appointment appointment : appointmentList) {

            if (appointment.getId() == id) {
                return appointment;
            }
        }

        return null;
    }

    public void deleteAppointment(int id) {

        appointmentList.removeIf(appointment -> appointment.getId() == id);
    }
}