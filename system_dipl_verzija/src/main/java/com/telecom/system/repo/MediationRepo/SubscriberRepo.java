package com.telecom.system.repo.MediationRepo;

import com.telecom.system.model.MediationModels.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface SubscriberRepo extends JpaRepository<Subscriber, Long> {

    public Subscriber findSubscriberByMsisdn(String msisdn);

    public List<Subscriber> findByStatus(String status);

    @Query("SELECT s.msisdn FROM Subscriber s")
    public List<String> findAllMsisdn();

}
