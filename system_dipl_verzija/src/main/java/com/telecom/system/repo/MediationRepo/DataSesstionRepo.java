package com.telecom.system.repo.MediationRepo;

import com.telecom.system.model.MediationModels.CallRecord;
import com.telecom.system.model.MediationModels.DataSession;
import com.telecom.system.model.MediationModels.Subscriber;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDateTime;
import java.util.List;

public interface DataSesstionRepo extends JpaRepository<DataSession, Long> {


    @Query("SELECT d FROM DataSession d WHERE d.createdAt BETWEEN :startOfDay AND :endOfDay")
    List<DataSession> findAllDataUsageForToday(
            @Param("startOfDay") LocalDateTime startOfDay,
            @Param("endOfDay") LocalDateTime endOfDay
    );

    @Query("SELECT d FROM DataSession d WHERE d.subscriber = :subscriber")
    List<DataSession> findAllDataUsageForSubscriber(
            @Param("subscriber") Subscriber subscriber
    );

    @Query("""
    SELECT d
    FROM DataSession d
    WHERE d.subscriber = :subscriber
    AND d.createdAt >= :startOfBillingPeriod
    AND d.createdAt < :endOfBillingPeriod
""")
    List<DataSession> findAllDataSessionForSubscriberInPeriod(
            @Param("subscriber") Subscriber subscriber,
            @Param("startOfBillingPeriod") LocalDateTime startOfBillingPeriod,
            @Param("endOfBillingPeriod") LocalDateTime endOfBillingPeriod
    );

}
