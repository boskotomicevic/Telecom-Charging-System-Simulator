package com.telecom.system.services.InvoiceService;

import com.telecom.system.controller.dto.InvoiceDto;
import com.telecom.system.model.BillingModels.Invoice;
import com.telecom.system.model.BillingModels.InvoiceLineItem;
import com.telecom.system.model.MediationModels.CallRecord;
import com.telecom.system.model.MediationModels.DataSession;
import com.telecom.system.model.MediationModels.SmsRecord;
import com.telecom.system.model.MediationModels.Subscriber;
import com.telecom.system.repo.InvoiceRepo.InvoiceRepo;
import com.telecom.system.repo.MediationRepo.CallRecordRepo;
import com.telecom.system.repo.MediationRepo.DataSesstionRepo;
import com.telecom.system.repo.MediationRepo.SmsRecordRepo;
import com.telecom.system.repo.MediationRepo.SubscriberRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.time.LocalDate;
import java.util.Optional;

@Service
public class InvoiceServiceImpl implements InvoiceService {

    private CallRecordRepo callRecordRepo;
    private SmsRecordRepo smsRecordRepo;
    private DataSesstionRepo dataSesstionRepo;
    private SubscriberRepo subscriberRepo;
    private InvoiceRepo invoiceRepo;

    public InvoiceServiceImpl(
            CallRecordRepo callRecordRepo,
            SmsRecordRepo smsRecordRepo,
            DataSesstionRepo dataSesstionRepo,
            SubscriberRepo subscriberRepo,
            InvoiceRepo invoiceRepo) {

        this.callRecordRepo = callRecordRepo;
        this.smsRecordRepo = smsRecordRepo;
        this.dataSesstionRepo = dataSesstionRepo;
        this.subscriberRepo = subscriberRepo;
        this.invoiceRepo = invoiceRepo;
    }
    @Transactional
    @Override
    public Invoice totalInvoiceForCertainMsisdn(String msisdn) {

        Subscriber subscriber =
                subscriberRepo.findSubscriberByMsisdn(msisdn);

        if (subscriber == null) {
            throw new IllegalArgumentException(
                    "Subscriber not found: " + msisdn
            );
        }

        // BILLING PERIOD
        LocalDate today = LocalDate.now();

        LocalDateTime startOfBillingPeriod = today
                .withDayOfMonth(1)
                .atStartOfDay();

        LocalDateTime endOfBillingPeriod = today
                .withDayOfMonth(1)
                .plusMonths(1)
                .atStartOfDay();

        // CHECK IF INVOICE ALREADY EXISTS
        Optional<Invoice> existingInvoice =
                invoiceRepo.findBySubscriberAndPeriodStartAndPeriodEnd(
                        subscriber,
                        startOfBillingPeriod.toLocalDate(),
                        endOfBillingPeriod.toLocalDate()
                );

        if (existingInvoice.isPresent()) {
            Invoice found = existingInvoice.get();
            found.getLineItems().size();
            return found;
        }

        List<CallRecord> callRecordList =
                callRecordRepo.findAllCallRecordForSubscriberInPeriod(
                        subscriber,
                        startOfBillingPeriod,
                        endOfBillingPeriod
                );

        List<SmsRecord> smsRecordList =
                smsRecordRepo.findAllSmsRecordForSubscriberInPeriod(
                        subscriber,
                        startOfBillingPeriod,
                        endOfBillingPeriod
                );

        List<DataSession> dataSessionsList =
                dataSesstionRepo.findAllDataSessionForSubscriberInPeriod(
                        subscriber,
                        startOfBillingPeriod,
                        endOfBillingPeriod
                );

        // CREATE LINE ITEMS
        List<InvoiceLineItem> invoiceLineItems = new ArrayList<>();

        // CALLS
        for (CallRecord call : callRecordList) {

            InvoiceLineItem item = new InvoiceLineItem();

            item.setEventType("CALL");
            item.setEventId(call.getId());
            item.setDescription(
                    "CALL TO " + call.getCalleeMsisdn()
            );
            item.setAmount(call.getCost());

            invoiceLineItems.add(item);
        }

        // SMS
        for (SmsRecord sms : smsRecordList) {

            InvoiceLineItem item = new InvoiceLineItem();

            item.setEventType("SMS");
            item.setEventId(sms.getId());
            item.setDescription(
                    "SMS TO " + sms.getRecipientMsisdn()
            );
            item.setAmount(sms.getCost());

            invoiceLineItems.add(item);
        }

        // DATA
        for (DataSession data : dataSessionsList) {

            InvoiceLineItem item = new InvoiceLineItem();

            item.setEventType("DATA");
            item.setEventId(data.getId());
            item.setDescription(
                    "DATA USAGE FROM "
                            + data.getSubscriber().getMsisdn()
            );
            item.setAmount(data.getCost());

            invoiceLineItems.add(item);
        }

        // CREATE INVOICE
        Invoice invoice = new Invoice();

        invoice.setSubscriber(subscriber);
        invoice.setPeriodStart(
                startOfBillingPeriod.toLocalDate()
        );
        invoice.setPeriodEnd(
                endOfBillingPeriod.toLocalDate()
        );
        invoice.setStatus("CREATED");
        invoice.setCreatedAt(LocalDateTime.now());

        // CALCULATE TOTAL
        BigDecimal totalAmount = BigDecimal.ZERO;

        for (InvoiceLineItem item : invoiceLineItems) {

            if (item.getAmount() != null) {
                totalAmount = totalAmount.add(
                        item.getAmount()
                );
            }

            item.setInvoice(invoice);
        }

        invoice.setTotalAmount(totalAmount);
        invoice.setLineItems(invoiceLineItems);

        // SAVE INVOICE
        Invoice savedInvoice = invoiceRepo.save(invoice);
        savedInvoice.getLineItems().size();

        return savedInvoice;
    }
}