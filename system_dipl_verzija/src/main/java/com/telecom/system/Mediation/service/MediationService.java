package com.telecom.system.Mediation.service;

import com.telecom.system.Mediation.dto.CdrDTO;
import com.telecom.system.Mediation.dto.DataDto;
import com.telecom.system.Mediation.dto.SmsDto;
import com.telecom.system.model.MediationModels.CallRecord;
import com.telecom.system.model.MediationModels.DataSession;
import com.telecom.system.model.MediationModels.SmsRecord;

import java.io.IOException;
import java.util.List;

public interface MediationService {
    public List<CdrDTO> binaryToCdrDTO() throws IOException;

    public List<DataDto> binaryToDataDto() throws IOException;

    public List<SmsDto> binaryToSmsDto() throws IOException;

    public List<CallRecord> mapCdrDTOToEntity(List<CdrDTO> cdrList);

    public List<DataSession> mapDataDTOToEntity(List<DataDto> dataList);

    public List<SmsRecord> mapSmsDTOToEntity(List<SmsDto> smsList);
}
