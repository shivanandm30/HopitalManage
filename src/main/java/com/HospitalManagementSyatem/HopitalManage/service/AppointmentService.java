package com.HospitalManagementSyatem.HopitalManage.service;

import com.HospitalManagementSyatem.HopitalManage.entity.Appointment;
import com.HospitalManagementSyatem.HopitalManage.entity.Doctor;
import com.HospitalManagementSyatem.HopitalManage.entity.Patient;
import com.HospitalManagementSyatem.HopitalManage.repository.AppointmentRepository;
import com.HospitalManagementSyatem.HopitalManage.repository.DoctorRepository;
import com.HospitalManagementSyatem.HopitalManage.repository.PatientRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AppointmentService {

    private final AppointmentRepository appointmentRepository;
    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;

    public Appointment createNewAppointment(Appointment appointment, Long patientId, Long doctorId){
        Patient patient = patientRepository.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepository.findById(doctorId).orElseThrow();

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        appointmentRepository.save(appointment);

        return appointment;
    }
}
