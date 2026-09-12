package com.telecom.system.services.SmsRecordService;


import com.telecom.system.controller.dto.SmsDto;
import com.telecom.system.model.MediationModels.SmsRecord;
import com.telecom.system.model.MediationModels.Subscriber;
import com.telecom.system.repo.MediationRepo.SmsRecordRepo;
import com.telecom.system.repo.MediationRepo.SubscriberRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SmsRecordServiceImpl implements SmsRecordService{

    private SubscriberRepo subscriberRepo;
    private SmsRecordRepo smsRecordRepo;

    public SmsRecordServiceImpl(SubscriberRepo subscriberRepo, SmsRecordRepo smsRecordRepo) {
        this.subscriberRepo = subscriberRepo;
        this.smsRecordRepo = smsRecordRepo;
    }

    @Override
    public List<SmsDto> findAllSmsRecordsForMsisdn(String msisdn) {

        Subscriber subscriber =
                subscriberRepo.findSubscriberByMsisdn(msisdn);

        List<SmsRecord> smsRecordList =
                smsRecordRepo.findAllMessagesForSender(subscriber);

        return smsRecordList.stream()
                .map(sms -> new SmsDto(
                        sms.getId(),
                        sms.getSender().getId(),
                        sms.getSender().getMsisdn(),
                        sms.getRecipientMsisdn(),
                        sms.getSentTime(),
                        sms.getCost(),
                        sms.getStatus(),
                        sms.getFailureReason(),
                        sms.getRatingRule() != null
                                ? sms.getRatingRule().getId()
                                : null,
                        sms.getInvoice() != null
                                ? sms.getInvoice().getId()
                                : null,
                        sms.getCreatedAt()
                ))
                .toList();
    }
}
