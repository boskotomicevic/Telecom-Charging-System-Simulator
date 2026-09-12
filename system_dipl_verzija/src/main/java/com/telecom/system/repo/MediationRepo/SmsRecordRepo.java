package com.telecom.system.repo.MediationRepo;

import com.telecom.system.model.MediationModels.CallRecord;
import com.telecom.system.model.MediationModels.SmsRecord;
import com.telecom.system.model.MediationModels.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface SmsRecordRepo extends JpaRepository<SmsRecord, Long> {

    @Query("SELECT sms FROM SmsRecord sms WHERE sms.sender = :sender")
    public List<SmsRecord> findAllMessagesForSender(@Param("sender") Subscriber sender);


    @Query("""
    SELECT sms
    FROM SmsRecord sms
    WHERE sms.sender = :subscriber
    AND sms.createdAt >= :startOfBillingPeriod
    AND sms.createdAt < :endOfBillingPeriod
""")
    List<SmsRecord> findAllSmsRecordForSubscriberInPeriod(
            @Param("subscriber") Subscriber subscriber,
            @Param("startOfBillingPeriod") LocalDateTime startOfBillingPeriod,
            @Param("endOfBillingPeriod") LocalDateTime endOfBillingPeriod
    );
}
