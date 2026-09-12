package com.telecom.system.repo.InvoiceRepo;

import com.telecom.system.model.BillingModels.Invoice;
import com.telecom.system.model.MediationModels.Subscriber;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface InvoiceRepo extends JpaRepository<Invoice, Long> {
        Optional<Invoice> findBySubscriberAndPeriodStartAndPeriodEnd(
                Subscriber subscriber,
                LocalDate periodStart,
                LocalDate periodEnd
        );

}