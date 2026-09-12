package com.telecom.system.ChargingTest;


import com.telecom.system.Charging.ChargingService;
import com.telecom.system.Mediation.dto.CdrDTO;
import com.telecom.system.Mediation.dto.DataDto;
import com.telecom.system.Mediation.dto.SmsDto;
import com.telecom.system.Mediation.service.MediationService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.xml.crypto.Data;
import java.util.List;

@SpringBootTest
public class ChargingServiceTest {

    @Autowired
    private MediationService mediationService;

    @Autowired
    private ChargingService chargingService;

    @Test
    public void testCallCharging() throws Exception {
        // .bin -> CdrDTO

        List<CdrDTO> cdrList = mediationService.binaryToCdrDTO();

        System.out.println("CDR DTO count: " + cdrList.size());

        // CdrDTO -> CallRecord -> RatingEngine -> PostgreSQL

        chargingService.calculateCallCost(cdrList);

        System.out.println("Call charging finished.");
    }

    @Test
    public void testSmsCharging() throws Exception{

        List<SmsDto> smsList = mediationService.binaryToSmsDto();

        System.out.println("SMS DTO count: "+smsList.size());

        chargingService.calculateSmsCost(smsList);

        System.out.println("SMS charging finished. ");

    }

    @Test
    public void testDataCharging() throws Exception{
        List<DataDto> dataList = mediationService.binaryToDataDto();

        System.out.println("DATA DTO count: "+dataList.size());

        chargingService.calculateDataCost(dataList);

        System.out.println("DATA charging finished. ");
    }

}
