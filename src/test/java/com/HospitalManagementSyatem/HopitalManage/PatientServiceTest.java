package com.HospitalManagementSyatem.HopitalManage;

import com.HospitalManagementSyatem.HopitalManage.dto.BloodGroupStats;
import com.HospitalManagementSyatem.HopitalManage.dto.CPatientInfo;
import com.HospitalManagementSyatem.HopitalManage.dto.IPatientInfo;
import com.HospitalManagementSyatem.HopitalManage.entity.Patient;
import com.HospitalManagementSyatem.HopitalManage.service.PatientService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import com.HospitalManagementSyatem.HopitalManage.repository.PatientRepository;

import java.util.List;

@SpringBootTest
public class PatientServiceTest {

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private PatientService patientService;
    @Test
    public void testPatient(){

//        List<IPatientInfo> patientList=patientRepository.getAllPatientInfo();
//
//        for (IPatientInfo p: patientList){
//            System.out.println(p);
//
//        }
//        List<CPatientInfo> patientList=patientRepository.getAllPatientInfoConcrete();
//
//        for (CPatientInfo p: patientList) {
//            System.out.println(p);
//        }
//        List<BloodGroupStats> patientList=patientRepository.getBloodGroupStats();
//
//        for (var p: patientList) {
//            System.out.println(p);
//        }

//        int rowAffected = patientRepository.updatePatientNameWithId("Shiva Nand Mishra", 2L);
//        System.out.println(rowAffected);
//
//        patientService.testPatientTransaction();
        List<Patient> patientList = patientRepository.getAllPatientWithAppointment();

        for (var p: patientList){
            System.out.println(p);
        }
    }
}
