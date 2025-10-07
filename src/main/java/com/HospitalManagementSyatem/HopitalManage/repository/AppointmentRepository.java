package com.HospitalManagementSyatem.HopitalManage.repository;

import com.HospitalManagementSyatem.HopitalManage.entity.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}