package com.HospitalManagementSyatem.HopitalManage.repository;

import com.HospitalManagementSyatem.HopitalManage.entity.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepository extends JpaRepository<Department, Long> {
}