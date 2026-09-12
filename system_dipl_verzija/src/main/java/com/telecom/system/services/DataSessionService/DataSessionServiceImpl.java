package com.telecom.system.services.DataSessionService;

import com.telecom.system.controller.dto.DataDto;
import com.telecom.system.model.MediationModels.DataSession;
import com.telecom.system.model.MediationModels.Subscriber;
import com.telecom.system.repo.MediationRepo.DataSesstionRepo;
import com.telecom.system.repo.MediationRepo.SubscriberRepo;

import java.util.List;

public class DataSessionServiceImpl implements DataSessionService{

    private SubscriberRepo subscriberRepo;
    private DataSesstionRepo dataSesstionRepo;

    @Override
    public List<DataDto> findAllSessionsForMsisdn(String msisdn) {

        Subscriber subscriber =
                subscriberRepo.findSubscriberByMsisdn(msisdn);

        List<DataSession> dataSessionList =
                dataSesstionRepo.findAllDataUsageForSubscriber(subscriber);

        return dataSessionList.stream()
                .map(data -> new DataDto(
                        data.getId(),
                        data.getSubscriber().getId(),
                        data.getSubscriber().getMsisdn(),
                        data.getStartTime(),
                        data.getDataUsage(),
                        data.getCost(),
                        data.getStatus(),
                        data.getFailureReason(),
                        data.getRatingRule() != null
                                ? data.getRatingRule().getId()
                                : null,
                        data.getInvoice() != null
                                ? data.getInvoice().getId()
                                : null
                ))
                .toList();
    }
}
