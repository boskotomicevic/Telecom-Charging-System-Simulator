package com.telecom.system.services.SmsRecordService;

import com.telecom.system.controller.dto.SmsDto;
import com.telecom.system.model.MediationModels.SmsRecord;

import java.util.List;

public interface SmsRecordService {
    public List<SmsDto> findAllSmsRecordsForMsisdn(String msisdn);

}
