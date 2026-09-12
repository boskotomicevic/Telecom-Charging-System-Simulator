package com.telecom.system.Charging;

import com.telecom.system.Mediation.dto.CdrDTO;
import com.telecom.system.Mediation.dto.DataDto;
import com.telecom.system.Mediation.dto.SmsDto;
import com.telecom.system.model.MediationModels.CallRecord;

import javax.xml.crypto.Data;
import java.util.List;

public interface ChargingService {

    public void calculateCallCost(List<CdrDTO> cdr);

    public void calculateSmsCost(List<SmsDto> smsDto);

    public void calculateDataCost(List<DataDto> dataDtos);
}
