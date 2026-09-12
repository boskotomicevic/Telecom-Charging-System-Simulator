package com.telecom.system.Mediation.service;

import com.telecom.system.Mediation.dto.CdrDTO;
import com.telecom.system.Mediation.dto.DataDto;
import com.telecom.system.Mediation.dto.SmsDto;
import com.telecom.system.model.MediationModels.CallRecord;
import com.telecom.system.model.MediationModels.DataSession;
import com.telecom.system.model.MediationModels.SmsRecord;
import com.telecom.system.model.MediationModels.Subscriber;
import com.telecom.system.repo.MediationRepo.CallRecordRepo;
import com.telecom.system.repo.MediationRepo.DataSesstionRepo;
import com.telecom.system.repo.MediationRepo.SmsRecordRepo;
import com.telecom.system.repo.MediationRepo.SubscriberRepo;
import org.springframework.stereotype.Service;

import javax.xml.crypto.Data;
import java.io.*;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Service
public class MediationServiceImpl implements MediationService {


    private CallRecordRepo callRecordRepo;
    private DataSesstionRepo dataSesstionRepo;
    private SmsRecordRepo smsRecordRepo;
    private SubscriberRepo subscriberRepo;

    public MediationServiceImpl(CallRecordRepo callRecordRepo, DataSesstionRepo dataSesstionRepo, SmsRecordRepo smsRecordRepo, SubscriberRepo subscriberRepo) {
        this.callRecordRepo = callRecordRepo;
        this.dataSesstionRepo = dataSesstionRepo;
        this.smsRecordRepo = smsRecordRepo;
        this.subscriberRepo = subscriberRepo;
    }

    public static List<String> returnTodaysRecords(
            String recordType,
            LocalDateTime todaysDate
    ) throws IOException {


        List<String> recordList = new ArrayList<>();


        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyy_MM_dd");


        String recordName =
                recordType + "_" + todaysDate.format(formatter);



        System.out.println("Searching for: " + recordName);



        Path recordsPath = Paths.get(
                "/home/boskotomicevic/Desktop/Telecom-Charging-System-Simulator-master/c-simulator/bin/"
        );


        List<Path> paths = listFiles(recordsPath);



        for (Path path : paths) {

            String filename =
                    path.getFileName().toString();





            if (filename.startsWith(recordName)) {


                recordList.add(
                        path.toAbsolutePath().toString()
                );
            }
        }


        return recordList;
    }

    public static List<Path> listFiles(Path path) throws IOException {

        try (Stream<Path> walk = Files.walk(path)) {

            return walk
                    .filter(Files::isRegularFile)
                    .collect(Collectors.toList());
        }
    }



    @Override
    public List<CdrDTO> binaryToCdrDTO() throws IOException {

        List<CdrDTO> cdrList = new ArrayList<>();

        LocalDateTime today = LocalDateTime.now();

        List<String> recordList = returnTodaysRecords("cdr", today);


        for (String path : recordList) {

            try (FileInputStream fis = new FileInputStream(path)) {

                byte[] record = new byte[56];

                while (fis.read(record) == 56) {


                    ByteBuffer buffer = ByteBuffer
                            .wrap(record)
                            .order(ByteOrder.LITTLE_ENDIAN);


                    // Caller MSISDN (16 bytes)
                    byte[] callerBytes = new byte[16];
                    buffer.get(callerBytes);


                    // Callee MSISDN (16 bytes)
                    byte[] calleeBytes = new byte[16];
                    buffer.get(calleeBytes);


                    // Timestamp (8 bytes)
                    long startTime = buffer.getLong();


                    // Duration (4 bytes)
                    int duration = buffer.getInt();


                    // Cost (8 bytes)
                    double cost = buffer.getDouble();


                    // Status (4 bytes)
                    int status = buffer.getInt();



                    String caller = new String(
                            callerBytes,
                            StandardCharsets.UTF_8
                    ).split("\0")[0];


                    String callee = new String(
                            calleeBytes,
                            StandardCharsets.UTF_8
                    ).split("\0")[0];


                    CdrDTO cdrDTO = new CdrDTO(
                            caller,
                            callee,
                            startTime,
                            duration,
                            cost,
                            Integer.toString(status)
                    );


                    cdrList.add(cdrDTO);
                }


            } catch (Exception e) {
                e.printStackTrace();
            }
        }


        System.out.println("Total CDR DTO created: " + cdrList.size());

        return cdrList;
    }

    @Override
    public List<DataDto> binaryToDataDto() throws IOException{

        List<DataDto> dataDtoList = new ArrayList<>();

        LocalDateTime today = LocalDateTime.now();

        List<String> recordList = returnTodaysRecords("data", today);

        for(String path : recordList){

            try (FileInputStream fis = new FileInputStream(path)) {

                byte[] record = new byte[36];

                while (fis.read(record) == 36) {

                    ByteBuffer buffer = ByteBuffer
                            .wrap(record)
                            .order(ByteOrder.LITTLE_ENDIAN);

                    byte[] customerBytes = new byte[16];
                    buffer.get(customerBytes);

                    long startTimeRaw = buffer.getLong();
                    double dataUsage = buffer.getDouble();

                    int status = buffer.getInt();

                    String customer = new String(customerBytes).split("\0")[0];

                    LocalDateTime startTime = LocalDateTime.ofInstant(
                            Instant.ofEpochSecond(startTimeRaw),
                            ZoneId.systemDefault()
                    );

                    DataDto dataDto = new DataDto(customer, startTime, dataUsage, Integer.toString(status));
                    dataDtoList.add(dataDto);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        System.out.println("Total DATA DTO created: " + dataDtoList.size());

        return dataDtoList;
    }

    @Override
    public List<SmsDto> binaryToSmsDto() throws IOException{
        List<SmsDto> smsDtoList = new ArrayList<>();

        LocalDateTime today = LocalDateTime.now();

        List<String> recordList = returnTodaysRecords("sms", today);



        for(String path : recordList){
            try (FileInputStream fis = new FileInputStream(path)) {

                byte[] record = new byte[44];

                while (fis.read(record) == 44) {

                    ByteBuffer buffer = ByteBuffer
                            .wrap(record)
                            .order(ByteOrder.LITTLE_ENDIAN);

                    byte[] senderBytes = new byte[16];
                    buffer.get(senderBytes);

                    byte[] recieverBytes = new byte[16];
                    buffer.get(recieverBytes);

                    long sendTimeRaw = buffer.getLong();


                    int status = buffer.getInt();

                    String sender = new String(senderBytes).split("\0")[0];

                    String reciever = new String(recieverBytes).split("\0")[0];


                    LocalDateTime sendTime = LocalDateTime.ofInstant(
                            Instant.ofEpochSecond(sendTimeRaw),
                            ZoneId.systemDefault()
                    );

                    SmsDto smsDto = new SmsDto(sender,reciever,sendTime, status);
                    smsDtoList.add(smsDto);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        System.out.println("Total SMS DTO created: " + smsDtoList.size());


        return smsDtoList;
    }

    @Override
    public List<CallRecord> mapCdrDTOToEntity(List<CdrDTO> cdrList) {

        List<CallRecord> callRecordsList = new ArrayList<CallRecord>();

       for(CdrDTO cdr : cdrList){
           CallRecord callRecord = new CallRecord();

           callRecord.setCaller(subscriberRepo.findSubscriberByMsisdn(cdr.getCaller()));
           callRecord.setCalleeMsisdn(cdr.getCallee());
           callRecord.setStartTime(cdr.getStartTime());
           callRecord.setDuration(cdr.getDuration());
           callRecord.setStatus(cdr.getStatus());
           callRecord.setCreatedAt(LocalDateTime.now());

           callRecordsList.add(callRecord);


       }


        return callRecordsList;
    }


    @Override
    public List<DataSession> mapDataDTOToEntity(List<DataDto> dataList) {
        List<DataSession> dataSessionsList = new ArrayList<>();

        for (DataDto data : dataList) {
            Subscriber subscriber = subscriberRepo.findSubscriberByMsisdn(data.getCustomer());

            if (subscriber == null) {
                continue;   // ili baci grešku, kao kod CDR mapiranja
            }

            DataSession dataRecord = new DataSession();
            dataRecord.setSubscriber(subscriber);
            dataRecord.setStartTime(data.getStartTime());
            dataRecord.setDataUsage(data.getDataUsage());
            dataRecord.setStatus(data.getDataStatus());
            dataRecord.setCreatedAt(LocalDateTime.now());

            dataSessionsList.add(dataRecord);
        }

        return dataSessionsList;
    }

    @Override
    public List<SmsRecord> mapSmsDTOToEntity(List<SmsDto> smsList) {

        List<SmsRecord> smsRecordsList = new ArrayList<>();

        for(SmsDto smsDto : smsList){
            Subscriber subscriber = subscriberRepo.findSubscriberByMsisdn(smsDto.getSender());

            if (subscriber == null) {
                continue;
            }

            SmsRecord sms = new SmsRecord();

            sms.setSender(subscriber);

            sms.setRecipientMsisdn(smsDto.getReciever());

            sms.setSentTime(smsDto.getSendTime());

            sms.setStatus(Integer.toString(smsDto.getSmsStatus()));

            sms.setCreatedAt(LocalDateTime.now());

            smsRecordsList.add(sms);

        }

        return smsRecordsList;
    }


}

