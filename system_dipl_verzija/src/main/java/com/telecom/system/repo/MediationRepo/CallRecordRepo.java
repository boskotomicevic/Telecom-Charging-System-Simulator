package com.telecom.system.repo.MediationRepo;

import com.telecom.system.model.MediationModels.CallRecord;
import com.telecom.system.model.MediationModels.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface CallRecordRepo extends JpaRepository<CallRecord, Long> {

    @Query("SELECT c FROM CallRecord c WHERE c.caller = :subscriber")
    List<CallRecord> findAllCallRecordsForSubscriber(
            @Param("subscriber") Subscriber subscriber
    );

    @Query("""
        SELECT c
        FROM CallRecord c
        WHERE c.caller = :subscriber
        AND c.createdAt >= :startOfBillingPeriod
        AND c.createdAt < :endOfBillingPeriod
    """)
    List<CallRecord> findAllCallRecordForSubscriberInPeriod(
            @Param("subscriber") Subscriber subscriber,
            @Param("startOfBillingPeriod") LocalDateTime startOfBillingPeriod,
            @Param("endOfBillingPeriod") LocalDateTime endOfBillingPeriod
    );
}
