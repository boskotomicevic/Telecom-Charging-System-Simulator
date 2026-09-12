package com.telecom.system.services.SubscriberService;

import com.telecom.system.controller.dto.SubscriberDto;
import com.telecom.system.model.MediationModels.Subscriber;

import java.util.List;

public interface SubscriberService {

    public List<SubscriberDto> findAllSubscribers();
}
