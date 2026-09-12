package com.telecom.system.services.CallRecordService;

import com.telecom.system.controller.dto.CallDto;
import com.telecom.system.model.MediationModels.CallRecord;

import java.util.List;

public interface CallRecordService {



    public List<CallDto> findAllContactedCalls(String msisdn);



}
