package com.telecom.system.services.SubscriberService;

import com.telecom.system.controller.dto.SubscriberDto;
import com.telecom.system.model.MediationModels.Subscriber;
import com.telecom.system.repo.MediationRepo.SubscriberRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubscriberServiceImpl implements SubscriberService{

    private SubscriberRepo subscriberRepo;

    public SubscriberServiceImpl(SubscriberRepo subscriberRepo) {
        this.subscriberRepo = subscriberRepo;
    }

    @Override
    public List<SubscriberDto> findAllSubscribers() {

        List<Subscriber> subscriberList = subscriberRepo.findAll();

        return subscriberList.stream()
                .map(subscriber -> new SubscriberDto(
                        subscriber.getId(),
                        subscriber.getMsisdn(),
                        subscriber.getBalance(),
                        subscriber.getStatus(),
                        subscriber.getVersion(),
                        subscriber.getCreatedAt()
                ))
                .toList();
    }
}
