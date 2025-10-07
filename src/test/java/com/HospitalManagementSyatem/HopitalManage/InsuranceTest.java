package com.HospitalManagementSyatem.HopitalManage;

import com.HospitalManagementSyatem.HopitalManage.entity.Appointment;
import com.HospitalManagementSyatem.HopitalManage.entity.Insurance;
import com.HospitalManagementSyatem.HopitalManage.service.AppointmentService;
import com.HospitalManagementSyatem.HopitalManage.service.InsuranceService;
import com.HospitalManagementSyatem.HopitalManage.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.time.LocalDateTime;

@SpringBootTest
public class InsuranceTest {

    @Autowired
    private AppointmentService appointmentService;

    @Autowired
    private InsuranceService insuranceService;

    @Autowired
    private PatientService patientService;

    @Test
    public void testAssignInsuranceToPatient(){
        Insurance insurance=Insurance.builder()
                .provider("HDFC Ergo")
                .policyNumber("HDFC 234")
                .validUntil(LocalDate.of(2028,1,2)).build();

        var updatedInsurance = insuranceService.assignInsuranceToPatient(insurance,1L);
        System.out.println(updatedInsurance);
//        patientService.deletePatient(1L);

        var patient = insuranceService.removeInsuranceToPatient(1L);
        System.out.println(patient);
    }

    @Test
    public void testCreateAppointment(){
        Appointment appointment = Appointment.builder()
                .appointmentTime(LocalDateTime.of(2025,10,28,14,20,10))
                .reason("cancer").build();

        var updateAppointment = appointmentService.createNewAppointment(appointment,1L,1L);
        System.out.println(updateAppointment);

        patientService.deletePatient(1L);
    }
}
