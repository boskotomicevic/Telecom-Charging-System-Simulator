package com.telecom.system.services.DataSessionService;

import com.telecom.system.controller.dto.DataDto;
import com.telecom.system.model.MediationModels.DataSession;

import java.util.List;

public interface DataSessionService {

    public List<DataDto> findAllSessionsForMsisdn(String msisdn);
}
