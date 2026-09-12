package com.telecom.system.Charging;

import com.telecom.system.Mediation.dto.CdrDTO;
import com.telecom.system.Mediation.dto.DataDto;
import com.telecom.system.Mediation.dto.SmsDto;
import com.telecom.system.Mediation.service.MediationService;
import com.telecom.system.Mediation.service.MediationServiceImpl;
import com.telecom.system.model.MediationModels.CallRecord;
import com.telecom.system.model.MediationModels.DataSession;
import com.telecom.system.model.MediationModels.SmsRecord;
import com.telecom.system.repo.MediationRepo.CallRecordRepo;
import com.telecom.system.repo.MediationRepo.DataSesstionRepo;
import com.telecom.system.repo.MediationRepo.SmsRecordRepo;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ChargingServiceImpl implements ChargingService{

    private final MediationService mediationService;

    private final RatingEngine ratingEngine;

    private final CallRecordRepo callRepo;
    private final SmsRecordRepo smsRepo;
    private final DataSesstionRepo dataRepo;

    public ChargingServiceImpl(MediationService mediationService, RatingEngine ratingEngine, CallRecordRepo callRepo, SmsRecordRepo smsRepo, DataSesstionRepo dataRepo) {
        this.mediationService = mediationService;
        this.ratingEngine = ratingEngine;
        this.callRepo = callRepo;
        this.smsRepo = smsRepo;
        this.dataRepo = dataRepo;
    }

    @Override
    public void calculateCallCost(List<CdrDTO> cdr) {
        List<CallRecord> callRecords = mediationService.mapCdrDTOToEntity(cdr);
        List<CallRecord> calculatedList = new ArrayList<>();

        for(CallRecord call : callRecords){
            call.setCost(BigDecimal.valueOf(ratingEngine.calculateCallCost(call)));
            calculatedList.add(call);
        }

        callRepo.saveAll(calculatedList);

    }

    @Override
    public void calculateSmsCost(List<SmsDto> smsDto) {
        List<SmsRecord> smsRecordList = mediationService.mapSmsDTOToEntity(smsDto);
        List<SmsRecord> calculatedList = new ArrayList<>();

        for(SmsRecord sms : smsRecordList){
            sms.setCost(BigDecimal.valueOf(ratingEngine.calculateSmsCost(sms)));
            calculatedList.add(sms);
        }

        smsRepo.saveAll(calculatedList);

    }

    @Override
    public void calculateDataCost(List<DataDto> dataDtos) {
        List<DataSession> dataSessionList = mediationService.mapDataDTOToEntity(dataDtos);
        List<DataSession> dataSessionsCalculated = new ArrayList<>();

        if (dataSessionList.isEmpty()) {
            return;
        }

        int listSize = dataSessionList.size();

        double[] usedDataArray = new double[listSize];

        for (int i = 0; i < listSize; i++) {
            usedDataArray[i] = dataSessionList.get(i).getDataUsage();
        }

        double[] usedDataArrayPrefixSum = new double[listSize];

        usedDataArrayPrefixSum[0] = usedDataArray[0];

        for(int i = 1; i < usedDataArray.length; i++){
            usedDataArrayPrefixSum[i] = usedDataArrayPrefixSum[i-1] + usedDataArray[i];
        }


        int i = 0;
        for (DataSession session : dataSessionList) {

            session.setCost(BigDecimal.valueOf(ratingEngine.calculateDataCost(usedDataArrayPrefixSum[i], usedDataArray[i])));

            dataSessionsCalculated.add(session);

            i++;
        }

        dataRepo.saveAll(dataSessionsCalculated);

    }
}
