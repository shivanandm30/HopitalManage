package com.HospitalManagementSyatem.HopitalManage.dto;

import com.HospitalManagementSyatem.HopitalManage.entity.type.BloodGroupType;
import lombok.Data;

@Data
public class BloodGroupStats {

    private final BloodGroupType bloodGroupType;
    private final Long count;
}
