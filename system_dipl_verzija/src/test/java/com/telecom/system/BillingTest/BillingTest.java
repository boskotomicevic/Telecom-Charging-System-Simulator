package com.telecom.system.BillingTest;

import com.telecom.system.model.BillingModels.Invoice;
import com.telecom.system.model.BillingModels.InvoiceLineItem;
import com.telecom.system.services.InvoiceService.InvoiceService;
import com.telecom.system.services.PdfInvoiceService.PdfInvoiceService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@SpringBootTest
public class BillingTest {

    @Autowired
    private InvoiceService invoiceService;

    @Autowired
    private PdfInvoiceService pdfInvoiceService;

    /*@Test
    public void testInvoiceGeneration() {

        Invoice invoice =
                invoiceService.totalInvoiceForCertainMsisdn(
                        "381601234567"
                );

        System.out.println("Invoice ID: " + invoice.getId());
        System.out.println("Subscriber: "
                + invoice.getSubscriber().getMsisdn());

        System.out.println("Period: "
                + invoice.getPeriodStart()
                + " - "
                + invoice.getPeriodEnd());

        System.out.println("Total: "
                + invoice.getTotalAmount());

        System.out.println("Line items: "
                + invoice.getLineItems().size());

        for (InvoiceLineItem item : invoice.getLineItems()) {

            System.out.println(
                    item.getEventType()
                            + " | "
                            + item.getDescription()
                            + " | "
                            + item.getAmount()
            );
        }
    }*/

    @Test
    void testInvoicePdfGeneration() throws IOException {

        Invoice invoice =
                invoiceService.totalInvoiceForCertainMsisdn(
                        "381601234568"
                );

        System.out.println("Invoice ID: " + invoice.getId());
        System.out.println("Subscriber: "
                + invoice.getSubscriber().getMsisdn());
        System.out.println("Line items: "
                + invoice.getLineItems().size());

        byte[] pdfBytes = pdfInvoiceService.generateInvoicePdf(invoice);

        String invoiceFileName = invoice.getSubscriber().getMsisdn()+"-invoice.pdf";



        Path outputPath = Paths.get(invoiceFileName);
        Files.write(outputPath, pdfBytes);

        System.out.println("PDF saved to: " + outputPath.toAbsolutePath());
    }
}