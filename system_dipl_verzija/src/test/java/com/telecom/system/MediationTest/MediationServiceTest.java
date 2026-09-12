package com.telecom.system.MediationTest;

import com.telecom.system.Mediation.dto.CdrDTO;
import com.telecom.system.Mediation.dto.DataDto;
import com.telecom.system.Mediation.dto.SmsDto;
import com.telecom.system.Mediation.service.MediationService;
import org.apache.tomcat.util.http.fileupload.FileUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class MediationServiceTest {

    @Autowired
    private MediationService mediationService;


    @Test
    void testBinaryToCdrDTO() throws IOException {
        System.out.println("============== CDR DTO TEST ================\n");

        List<CdrDTO> list = mediationService.binaryToCdrDTO();

        for(CdrDTO cdr : list){
            System.out.println(cdr.toString());
        }

    }

    @Test
    void testBinaryToSmsDto() throws IOException{
        System.out.println("============== SMS DTO TEST ================\n");

        List<SmsDto> list = mediationService.binaryToSmsDto();

        for(SmsDto sms : list){
            System.out.println(sms.toString());
        }
    }

    @Test
    void testBinaryToDataDto() throws IOException{
        System.out.println("============== DATA DTO TEST ================\n");
        List<DataDto> list = mediationService.binaryToDataDto();

        for(DataDto data : list){
            System.out.println(data.toString());
        }

    }



}