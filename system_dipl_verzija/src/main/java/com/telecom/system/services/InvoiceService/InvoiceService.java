package com.telecom.system.services.InvoiceService;

import com.telecom.system.controller.dto.InvoiceDto;
import com.telecom.system.model.BillingModels.Invoice;

public interface InvoiceService {

    public Invoice totalInvoiceForCertainMsisdn(String msisdn);

}
