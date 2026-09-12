package com.telecom.system.services.CallRecordService;

import com.telecom.system.controller.dto.CallDto;
import com.telecom.system.model.MediationModels.CallRecord;
import com.telecom.system.model.MediationModels.Subscriber;
import com.telecom.system.repo.MediationRepo.CallRecordRepo;
import com.telecom.system.repo.MediationRepo.SubscriberRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class CallRecordServiceImpl implements CallRecordService {

    private final SubscriberRepo subscriberRepo;
    private final CallRecordRepo callRecordRepo;

    public CallRecordServiceImpl(
            SubscriberRepo subscriberRepo,
            CallRecordRepo callRecordRepo
    ) {
        this.subscriberRepo = subscriberRepo;
        this.callRecordRepo = callRecordRepo;
    }

    @Override
    public List<CallDto> findAllContactedCalls(String msisdn) {

        Subscriber subscriber =
                subscriberRepo.findSubscriberByMsisdn(msisdn);

        List<CallRecord> callRecords =
                callRecordRepo.findAllCallRecordsForSubscriber(subscriber);

        return callRecords.stream()
                .map(call -> new CallDto(
                        call.getId(),
                        call.getCaller().getId(),
                        call.getCaller().getMsisdn(),
                        call.getCalleeMsisdn(),
                        call.getStartTime(),
                        call.getDuration(),
                        call.getCost(),
                        call.getStatus(),
                        call.getFailureReason(),
                        call.getRatingRule() != null
                                ? call.getRatingRule().getId()
                                : null,
                        call.getInvoice() != null
                                ? call.getInvoice().getId()
                                : null,
                        call.getCreatedAt()
                ))
                .toList();
    }
}
